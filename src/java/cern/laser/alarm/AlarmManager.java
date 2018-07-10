package cern.laser.alarm;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import cern.laser.source.ext.AlarmInstance;
import cern.laser.source.ext.AlarmInstanceBuilder;
import cern.laser.source.ext.AlarmSourceFactory;
import cern.laser.source.ext.AlarmSourceManager;
import cern.laser.source.ext.FaultStateResolver;
import cern.laser.source.ext.impl.DefaultFaultStateResolver;

/**
 * 
 * @author ${user} 
 * @version $Revision$, $Date$, $Author$
 */
public class AlarmManager
{

	private static AlarmInstanceBuilder builder = AlarmSourceFactory.getBuilder();

	public static AlarmInstanceBuilder getBuilder()
	{
		return builder;
	}

	private AlarmSourceManager createAlarmSourceManager(String alarmSource) 
	{
		FaultStateResolver res = new DefaultFaultStateResolver();

		AlarmSourceManager asm = AlarmSourceFactory.getSourceManager();
		asm.setResolver(res);
		asm.setOscillationControl(false);
		asm.setEnabled(true);
		asm.setBackupPeriod(900);
		asm.setAutoKeepAlive(true);
		asm.setStrictResolving(true);
		asm.setSourceName(alarmSource);

		try
		{
			asm.init();
		} 
		catch (Exception e)
		{
			throw new IllegalArgumentException("Alarm Source Manager coudm't be initialized. The Alarm Source might be incorrect");
		}
		return asm;
	}

	private AlarmWrapper createAlarmWrapper(String alarmSourceName,	String problemKey)
	{
		AlarmInstance alarm = builder.clear().setProblemKey(problemKey).getInstance();

		AlarmWrapper newAlarmWrapper = new AlarmWrapper();
		AlarmSourceManager alarmSourceManager = createAlarmSourceManager(alarmSourceName);
		newAlarmWrapper.setAlarmSourceManager(alarmSourceManager);
		newAlarmWrapper.setAlarmSourceName(alarmSourceName);
		newAlarmWrapper.setInstanceManager(alarmSourceManager.getManager());
		ArrayList<AlarmInstance> alarmList = new ArrayList<AlarmInstance>();
		alarmList.add(alarm);
		newAlarmWrapper.setAlarmList(alarmList);

		return newAlarmWrapper;
	}

	private AlarmWrapper getAlarmWrapperInstance(String alarmSourceName,String problemKey)
	{

		ConcurrentLinkedQueue<AlarmWrapper> alarmWrapperList = AlarmService.getAlarmWrapperList();
		for (AlarmWrapper alarmWrp : alarmWrapperList) 
		{
			if (alarmWrp.getAlarmSourceName().equals(alarmSourceName))
			{
				return alarmWrp;
			}
		}

		AlarmWrapper newAlarmWrapper = createAlarmWrapper(alarmSourceName,
				problemKey);
		alarmWrapperList.add(newAlarmWrapper);
		return newAlarmWrapper;
	}

	/**
	 * Activates alarm
	 * @param alarmSourceName
	 * @param problemKey
	 */
	public void activateAlarm(String alarmSourceName, String problemKey)
	{
		AlarmInstanceBuilder clearBuilder = builder.clear();
		AlarmInstanceBuilder builderWithProblemKey = clearBuilder.setProblemKey(problemKey);
		AlarmInstance alarm = builderWithProblemKey.getInstance();

		AlarmWrapper alarmWrapper = getAlarmWrapperInstance(alarmSourceName,problemKey);

		List<AlarmInstance> alarmList = alarmWrapper.getAlarmList();

		for (AlarmInstance alarmInstance : alarmList) 
		{
			if (alarmInstance.getProblemKey().equals(problemKey)) 
			{
				alarmWrapper.getInstanceManager().activate(alarmInstance);
				return;
			}
		}
		alarmList.add(alarm);
		alarmWrapper.getInstanceManager().activate(alarm);
	}

	/**
	 * Terminates alarm
	 * @param alarmSourceName
	 * @param problemKey
	 */
	public void terminateAlarm(String alarmSourceName, String problemKey) 
	{
		AlarmWrapper alarmWrapper = getAlarmWrapperInstance(alarmSourceName,problemKey);

		List<AlarmInstance> alarmList = alarmWrapper.getAlarmList();
		for (AlarmInstance alarmInstance : alarmList) 
		{
			if (alarmInstance.getProblemKey().equals(problemKey))
			{
				alarmWrapper.getInstanceManager().terminate(alarmInstance);
				return;
			}
		}
	}

	/**
	 * Terminates all alarms
	 * @param alarmSourceName
	 */
	public void terminateAllAlarms(String alarmSourceName) 
	{
		ConcurrentLinkedQueue<AlarmWrapper> wrapperList = AlarmService.getAlarmWrapperList();
		for (AlarmWrapper alarmWrapper : wrapperList)
		{
			if (alarmWrapper.getAlarmSourceName().equals(alarmSourceName))
			{
				alarmWrapper.getInstanceManager().terminateAll();
			}
		}
	}
}
