package cern.laser.alarm;

import java.io.IOException;
import java.util.List;

import cern.laserlw.base.message.AlarmCacheStatus;
import cern.laserlw.source.AlarmSource;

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
	public void loggedActivateAlarm(AlarmSource source, AlarmCacheStatus alarm) 
	        throws IOException
	{
          
        try {
            source.activate(alarm);
        } catch (Exception e) {
           System.out.println("Not able to active alarm: " + alarm.getAlarmId() + " of the source: " + source.getId());
        }
	}

	/**
	 * Terminates Alarm
	 * @param containerWrapper
	 * @throws IOException
	 */
	public void loggedTerminateAlarm(AlarmSource source, AlarmCacheStatus alarm) 
	        throws IOException 
	{

        try {
            source.terminate(alarm);
        } catch (Exception e) {
            // TODO Auto-generated catch block
            System.out.println("Not able to terminate alarm: " + alarm.getAlarmId() + " of the source: " + source.getId());
        }
        //alarmList, check if empty and kill
        
	}
	
	/**
	 * Terminates all alarms
	 * @param containerWrapper
	 * @throws IOException
	 */
	public void loggedTerminateAll(AlarmSource source, List<AlarmCacheStatus> alarmList) 
	        throws IOException
	{
        for(AlarmCacheStatus alarm : alarmList)
        {
            source.terminate(alarm);
        }
        if(alarmList.isEmpty())
        {
            source.stop();
        }
        
    }
}
