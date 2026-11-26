package cern.servicetools;

import java.io.IOException;
import java.io.OutputStream;

import cern.japc.core.ParameterException;

/**
 * To send the exceptions ocurred in the Java Code to LabVIEW
 * @author vshaipov
 *
 */
public class ExceptionSender
{
	/**
	 * Message of the exception as it is sent to LabVIEW. The JAPC LS3 ParameterException appends the parameter name
	 * to its message: the original message (the one older JAPC versions gave) is sent.
	 * @param e exception occurred
	 * @return the message of the exception, null if it has none
	 */
	public static String getMessageToSend(Throwable e)
	{
		if (e instanceof ParameterException)
		{
			return ((ParameterException) e).getOriginalMessage();
		}
		return e.getMessage();
	}

	/**
	 * Sends an exception occurred to a LabVIEW client client
	 * @param os Output stream
	 * @param e exception occurred
	 */
	public static void sendErrorMessage(OutputStream os, Throwable e)
	{
		try
		{
		    //do not fix this mistake "erorr"! It is also written like this in LV
			os.write("JAVA2LV erorr:".getBytes());
			if(e==null){
				os.write("error message is null".getBytes());
				return;
			}

			if (getMessageToSend(e) != null) {
			    os.write(getMessageToSend(e).getBytes());
            }
			else {
			    os.write("error message is null".getBytes());
            }
		
		} 
		catch (IOException e1) {
			e1.printStackTrace();
		}
	}

	/**
	 * Sends an exception occurred to a client with name of parameter
	 * @param os Output stream
	 * @param e exception occurred
	 */
	public static void sendErrorMessage(OutputStream os, Throwable e, String paramName)
	{
		try 
		{
		    //do not fix this mistake "erorr"! It is also written like this in LV
			os.write("JAVA2LV erorr:".getBytes());
			os.write((paramName + ": " + getMessageToSend(e)).getBytes());
		} 
		catch (IOException e1) 
		{
			e1.printStackTrace();
		}
	}
	
	/**
	 * Sends an exception occurred to a client without the JAVA2LV erorr message at the beginning.
	 * @param os to write
	 * @param e the exception occurred
	 */
	public static void sendErrorMessageWithNonJava2LV(OutputStream os, Throwable e)
	{
	    try 
	    {
	        os.write(getMessageToSend(e).getBytes());
	    }
	    catch(IOException e1)
	    {
	       e1.printStackTrace();
	    }
	}
}
