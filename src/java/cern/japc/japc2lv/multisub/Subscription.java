package cern.japc.japc2lv.multisub;

import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.ConcurrentLinkedQueue;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.japc2lv.mode.Mode;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;

public abstract class Subscription implements Observer, Comparable<SubscriptionPrototype> 
{
    protected String url;
    protected int subId;
    protected long notificationTime;
    protected String clientMachineName;
    protected String applicationName;
    protected String userName;
    protected ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend;
    protected String subInitTime;
    protected String selector;
    protected Mode mode;
    protected DataContainer dataTypeContainer = null;
    protected DataCluster dataTypeSingle = null;
    protected String dataInfo;
    protected boolean oldVersion;
    
    
    protected String connectionId = "-1";

    public boolean isOldVersion()
    {
        return oldVersion;
    }

    public DataContainer getDataTypeContainer()
    {
        return dataTypeContainer;
    }

    public DataCluster getDataTypeSingle()
    {
        return dataTypeSingle;
    }

    public Subscription(SubscriptionPrototype subPrototype, ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend)
    {
        this.url = subPrototype.getUrl();
        this.subId = subPrototype.getId();
        this.notificationTime = System.currentTimeMillis();
        this.clientMachineName = subPrototype.getMachineName();
        this.applicationName = subPrototype.getAppName();
        this.userName = subPrototype.getUserName();
        this.dataToSend = dataToSend;
        this.subInitTime = subPrototype.getSubInitTime();
        this.selector = subPrototype.getSelector();
        this.mode = subPrototype.getMode();
        this.dataTypeContainer = subPrototype.getDataTypeCluster();
        this.dataTypeSingle = subPrototype.getDataTypeSimple();
        this.dataInfo = subPrototype.getDataInfo();
        this.oldVersion = subPrototype.isOldVersion();
        this.connectionId = subPrototype.getConnectionId();
    }

    public String getDataInfo()
    {
        return dataInfo;
    }

    @Override
    public void update(Observable o, Object apv) 
    {
        
        

        if (apv instanceof AcquiredParameterValue) 
        {
            AcquiredParameterValue apvCasted = (AcquiredParameterValue) apv;
            dataToSend.add(apvCasted);
        } 
        else
        {
            throw new IllegalArgumentException("Apv argument whether is NULL or whether isn't type of AcquiredParameterValue");
        }
        

    }

    public String getSubInitTime()
    {
        return subInitTime;
    }

    public void setSubInitTime(String subInitTime)
    {
        this.subInitTime = subInitTime;
    }

    public ConcurrentLinkedQueue<AcquiredParameterValue> getDataToSend()
    {
        return dataToSend;
    }

    public void setDataToSend(ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend)
    {
        this.dataToSend = dataToSend;
    }

    public String getApplicationName()
    {
        return applicationName;
    }

    public void setApplicationName(String applicationName)
    {
        this.applicationName = applicationName;
    }

    public String getUserName()
    {
        return userName;
    }

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getClientMachineName() 
    {
        return clientMachineName;
    }

    public void setClientMachineName(String clientMachineName)
    {
        this.clientMachineName = clientMachineName;
    }

    public long getNotificationTime()
    {
        return notificationTime;
    }

    public void setNotificationTime(long notificationTime) 
    {
        this.notificationTime = notificationTime;
    }

    public int getSubId()
    {
        return subId;
    }

    public void setSubId(int subId)
    {
        this.subId = subId;
    }

    public String getUrl()
    {
        return url;
    }

    public void setUrl(String url)
    {
        this.url = url;
    }

    public String getSelector()
    {
        return selector;
    }

    public void setSelector(String selector)
    {
        this.selector = selector;
    }

    public Mode getMode()
    {
        return mode;
    }

    public void setMode(Mode mode) 
    {
        this.mode = mode;
    }

    //TODO compare also for any string in case there are not equal, -1 o 1
    @Override
    public int compareTo(SubscriptionPrototype subcriberPrototype)
    {
        String prototypeMachineName = subcriberPrototype.getMachineName();
        String prototypeSelector = subcriberPrototype.getSelector();
        String prototypeUrl = subcriberPrototype.getUrl();
        String prototypeInitTime = subcriberPrototype.getSubInitTime();
        long prototypeId = subcriberPrototype.getId();
        if (prototypeUrl.equals(url) && prototypeSelector.equals(selector)
                && prototypeMachineName.equals(clientMachineName) && prototypeId == subId
                && prototypeInitTime.equals(subInitTime)) 
        {
            return 0;
        }
//        else 
//        {
//            return (int) (this.subId - prototypeId);
//        }
        return -1;
    }

    @Override
    public String toString()
    {
        String str = "url - " + url + "\n" + "selector - " + selector + "\n" + "mode - " + mode.toString() + "\n"
                + "client machine name - " + clientMachineName + "\n" + "user name - " + userName + "\n" + "appName"
                + applicationName + "\n" + "subscriber ID - " + subId + "\n"
                + "Client Java ID - " + connectionId + "\n";

        return str;
    }

    public String getConnectionId() {
        return connectionId;
    }

    public void setConnectionId(String connectionId) {
        this.connectionId = connectionId;
    }
}
