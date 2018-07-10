package cern.laser.alarm;

import java.util.ArrayList;
import java.util.List;

import cern.laser.source.ext.AlarmInstance;
import cern.laser.source.ext.AlarmInstanceManager;
import cern.laser.source.ext.AlarmSourceManager;

public class AlarmWrapper
{
	private String alarmSourceName;
	private AlarmSourceManager alarmSourceManager;
	private List<AlarmInstance> alarmList = new ArrayList<AlarmInstance>();
	private AlarmInstanceManager instanceManager;

	public String getAlarmSourceName()
	{
		return alarmSourceName;
	}

	public void setAlarmSourceName(String alarmSourceName) 
	{
		this.alarmSourceName = alarmSourceName;
	}

	public AlarmSourceManager getAlarmSourceManager() 
	{
		return alarmSourceManager;
	}

	public void setAlarmSourceManager(AlarmSourceManager alarmSourcesManager)
	{
		this.alarmSourceManager = alarmSourcesManager;
	}

	public void setAlarmList(List<AlarmInstance> alarmList)
	{
		this.alarmList = alarmList;
	}

	public List<AlarmInstance> getAlarmList()
	{
		return alarmList;
	}

	public AlarmInstanceManager getInstanceManager() 
	{
		return instanceManager;
	}

	public void setInstanceManager(AlarmInstanceManager instanceManager) 
	{
		this.instanceManager = instanceManager;
	}

}
