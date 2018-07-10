/**
 * 
 */
package cern.rade.logging;

import java.io.IOException;
import cern.rade.datacoding.DataContainer;
import cern.rade.japcnaming.Japc2LvMethod;

/**
 * Wrapper for DataContainer. Is used for AspectJ logging to log actions.
 * It has the method, user and password.
 * It implements the interface for logging.
 * @author atarasen
 *
 */
public class ContainerLoggingWrapper implements LVSActionInfo 
{
	
	DataContainer dataContainer;
	String clientMachine;
	String unknown = "UNKNOWN";
	
	public ContainerLoggingWrapper (DataContainer dataContainer, String clientMachine)
	{
		this.dataContainer = dataContainer;
		this.clientMachine = clientMachine;
	}

	public DataContainer getDataContainer()
	{
		return dataContainer;
	}

	@Override
	public String getActionMessage() 
	{
		return dataContainer.toString();
	}

	@Override
	public String getActionName() 
	{
		if (dataContainer.getByName(Japc2LvMethod.METHOD_NAME.getMethodName())!=null)
		{
			try
			{
				return dataContainer.getString(Japc2LvMethod.METHOD_NAME.getMethodName());
			}
			catch (IOException e) 
			{
				e.printStackTrace();
			} 
		} 
		return unknown;
	}

	@Override
	public String getApplicationName()
	{		
		if (dataContainer.getByName(Japc2LvMethod.APPLICATION_NAME.getMethodName())!=null)
		{
			try
			{
			    
			//    System.out.println("APPLICATION NAME: " + dataContainer.getString(Japc2LvMethod.APPLICATION_NAME.getMethodName()));
				return dataContainer.getString(Japc2LvMethod.APPLICATION_NAME.getMethodName());
			} 
			catch (IOException e)
			{
				e.printStackTrace();
			} 
		} 
		return unknown;
	}

	@Override
	public String getClientMachineName()
	{
		return clientMachine;
	}

	@Override
	public String getUserName()
	{
		if (dataContainer.getByName(Japc2LvMethod.USER.getMethodName())!=null)
		{
			try 
			{
				return dataContainer.getString(Japc2LvMethod.USER.getMethodName());
			}
			catch (IOException e)
			{
				e.printStackTrace();
			} 
		} 
		return unknown;	
	}		
}
