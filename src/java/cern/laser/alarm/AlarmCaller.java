package cern.laser.alarm;

import java.io.IOException;
import cern.rade.datacoding.DataContainer;
import cern.rade.logging.ContainerLoggingWrapper;

/**
 * Executing Alarms commands
 * 
 * @author ${user} 
 * @version $Revision$, $Date$, $Author$
 */
public class AlarmCaller
{

    /**
     * Activates alarm
     * @param containerWrapper
     * @throws IOException
     */
	public void loggedActivateAlarm(ContainerLoggingWrapper containerWrapper) 
	        throws IOException
	{

		DataContainer container = containerWrapper.getDataContainer();
		String alarmSource = container.getString(Alarm2LvMethods.ALARM_SOURCE.getMethodName());
		String problemKey = container.getString(Alarm2LvMethods.PROBLEM_KEY.getMethodName());

		AlarmManager alarmManager = new AlarmManager();
		alarmManager.activateAlarm(alarmSource, problemKey);
	}

	/**
	 * Terminates Alarm
	 * @param containerWrapper
	 * @throws IOException
	 */
	public void loggedTerminateAlarm(ContainerLoggingWrapper containerWrapper) 
	        throws IOException 
	{
		DataContainer container = containerWrapper.getDataContainer();
		String alarmSource = container.getString(Alarm2LvMethods.ALARM_SOURCE.getMethodName());
		String problemKey = container.getString(Alarm2LvMethods.PROBLEM_KEY.getMethodName());
		AlarmManager alarmManager = new AlarmManager();
		alarmManager.terminateAlarm(alarmSource, problemKey);
	}
	
	/**
	 * Terminates all alarms
	 * @param containerWrapper
	 * @throws IOException
	 */
	public void loggedTerminateAll(ContainerLoggingWrapper containerWrapper)
	        throws IOException
	{
		DataContainer container = containerWrapper.getDataContainer();
		String alarmSource = container.getString(Alarm2LvMethods.ALARM_SOURCE.getMethodName());

		AlarmManager alarmManager = new AlarmManager();
		alarmManager.terminateAllAlarms(alarmSource);
	}
}
