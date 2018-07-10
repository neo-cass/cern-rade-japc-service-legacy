package cern.japc.japc2lv.multisub;

import cern.japc.japc2lv.mode.Mode;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;

/**
 * Base class for Subscription.
 * 
 * @author adediosf
 */
public class SubscriptionPrototype
{
	private String url;
	private String selector;
	private Mode mode;
	private String machineName;
	private int id;
	private String appName;
	private String userName;
	private String subInitTime;
	
    protected String connectionId = "-1";

	
	
	private DataContainer dataTypeCluster;
	private DataCluster dataTypeSimple;
	private String dataInfo;
	
	private boolean oldVersion = false;
		
	
	public boolean isOldVersion()
	{
		return oldVersion;
	}

	public void setOldVersion(boolean oldVersion) 
	{
		this.oldVersion = oldVersion;
	}

	public SubscriptionPrototype(String url, String selector, Mode mode,
			String machineName, int id, String appName, String userName, 
			String subInitTime, DataContainer dataTypeCluster, DataCluster dataTypeSimple, String dataInfo, boolean isOldVersion, String connectionId)
	{
		this.url = url;
		this.selector = selector;
		this.mode = mode;
		this.machineName = machineName;
		this.id = id;
		this.appName = appName;
		this.userName = userName;
		this.subInitTime = subInitTime;
		this.dataTypeCluster = dataTypeCluster;
		this.dataTypeSimple = dataTypeSimple;
		this.dataInfo = dataInfo;
		this.oldVersion = isOldVersion;
		this.connectionId = connectionId;
	}

	public DataContainer getDataTypeCluster() 
	{
		return dataTypeCluster;
	}

	public void setDataTypeCluster(DataContainer dataTypeCluster)
	{
		this.dataTypeCluster = dataTypeCluster;
	}

	public DataCluster getDataTypeSimple()
	{
		return dataTypeSimple;
	}

	public void setDataTypeSimple(DataCluster dataTypeSimple)
	{
		this.dataTypeSimple = dataTypeSimple;
	}

	public String getDataInfo() 
	{
		return dataInfo;
	}

	public void setDataInfo(String dataInfo) 
	{
		this.dataInfo = dataInfo;
	}

	public String getSubInitTime()
	{
		return subInitTime;
	}

	public void setSubInitTime(String subInitTime)
	{
		this.subInitTime = subInitTime;
	}

	public String getAppName() 
	{
		return appName;
	}

	public void setAppName(String appName) 
	{
		this.appName = appName;
	}

	public String getUserName()
	{
		return userName;
	}

	public void setUserName(String userName)
	{
		this.userName = userName;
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

	public String getMachineName()
	{
		return machineName;
	}

	public void setMachineName(String machineName)
	{
		this.machineName = machineName;
	}
	
	public int getId()
	{
		return id;
	}

	public void setId(int id)
	{
		this.id = id;
	}

    public String getConnectionId() {
        return connectionId;
    }

    public void setConnectionId(String connectionId) {
        this.connectionId = connectionId;
    }

}
