package cern.japc.japc2lv.multisub;

import cern.servicetools.ExceptionSender;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.ParameterException;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.DataType;
import cern.rade.datacoding.encoderdecoder.DataContainerEncoder;
import cern.rade.japc2lvcoding.AcquiredParameterParcer;
import cern.rade.japc2lvcoding.JAPCAcqParameterField;
import cern.rade.japc2lvcoding.JAPCMainInfo;
import cern.rade.japc2lvcoding.ParameterValuesExtractor;
import cern.rade.japcnaming.Japc2LvMethod;

/**
 * Encodes data to send to LabView into buffer
 *
 * @author atarasen
 */
@Component
@Scope("prototype")
public class DataToSendWriter
{
    @Autowired
    private AcquiredParameterParcer acqParameterParcer;
    @Autowired
    private ParameterValuesExtractor parameterValuesExtractor;
    private final static Logger LOGGER = LoggerFactory.getLogger(DataToSendWriter.class);

    public AcquiredParameterParcer getAcqParameterParcer()
    {
        return acqParameterParcer;
    }

    public void setAcqParameterParcer(AcquiredParameterParcer acqParameterParcer)
    {
        this.acqParameterParcer = acqParameterParcer;
    }

    public ParameterValuesExtractor getParameterValuesExtractor()
    {
        return parameterValuesExtractor;
    }

    public void setParameterValuesExtractor(ParameterValuesExtractor parameterValuesExtractor) 
    {
        this.parameterValuesExtractor = parameterValuesExtractor;
    }

    private void writeApvToContainer(AcquiredParameterValue apv, Subscription subscriber, DataContainer outputData)
            throws IOException, ParameterException
    {
        ArrayList<JAPCAcqParameterField> fieldsData = acqParameterParcer.getFieldsData(apv);

        try
        {
            JAPCMainInfo mainInfo = acqParameterParcer.getMainInfo(apv, subscriber.isOldVersion());

            if (subscriber.isOldVersion())
            {

                DataContainer parameterValues = parameterValuesExtractor.getAllParameterValuesOldVersion(fieldsData);
                outputData.writeCluster(Japc2LvMethod.DATA.getMethodName(), parameterValues);
            } 
            else if (subscriber.getDataTypeContainer() != null)
            {
                DataContainer parameterValues = parameterValuesExtractor.getParameterValues(fieldsData,
                        subscriber.getDataTypeContainer());
                outputData.writeCluster(Japc2LvMethod.DATA.getMethodName(), parameterValues);
            } 
            else if (subscriber.getDataTypeSingle() != null) 
            {
                DataCluster data = subscriber.getDataTypeSingle();
                DataType fieldType = data.getType();

                String fieldName = data.getTypeDescriptor().getFieldNameDecoded();
                parameterValuesExtractor.writeParameterValue(fieldsData, fieldName, fieldType, outputData);
            } 
            else
            {

                DataContainer parameterValues = parameterValuesExtractor.getAllParameterValues(fieldsData);

                parameterValues.setName(subscriber.getUrl());

                outputData.writeCluster(Japc2LvMethod.DATA.getMethodName(), parameterValues);

            }
            parameterValuesExtractor.writeDataInfo(subscriber.getDataInfo(), mainInfo, outputData);
        } 
        catch (Exception e)
        {
            outputData.writeString(Japc2LvMethod.ERROR.getMethodName(), ExceptionSender.getMessageToSend(e));
            LOGGER.error(e.getMessage());
        }

        outputData.writeInt(Japc2LvMethod.SUB_ID.getMethodName(), subscriber.getSubId());
    }

    /**
     * Method called when the number of subscriptions is bigger than the maximum
     * @param subs
     * @param bos
     * @param baos
     * @throws IOException
     * @throws ParameterException
     */
    public void writeBuffered(ConcurrentLinkedQueue<Subscription> subs, BufferedOutputStream bos, ByteArrayOutputStream baos) 
             throws IOException, ParameterException
    {
        LOGGER.info("DataToSendWriter: Write Buffered data because it over than the maximum number of subscribers");
        int dataQueueIter = 0;
        int buffIter = 0;
        for (Subscription subscriber : subs)
        {
            ConcurrentLinkedQueue<AcquiredParameterValue> apvs = subscriber.getDataToSend();
            for (AcquiredParameterValue apv : apvs)
            {

                DataContainer outputData = new DataContainer(ContainerType.ARRAY);
                writeApvToContainer(apv, subscriber, outputData);
                DataOutputStream dos = new DataOutputStream(baos);
                DataContainerEncoder.encodeAsArray(outputData, dos);

                baos.flush();
                apvs.remove(apv);

                if (buffIter >= SenderClientThread.SENDER_BUFFER)
                {
                    writeByteArray(bos, baos.toByteArray());
                    baos.reset();
                    buffIter = 0;
                }
                buffIter++;
            }
            dataQueueIter++;
            if (dataQueueIter == subs.size() && baos.size() > 0) 
            {
                writeByteArray(bos, baos.toByteArray());
                baos.reset();
                buffIter = 0;
            }
        }
    }

    /** 
     * Method call to send data in case the number of subscriptions is under the maximum.
     * @param subs subscriptions created
     * @param bos output of the socket where write
     * @throws IOException
     * @throws ParameterException
     */
    public void write(ConcurrentLinkedQueue<Subscription> subs, BufferedOutputStream bos) 
            throws IOException, ParameterException 
    {
        
        for (Subscription subscriber : subs)
        {
            ConcurrentLinkedQueue<AcquiredParameterValue> apvs = subscriber.getDataToSend();
            
            for (AcquiredParameterValue apv : apvs)
            {
                if (apv != null) 
                {
                    DataContainer outputData = new DataContainer(ContainerType.ARRAY);
                    System.out.println(subscriber.connectionId);
                    writeApvToContainer(apv, subscriber, outputData);
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    DataOutputStream dos = new DataOutputStream(baos);

                    DataContainerEncoder.encodeAsArray(outputData, dos);
                    writeByteArray(bos, baos.toByteArray());


                    apvs.remove(apv);
                } 
                else
                {
                    apvs.remove(apv);
                    throw new IllegalArgumentException("AcquiredParameterValue from the subscriber "+ 
                            subscriber.getClientMachineName() + " " + subscriber.getUrl() +" is NULL");
                }
            }
        }
        

    }

    public void writeByteArray(BufferedOutputStream bos, byte[] data) 
            throws IOException 
    {
        if (bos != null && data.length > 0) 
        {
            try
            {
                bos.write("MEDVED".getBytes());

                Long length = Long.valueOf(data.length);
                String head = ("00000000" + length.toString()).substring(length.toString().length());
               
                bos.write(head.getBytes());


                bos.write(data);
                bos.flush();

            }
            catch (IOException e)
            {
                LOGGER.error(e.getMessage());
                throw new IOException(e);
            }
        }
    }
}
