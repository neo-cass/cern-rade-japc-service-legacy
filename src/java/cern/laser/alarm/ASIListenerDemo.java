package cern.laser.alarm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class ASIListenerDemo 
{
	// private static final String PROBLEM_KEY_1 =
	// "LASER_TEST:MULTI_CHILD_1B:1"; // private static final String
	// PROBLEM_KEY_2 = "LASER_TEST:MULTI_CHILD_2B:1"; // private static final
	// String PROBLEM_KEY_3 = "LASER_TEST:MULTI_CHILD_3B:1";

    private final static Logger LOGGER = LoggerFactory.getLogger(ASIListenerDemo.class);

	public ASIListenerDemo()
	        throws InterruptedException
	{

	  

	}

	public static void main(String[] args) 
	{
		try
		{
			new ASIListenerDemo();
		} 
		catch (Exception e)
		{
		    LOGGER.error(e.getMessage());
		}
		System.exit(0);
	}
}
