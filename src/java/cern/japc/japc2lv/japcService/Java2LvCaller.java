package cern.japc.japc2lv.japcService;

import java.io.IOException;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.value.MapParameterValue;
import cern.japc.value.SimpleParameterValue;
import cern.japc.core.ParameterException;
import cern.japc.core.factory.MapParameterValueFactory;
import cern.japc.core.factory.SimpleParameterValueFactory;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.apvobtainer.ApvObtainer;
import cern.japc.japc2lv.apvobtainer.JapcParameterDescriptor;
import cern.japc.japc2lv.multisub.DipException;
import cern.japc.japc2lv.multisub.LvClient;
import cern.japc.japc2lv.multisub.LvClientsManager;
import cern.japc.japc2lv.multisub.Notifier;
import cern.japc.japc2lv.multisub.Sender;
import cern.japc.japc2lv.multisub.SubscriberFactory;
import cern.japc.japc2lv.multisub.Subscription;
import cern.japc.japc2lv.multisub.SubscriptionManager;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.DataType;
import cern.rade.japc2lvcoding.AcquiredParameterObtainer;
import cern.rade.japc2lvcoding.AcquiredParameterParcer;
import cern.rade.japc2lvcoding.JAPCAcqParameterField;
import cern.rade.japc2lvcoding.JAPCMainInfo;
import cern.rade.japc2lvcoding.ParameterValuesExtractor;
import cern.rade.japcnaming.Japc2LvMethod;
import cern.rade.logging.ContainerLoggingWrapper;

public class Java2LvCaller
{
    /**
     * Class to manage all the subscriptions
     */
    private SubscriptionManager subscriptionManager;
    /**
     * Class to know which type of subscription create
     */
    private SubscriberFactory subscriberFactory;
    /**
     * Class for getting/setting data using the JAPC internal library.
     */
    private ApvObtainer apvObtainer;

    @Autowired
    private AcquiredParameterParcer acqParameterParcer;
    @Autowired
    private ParameterValuesExtractor parameterValuesExtractor;
    @Autowired
    private AcquiredParameterObtainer acqParameterObtainer;

    public static final String DIP_URL_PREFIX = "dip";

    public ApvObtainer getApvObtainer() 
    {
        return apvObtainer;
    }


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

    public AcquiredParameterObtainer getAcqParameterObtainer() 
    {
        return acqParameterObtainer;
    }

    public void setAcqParameterObtainer(AcquiredParameterObtainer acqParameterObtainer)
    {
        this.acqParameterObtainer = acqParameterObtainer;
    }

    public void setApvObtainer(ApvObtainer apvObtainer)
    {
        this.apvObtainer = apvObtainer;
    }

    public SubscriptionManager getSubscriptionManager()
    {
        return subscriptionManager;
    }

    public void setSubscriptionManager(SubscriptionManager subscriptionManager)
    {
        this.subscriptionManager = subscriptionManager;
    }

    public SubscriberFactory getSubscriberFactory() 
    {
        return subscriberFactory;
    }

    public void setSubscriberFactory(SubscriberFactory subscriberFactory)
    {
        this.subscriberFactory = subscriberFactory;
    }

    /**
     * Obtains a labview client of type {@link LvClient} and sends its notifier port, sender port and a flag whether the
     * client machine has already been registered as a labview client in {@link LvClientsManager}
     *
     * @param container - contains an info for obtaining a LV client such as a client machine name
     * @param os - output stream for writing the labview client's sender port, notifier port and the isNewClientFlag
     * @throws IOException
     * @throws ParameterException 
     * @see {@link Sender}, {@link Notifier}, {@link LvClient}
     */
    public void loggedObtainLvClient(ContainerLoggingWrapper containerWrapper, DataContainer outputData)
            throws IOException, ParameterException
    {

        DataContainer container = containerWrapper.getDataContainer();


        //if it is the first connection -> connection id =-1
        String clientMachineName = container.getString(Japc2LvMethod.CLIENT_MACHINE.getMethodName());
        String connectionId = "-1";
        
        if (!container.exist(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName())){
            connectionId = container.getString(Japc2LvMethod.CLIENT_MACHINE.getMethodName());
        }
        else {
            connectionId = container.getString(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName());
        }
        
        LvClientsManager lvClientsManager = subscriptionManager.getLvClientsManager();
        LvClient lvClient = lvClientsManager.getLvClient(connectionId,clientMachineName);

        connectionId = lvClient.getConnectionId();
        Notifier notifier = lvClient.getNotifier();
        int notifierPort = notifier.getPort();
        Sender sender = lvClient.getSender();
        int senderPort = sender.getPort();
        
        
        boolean isActivated = lvClient.isActivated();

        System.out.println("IS ACTIVATED? " + isActivated);
        
        outputData.writeInt(Japc2LvMethod.NOTIF_PORT.getMethodName(), notifierPort);
        outputData.writeInt(Japc2LvMethod.SENDER_PORT.getMethodName(), senderPort);
        outputData.writeBoolean(Japc2LvMethod.IS_ACTIVE.getMethodName(), isActivated);
        outputData.writeString(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName(), connectionId);
    }

    /**
     * Starts a subscription of type of JAPC, BLM and DIP
     *
     * @param inputDataReader reader of input parameters received from a labiew client
     * @param container is filled up with an information read with the inputDataReader
     * @param os OutputStream used for writing a result such as notifier port, sender port and sending them to a labiew
     *            client
     * @return labview client object which requests a subscription to start
     * @throws IOException
     * @throws ParameterException
     * @throws DipException
     */
    public LvClient startSubscription(DataContainer dataInput) throws IOException, ParameterException, DipException
    {

        // you can start a subscription only if you have an active connectionId for the labviewClient
        String connectionId = "-1";
        if (dataInput.exist(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName())){
            connectionId = dataInput.getString(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName());
        }
        else {
            connectionId = dataInput.getString(Japc2LvMethod.CLIENT_MACHINE.getMethodName());
        }
        //TODO: implement this!
        // if (version_number == empty? then skip connectionId check and don't throw
        
        

        
        if (connectionId.compareTo("-1") == 0){
            throw new IllegalArgumentException("LvClient not found, the subscription cannot be created");
            //TODO: implement function that handles both situations (for old API without id and new with) and make sure the error is only thrown in the new API (introduce a version number??)
        }
        


        else {
            Japc2LvMethod methodName = Japc2LvMethod.getEnum(dataInput.getString(Japc2LvMethod.METHOD_NAME.getMethodName()));
            Subscription subscription = null;
            LvClient lvClient = null;
            switch(methodName)
            {
            case INIT_SUB: 
            {
                subscription = subscriberFactory.createSubscriber(dataInput,connectionId);
                lvClient = subscriptionManager.startSubscription(subscription);
                break;
            }
            case INIT_SECURE_SUB:
            {
                subscription = subscriberFactory.createRdaSecureSubscription(dataInput,connectionId);
                
                lvClient = subscriptionManager.startSubscription(subscription);
                break;
            } 
            case INIT_SECURE_SUB_BY_LOCATION:
            {

                subscription = subscriberFactory.createRdaSecureSubscriptionByLocation(dataInput,connectionId);
                lvClient = subscriptionManager.startSubscription(subscription);
                break;
            } 
//            case INIT_SECURE_FILTERING_SUB: 
//            {
//                subscription = subscriberFactory.createJapcFesaSecureSubscriber(dataInput,connectionId);
//                lvClient = subscriptionManager.startSubscription(subscription);
//                break;
//            } 
//            case INIT_SECURE_FILTERING_SUB_BY_LOCATION:
//            {
//                subscription = subscriberFactory.createJapcFesaSecureByLocationSubscriber(dataInput,connectionId);
//                lvClient = subscriptionManager.startSubscription(subscription);        
//                break;
//            }
            default :
            {
                throw new IllegalArgumentException("Subscription method = " + methodName + " undefined for RIO service");
            }
            }
            return lvClient;
        }
    }

    /**
     * Creates and starts a subscription of type of JAPC, JAPC array call , FESA filtering ,BLM and DIP
     *
     * @param inputDataReader reader of input parameters received from a labiew client
     * @param containerWrapper is filled up with an information read with the inputDataReader
     * @param os OutputStream used for writing a result such as notifier port, sender port and sending them to a labiew
     *            client
     * @throws IOException
     * @throws ParameterException
     * @throws DipException
     */
    public synchronized void loggedInitSubscription(ContainerLoggingWrapper containerWrapper) 
            throws IOException,ParameterException,  IllegalArgumentException, DipException
    {

        DataContainer container = containerWrapper.getDataContainer();
        LvClient lvClient = startSubscription(container);

        if (lvClient == null) 
        {
            throw new IllegalArgumentException("Subscription wasn't started");
        }
    }

    /**
     * Stops a subscription due to the subscription stop request received from a labview client
     *
     * @param inputReader reader of input parameters received from a labiew client
     * @param stopContainer container containing a necessary info to find and stop a subscription
     * @throws IOException
     * @throws DipException
     * @throws ParameterException 
     */
    public synchronized void loggedStopSubscription(ContainerLoggingWrapper containerWrapper) 
            throws IOException, DipException, ParameterException
    {

        DataContainer dataInput = containerWrapper.getDataContainer();
        String url = dataInput.getString(Japc2LvMethod.URL.getMethodName());
        String selector = dataInput.getString(Japc2LvMethod.SELECTOR.getMethodName());
        String clientMachineName = dataInput.getString(Japc2LvMethod.CLIENT_MACHINE.getMethodName());
        String connectionId = "-1";
        if (!dataInput.exist(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName())) {
            connectionId = dataInput.getString(Japc2LvMethod.CLIENT_MACHINE.getMethodName());
        }
        else {
            connectionId = dataInput.getString(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName());
        }
        
        int subId = dataInput.getInt(Japc2LvMethod.SUB_ID.getMethodName());
        String subInitTime = dataInput.getString(Japc2LvMethod.SUB_INIT_TIME.getMethodName());

        SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, selector, Mode.UNKNOWN, clientMachineName,
                subId, "", "", subInitTime, null, null, "", false,connectionId);

        subscriptionManager.stopSubscription(subPrototype);
    }

    /**
     * Gets a JAPC parameter value and data information (time stamps and etc.)
     *
     * @param inputDataReader reader of input parameters received from a labiew client
     * @param container is filled up with an information read with the inputDataReader
     * @param os OutputStream is used for writing a JAPC parameter encoded
     * @throws IOException
     * @throws ParameterException
     */
    public void loggedGetJParameter(ContainerLoggingWrapper containerWrapper, DataContainer outputData)
            throws IOException, ParameterException
    {
        //Reading the information from Data DataContainer
        DataContainer dataInput = containerWrapper.getDataContainer();
        String url = dataInput.getString(Japc2LvMethod.URL.getMethodName());
        System.out.println(url);
        //Get JapcParameterValue
        AcquiredParameterValue apv = selectGetOperation(dataInput, url);
        //Extract the information from apv to JAPCAcqParameterField format
       // acqParameterParcer.getFieldData(simpleParameterValue, fieldName)
        ArrayList<JAPCAcqParameterField> acqParamFields = acqParameterParcer.getFieldsData(apv);
        System.out.println(acqParamFields.toString());
        checkUrlFormatted(url, acqParamFields);
        writeJapcDataInDataContainer(outputData, dataInput, url, apv, acqParamFields);
    }


    /**
     * @param outputData
     * @param dataInput
     * @param url
     * @param apv
     * @param acqParamFields
     * @throws IOException
     * @throws ParameterException
     */
    private void writeJapcDataInDataContainer(DataContainer outputData, DataContainer dataInput, String url,
                                        AcquiredParameterValue apv, ArrayList<JAPCAcqParameterField> acqParamFields) 
                                        throws IOException, ParameterException
    {
        JAPCMainInfo mainInfo;

        //TODO check if still exits
        if (dataInput.getByName(Japc2LvMethod.IS_OLD_VERSION.getMethodName()) != null)
        {
            // For old version
            DataContainer parameterValues = parameterValuesExtractor.getAllParameterValuesOldVersion(acqParamFields);
            outputData.writeCluster(Japc2LvMethod.DATA.getMethodName(), parameterValues);
            mainInfo = acqParameterParcer.getMainInfo(apv, true);
        } 
        else
        {
            // JAPC parameter data for cluster and single value
            mainInfo = acqParameterParcer.getMainInfo(apv, false);
            if (dataInput.isFieldCluster(Japc2LvMethod.DATA_TYPE.getMethodName()))
            {
                DataContainer dataType = dataInput.getCluster(Japc2LvMethod.DATA_TYPE.getMethodName());
                DataContainer parameterValues = parameterValuesExtractor.getParameterValues(acqParamFields, dataType);
                outputData.writeCluster(Japc2LvMethod.DATA.getMethodName(), parameterValues);
            } 
            else if (dataInput.isFieldSingleValue(Japc2LvMethod.DATA_TYPE.getMethodName()))
            {
                DataCluster data = dataInput.getByName(Japc2LvMethod.DATA_TYPE.getMethodName());
                DataType fieldType = data.getType();
                String fieldName = data.getTypeDescriptor().getFieldNameDecoded();
                parameterValuesExtractor.writeParameterValue(acqParamFields, fieldName, fieldType, outputData);
            }
            else if (dataInput.isFieldEmpty(Japc2LvMethod.DATA_TYPE.getMethodName()))
            {
                DataContainer parameterValues = parameterValuesExtractor.getAllParameterValues(acqParamFields);
                parameterValues.setName(url);
                outputData.writeCluster(Japc2LvMethod.DATA.getMethodName(), parameterValues);
            }
            else 
            {
                throw new ParameterException("\"Data type\" is not correct. Please, define correct \"Data type\". "
                        + "Cluster in clusters, clusters in arrays and variant in cluster are not allowed");
            }
        }
        // Data main Info
        String dataInfo = dataInput.getString(Japc2LvMethod.DATA_INFO.getMethodName());
        parameterValuesExtractor.writeDataInfo(dataInfo, mainInfo, outputData);
    }


    /**
     * @param url
     * @param acqParamFields
     * @throws ParameterException
     */
    private void checkUrlFormatted(String url, ArrayList<JAPCAcqParameterField> acqParamFields)
            throws ParameterException {
        if ((url.contains("#")) && acqParamFields.size() > 1)
        {
            throw new ParameterException("Can't extract a field for the device."
                    + " Please, remove the field from URL and define it in Data Type");
        }
    }


    /**
     * Select the get operation (secure or not) 
     * @param dataInput
     * @param url
     * @param apv
     * @return
     * @throws IOException
     * @throws ParameterException
     */
    private AcquiredParameterValue selectGetOperation(DataContainer dataInput, String url)
            throws IOException, ParameterException 
    {
        AcquiredParameterValue apv = null;

        String selector = dataInput.getString(Japc2LvMethod.SELECTOR.getMethodName());
        String methodStr = dataInput.getString(Japc2LvMethod.METHOD_NAME.getMethodName());
        
        Japc2LvMethod method = Japc2LvMethod.getEnum(methodStr);
        switch(method)
        {
        case GET_PARAMETER:
        {
            apv = apvObtainer.getJparameter(url, selector);
            break;
        }
        case GET_SECURE_PARAMETER:
        {
            // Read Token Info if GET_SECURE_PARAMETER
            String userName = dataInput.getString(Japc2LvMethod.USER.getMethodName());
            String password = dataInput.getString(Japc2LvMethod.PASSWORD.getMethodName());
            int tokenId = dataInput.getInt(Japc2LvMethod.TOKEN_ID.getMethodName());       
            System.out.println(userName);
            apv = apvObtainer.getJparameter(url, selector, userName, password, tokenId);
            System.out.println("got j parameter xd");
            break;
        }
        case GET_SECURE_BY_LOCATION_PARAMETER:
        {
            //Read Token Info if GET_SECURE_PARAMETER BY LOCATION
            String userName = dataInput.getString(Japc2LvMethod.USER.getMethodName());
            String locationName = dataInput.getString(Japc2LvMethod.LOCATION_NAME.getMethodName());
            int tokenId = dataInput.getInt(Japc2LvMethod.TOKEN_ID.getMethodName());

            //Obtain the value from device in JAPC format usign RBAC authentication
            apv = apvObtainer.getJparameterByLocation(url, selector, userName, locationName, tokenId);
            break;
        }
        default:
            throw new ParameterException("Unknown method name for JAPC Get operation, method = " + methodStr);
        }
        return apv;
    }

    /**
     * Sets a JAPC parameter value received from a LabView client
     *
     * @param inputData contains data to set
     * @throws IOException
     * @throws ParameterException
     */
    public void loggedSetJparameter(ContainerLoggingWrapper containerWrapper)
            throws IOException, ParameterException
    {
        DataContainer inputData = containerWrapper.getDataContainer();
        String url = inputData.getString(Japc2LvMethod.URL.getMethodName());
        MapParameterValue mpV = MapParameterValueFactory.newMapParameterValue();
        SimpleParameterValue spv = SimpleParameterValueFactory.newSimpleParameterValue();
  
        // generation JAPC parameter data to set        
        if (inputData.getByName(Japc2LvMethod.IS_OLD_VERSION.getMethodName()) != null)
        {         
            System.out.println("GET BY NA<ME?");

            DataContainer data = inputData.getCluster(Japc2LvMethod.DATA.getMethodName());
            acqParameterObtainer.extractParameterValues(data, mpV, false, url);
        }
        else if (inputData.isFieldCluster(Japc2LvMethod.DATA.getMethodName()))
        {
            DataContainer data = inputData.getCluster(Japc2LvMethod.DATA.getMethodName());
            acqParameterObtainer.extractParameterValues(data, mpV, true, url);
        }
        else if (inputData.isFieldSingleValue(Japc2LvMethod.DATA.getMethodName()))
        {
            System.out.println("JESTEM TUTAJ? CZY NIE JESTEM");
            DataCluster data = inputData.getByName(Japc2LvMethod.DATA.getMethodName());
            acqParameterObtainer.extractParameterValue(data, mpV, spv, true, url);
            System.out.println("Zycie to chuj : " + spv.getEnumItem().toString());
        }
        else
        {
            throw new ParameterException("\"Data\" is not correct. Please, define correct \"Data\". "
                    + "Cluster in clusters, clusters in arrays and variant in cluster are not allowed");
        }
        
   //    AcquiredParameterValue apv = acqParameterObtainer.createApv(url, strSelector, mpV);      
        selectSetOperation(inputData,mpV, spv, url);
    }


    /**
     * @param inputData
     * @param url
     * @param strSelector
     * @param apv
     * @throws IOException
     * @throws ParameterException
     */
    private void selectSetOperation(DataContainer inputData, MapParameterValue mpv, SimpleParameterValue spv, String url)
            throws IOException, ParameterException
    {
        String methodStr = inputData.getString(Japc2LvMethod.METHOD_NAME.getMethodName());
        Japc2LvMethod method = Japc2LvMethod.getEnum(methodStr);    
        String strSelector = inputData.getString(Japc2LvMethod.SELECTOR.getMethodName());

        switch(method)
        {
        case SET_PARAMETER:
        {
            apvObtainer.setParameter(mpv, url, strSelector);
            break;
        } 
        case SET_SECURE_PARAMETER: 
        {
            String userName = inputData.getString(Japc2LvMethod.USER.getMethodName());
            String password = inputData.getString(Japc2LvMethod.PASSWORD.getMethodName());
            int tokenSerialID = inputData.getInt(Japc2LvMethod.TOKEN_ID.getMethodName());
            System.out.println("spv: " + spv.getEnumItem().toString());
            apvObtainer.setSSecureParameter(spv, url, strSelector, userName, password, tokenSerialID);
            //apvObtainer.setSecureParameter(mpv, url, strSelector, userName, password, tokenSerialID);
            break;
        }
        case SET_SECURE_BY_LOCATION_PARAMETER:  
        {
            String userName = inputData.getString(Japc2LvMethod.USER.getMethodName());
            String locationName = inputData.getString(Japc2LvMethod.LOCATION_NAME.getMethodName());
            int tokenSerialID = inputData.getInt(Japc2LvMethod.TOKEN_ID.getMethodName());
            apvObtainer.setSecureParameterByLocation(mpv, url, strSelector, userName, locationName, tokenSerialID);
            break;
        }
        default:    
        {
            throw new ParameterException("Unknown method name for JAPC Get operation, method = " + methodStr);
        }
        }
    }

    /**
     * Retrieves an information about field_names and field_types from JapcParameterDescriptor
     * @param containerWrapper
     * @param dataOutput
     * @throws Exception 
     */
    public void loggedGetParameterDescription(ContainerLoggingWrapper containerWrapper, DataContainer dataOutput)
            throws Exception
    {
        DataContainer dataContainer = containerWrapper.getDataContainer();
        String url = dataContainer.getString(Japc2LvMethod.URL.getMethodName());
        JapcParameterDescriptor paramDescriptor = null;

        paramDescriptor = apvObtainer.getParameterDescriptor(url);


        dataOutput.writeString(Japc2LvMethod.PARAM_TYPE.getMethodName(), paramDescriptor.getType().toString());
       // System.out.println("Type from get: " + paramDescriptor.getType().toString());
        dataOutput.writeStringArr(Japc2LvMethod.FIELD_NAMES.getMethodName(), paramDescriptor.getFieldNames());
        dataOutput.writeStringArr(Japc2LvMethod.FIELD_TYPES.getMethodName(), paramDescriptor.getFieldDataTypes());
        

    }


}
