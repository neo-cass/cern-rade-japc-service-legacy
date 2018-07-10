package cern.rade.logging;

/**
 * Interface of the information needed for logging
 * @author atarasen
 *
 */
public interface LVSActionInfo 
{
	public String getActionName();
	public String getActionMessage();
	public String getClientMachineName();
	public String getUserName();
	public String getApplicationName();
}
