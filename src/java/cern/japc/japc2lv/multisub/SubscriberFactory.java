package cern.japc.japc2lv.multisub;

import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.ParameterException;
import cern.japc.japc2lv.japcService.Java2LvCaller;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.blm.BlmSubscription;
import cern.japc.japc2lv.multisub.blm.BlmUrl;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSubscription;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;
import cern.rade.japcnaming.Japc2LvMethod;

/**
 * Class to determinate the type of Subscription to create.
 * 
 * @author adediosf
 */
public class SubscriberFactory 
{

    public Subscription createSubscriber(DataContainer dataInput, String connectionId) 
            throws ParameterException, IOException 
    {
        Subscription subscriber = null;

        String url = dataInput.getString(Japc2LvMethod.URL.getMethodName());
        if (url.startsWith(BlmUrl.BLM_URL.getBlmUrl())) 
        {
            subscriber = createBlmSubscriber(dataInput);
        }
        else if (!url.startsWith(Java2LvCaller.DIP_URL_PREFIX)) 
        {
            subscriber = createRdaSubscriber(dataInput);
        }
        
        if (subscriber !=null) subscriber.setConnectionId(connectionId);
        return subscriber;
    }

    /**
     * Reads common data for subscriptions from dataInput
     *
     * @param dataInput
     * @return
     * @throws IOException
     * @throws ParameterException
     */
    protected SubscriptionPrototype readSubBaseData(DataContainer dataInput) 
            throws IOException, ParameterException 
    {
        String url = dataInput.getString(Japc2LvMethod.URL.getMethodName());
        String selector = dataInput.getString(Japc2LvMethod.SELECTOR.getMethodName());
        // String modeStr = dataInput.getString(Japc2LvMethod.MODE.getMethodName());
        Mode mode = Mode.RDA_SUB_PUSH;// Mode.getModeByName(modeStr);
        String machineName = dataInput.getString(Japc2LvMethod.CLIENT_MACHINE.getMethodName());
        int id = dataInput.getInt(Japc2LvMethod.SUB_ID.getMethodName());
        String applicationName = dataInput.getString(Japc2LvMethod.APPLICATION_NAME.getMethodName());
        String userName = dataInput.getString(Japc2LvMethod.USER.getMethodName());
        String subInitTime = dataInput.getString(Japc2LvMethod.SUB_INIT_TIME.getMethodName());
        String dataInfo = dataInput.getString(Japc2LvMethod.DATA_INFO.getMethodName());
        
        //first subscription
        String connectionId = "-1";
        try {

            if (dataInput.exist(dataInput.getString(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName()))) {
                connectionId = dataInput.getString(Japc2LvMethod.CLIENT_UNIQUE_ID.getMethodName());
            }
            else {
                connectionId = dataInput.getString(Japc2LvMethod.CLIENT_MACHINE.getMethodName());
            }

        }catch(Exception e) {}

        // JAPC parameter data
        DataContainer dataTypeCluster = null;
        DataCluster dataSimple = null;
        boolean isOldVersion = false;

        if (dataInput.getByName(Japc2LvMethod.IS_OLD_VERSION.getMethodName()) == null)
        {
            if (dataInput.isFieldCluster(Japc2LvMethod.DATA_TYPE.getMethodName())) 
            {
                dataTypeCluster = dataInput.getCluster(Japc2LvMethod.DATA_TYPE.getMethodName());
            } 
            else if (dataInput.isFieldSingleValue(Japc2LvMethod.DATA_TYPE.getMethodName()))
            {
                dataSimple = dataInput.getByName(Japc2LvMethod.DATA_TYPE.getMethodName());
            } 
            else if (dataInput.isFieldEmpty(Japc2LvMethod.DATA_TYPE.getMethodName())) 
            {
                dataSimple = null;
                dataTypeCluster = null;
            } 
            else 
            {
                throw new ParameterException("\"Data type\" is not correct. Please, define correct \"Data type\". "
                        + "Cluster in clusters, clusters in arrays and variant in cluster are not allowed");
            }
        } 
        else
        {
            isOldVersion = dataInput.getBoolean(Japc2LvMethod.IS_OLD_VERSION.getMethodName());
        }

        SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, selector, mode, machineName, id,
                applicationName, userName, subInitTime, dataTypeCluster, dataSimple, dataInfo, isOldVersion,connectionId);

        return subPrototype;
    }

    public RdaSubscription createRdaSubscriber(DataContainer dataInput) 
            throws IOException, ParameterException
    {

        SubscriptionPrototype subPrototype = readSubBaseData(dataInput);
        ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();

        RdaSubscription japcSubscriber = new RdaSubscription(subPrototype, dataToSend);
        return japcSubscriber;
    }

    public RdaSecureSubscription createRdaSecureSubscription(DataContainer dataInput, String connectionId) 
            throws IOException,ParameterException 
    {
        System.out.println("RDA: " + dataInput.toString());
        SubscriptionPrototype subPrototype = readSubBaseData(dataInput);
        System.out.println("prototyp");
        
        String password = dataInput.getString(Japc2LvMethod.PASSWORD.getMethodName());
        int requiredTokenId = dataInput.getInt(Japc2LvMethod.TOKEN_ID.getMethodName());
        System.out.println(password + " " + requiredTokenId);
        ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();

        System.out.println(dataToSend.toString());
        RdaSecureSubscription japcSecureSubscriber = new RdaSecureSubscription(subPrototype, dataToSend, password,
                requiredTokenId);
        
        System.out.println(connectionId);        
        japcSecureSubscriber.setConnectionId(connectionId);
        System.out.println("set up");
        return japcSecureSubscriber;
    }

    /**
     * To create a subscription secure with a token created by location.
     * @param dataInput
     * @param connectionId 
     * @return
     * @throws IOException
     * @throws ParameterException
     */
    public RdaSecureSubscription createRdaSecureSubscriptionByLocation(DataContainer dataInput, String connectionId) 
            throws IOException,ParameterException
    {
        SubscriptionPrototype subPrototype = readSubBaseData(dataInput);

        String locationName = dataInput.getString(Japc2LvMethod.LOCATION_NAME.getMethodName());
        int requiredTokenId = dataInput.getInt(Japc2LvMethod.TOKEN_ID.getMethodName());
        ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
        RdaSecureSubscription japcSecureSubscriber = new RdaSecureSubscription(subPrototype, dataToSend, requiredTokenId, locationName);
        japcSecureSubscriber.setConnectionId(connectionId);
        return japcSecureSubscriber;
    }

    
//    public FesaSecureSubscription createJapcFesaSecureSubscriber(DataContainer dataInput, String connectionId) 
//            throws IOException,ParameterException 
//    {
//        SubscriptionPrototype subPrototype = readSubBaseData(dataInput);
//
//        String password = dataInput.getString(Japc2LvMethod.PASSWORD.getMethodName());
//        int requiredTokenId = dataInput.getInt(Japc2LvMethod.TOKEN_ID.getMethodName());
//
//        String filterName = dataInput.getString(Japc2LvMethod.FILTER_NAME.getMethodName());
//        String filterStrValue = dataInput.getString(Japc2LvMethod.FILTER_VALUE.getMethodName());
//
//        // inject
//        ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//        FesaSecureSubscription fesaSecureSubscriber = new FesaSecureSubscription(subPrototype, dataToSend, filterName,
//                filterStrValue, password, requiredTokenId);
//        
//        fesaSecureSubscriber.setConnectionId(connectionId);
//        return fesaSecureSubscriber;
//    }
    
        
    /**
     * Creates a FesaSecure subscription when there is binary token instead nice login
     * @param dataInput
     * @param connectionId 
     * @return {@link FesaSecureSubscription}
     * @throws IOException
     * @throws ParameterException
     */
//    public FesaSecureSubscription createJapcFesaSecureByLocationSubscriber(DataContainer dataInput, String connectionId) 
//            throws IOException,ParameterException {
//        SubscriptionPrototype subPrototype = readSubBaseData(dataInput);
//
//        String locationName = dataInput.getString(Japc2LvMethod.LOCATION_NAME.getMethodName());
//        int requiredTokenId = dataInput.getInt(Japc2LvMethod.TOKEN_ID.getMethodName());
//
//        String filterName = dataInput.getString(Japc2LvMethod.FILTER_NAME.getMethodName());
//        String filterStrValue = dataInput.getString(Japc2LvMethod.FILTER_VALUE.getMethodName());
//
//        //inject
//        ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//        FesaSecureSubscription fesaSecureSubscriber = new FesaSecureSubscription(subPrototype, dataToSend, filterName,
//                filterStrValue, requiredTokenId, locationName);
//        fesaSecureSubscriber.setConnectionId(connectionId);
//        return fesaSecureSubscriber;
//    }
//
//
//    public FesaSubscription createJapcFesaSubscriber(DataContainer dataInput) 
//            throws IOException, ParameterException 
//    {
//
//        SubscriptionPrototype subPrototype = readSubBaseData(dataInput);
//        String filterName = dataInput.getString(Japc2LvMethod.FILTER_NAME.getMethodName());
//        String filterStrValue = dataInput.getString(Japc2LvMethod.FILTER_VALUE.getMethodName());
//
//        // inject
//        ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//        FesaSubscription fesaSubscriber = new FesaSubscription(subPrototype, dataToSend, filterName, filterStrValue);
//        return fesaSubscriber;
//    }

    public BlmSubscription createBlmSubscriber(DataContainer dataInput) 
            throws IOException, ParameterException
    {
        SubscriptionPrototype subPrototype = readSubBaseData(dataInput);
        ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
        if (subPrototype.getSelector().equals(""))
        {
            subPrototype.setSelector("UNKNOWN");
        }

        BlmSubscription subscriber = null;

        try 
        {
            subscriber = new BlmSubscription(subPrototype, dataToSend);
        }
        catch (Exception e) 
        {
            throw new IllegalArgumentException("Can't create subscription with selector= \""
                    + subPrototype.getSelector() + "\"");

        }
        return subscriber;
    }

}
