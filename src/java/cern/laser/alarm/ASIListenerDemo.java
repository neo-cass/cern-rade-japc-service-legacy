package cern.laser.alarm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.laser.source.ext.AlarmInstance;
import cern.laser.source.ext.AlarmInstanceBuilder;
import cern.laser.source.ext.AlarmInstanceManager;
import cern.laser.source.ext.AlarmSourceFactory;
import cern.laser.source.ext.AlarmSourceManager;
import cern.laser.source.ext.FaultStateResolver;
import cern.laser.source.ext.impl.DefaultFaultStateResolver;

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

	    AlarmInstanceManager manager;
	    AlarmInstanceBuilder builder;

		FaultStateResolver res = new DefaultFaultStateResolver();

		AlarmSourceManager asm = AlarmSourceFactory.getSourceManager();
		asm.setResolver(res);
		asm.setOscillationControl(false);
		asm.setEnabled(true);
		asm.setBackupPeriod(900);
		asm.setAutoKeepAlive(true);
		asm.setStrictResolving(true);
		asm.setSourceName("TEST-SOURCE-2");

		try
		{
			asm.init();
		} 
		catch (Exception e)
		{
		    LOGGER.error(e.getMessage());
			System.exit(-1);
		}

		manager = asm.getManager();
		builder = AlarmSourceFactory.getBuilder();

		/*
		 * Create alarm source manager based on the default properties set in
		 * impl/laser.source.ext.properties. They may be overwritten as JVM
		 * system properties if necessary (at least source name!):
		 */
		// manager = ServiceLocator.getSingleton("alarmInstanceManager");
		/* Create an alarm instance builder to build alarm instances: */
		// builder = ServiceLocator.getPrototype("alarmInstanceBuilder");
		/* Create an example alarm using the builder: */
		AlarmInstance alarm1 = builder.clear().setProblemKey("LASER_TEST:SOURCE_TEST_2A:1").getInstance();
		AlarmInstance alarm2 = builder.clear().setProblemKey("LASER_TEST:SOURCE_TEST_2A:2").getInstance();

		/* Activate that alarm: */
		manager.activate(alarm1);
		manager.activate(alarm2);

		Thread.sleep(3 * 1000);

		manager.terminateAll();
		Thread.sleep(10 * 1000);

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
