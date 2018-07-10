package cern.rade.japc2lvcoding;

/**
 * Contains main information for AcquiredParameterValue from japc library.
 * 
 * @author atarasen
 *
 */
public class JAPCMainInfo
{
	private String parameterName = "none";
	private String selector = "none";
	private String type = "UNDEFINED";
	private String descriptor = "none";
	private String status = "none";
	private long acqStampMillis = -1;
	private long cycleStamp = -1;
	
	public String getParameterName() 
	{
		return parameterName;
	}
	public void setParameterName(String parameterName) 
	{
		this.parameterName = parameterName;
	}

	public String getSelector()
	{
		return selector;
	}
	
	public void setSelector(String selector)
	{
		this.selector = selector;
	}
	
	public String getType()
	{
		return type;
	}
	
	public void setType(String type)
	{
		this.type = type;
	}
	
	public String getDescriptor()
	{
		return descriptor;
	}
	
	public void setDescriptor(String descriptor) 
	{
		this.descriptor = descriptor;
	}
	
	public String getStatus() 
	{
		return status;
	}
	
	public void setStatus(String status)
	{
		this.status = status;
	}
	
	public long getAcqStampMillis() 
	{
		return acqStampMillis;
	}
	
	public void setAcqStampMillis(long acqStampMillis)
	{
		this.acqStampMillis = acqStampMillis;
	}
	
	public long getCycleStamp() 
	{
		return cycleStamp;
	}
	
	public void setCycleStamp(long cycleStamp) 
	{
		this.cycleStamp = cycleStamp;
	}
	
	
}
