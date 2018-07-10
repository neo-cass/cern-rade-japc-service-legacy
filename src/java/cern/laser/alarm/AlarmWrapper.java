package cern.laser.alarm;

import java.util.ArrayList;
import java.util.List;

import cern.laserlw.base.message.AlarmCacheStatus;
import cern.laserlw.source.AlarmSource;


public class AlarmWrapper
{
	private String alarmSourceName;
	private String problemKey;

	private List<AlarmCacheStatus> alarmList = new ArrayList<AlarmCacheStatus>();

	public AlarmCacheStatus init(AlarmSource source, String problemKey)
	{
	    AlarmCacheStatus alarm = source.getHandle(problemKey);
	    alarmList.add(alarm);
	    setProblemKey(problemKey);
	    setAlarmSourceName(source.getId());
	    System.out.println("Alarm id: " + alarm.getAlarmId() +" " + getAlarmSourceName());
	    return alarm;
	}
	public void removeAlarm(AlarmCacheStatus alarm)
	{
	    alarmList.remove(alarm);
	}
	public String getProblemKey()
	{
	    return problemKey;
	}

	public String getAlarmSourceName()
	{
		return alarmSourceName;
	}

	public void setAlarmSourceName(String alarmSourceName) 
	{
		this.alarmSourceName = alarmSourceName;
	}

	public void setProblemKey(String problemKey)
	{
	    this.problemKey = problemKey;
	}
	public void setAlarmList(List<AlarmCacheStatus> alarmList)
	{
		this.alarmList = alarmList;
	}

	public List<AlarmCacheStatus> getAlarmList()
	{
		return alarmList;
	}

}
