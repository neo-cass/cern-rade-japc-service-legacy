package cern.laser.alarm;

public enum Alarm2LvMethods 
{
	ACTIVATE_ALARM("activateAlarm"),
	TERMINATE_ALARM("terminateAlarm"),
	TERMINATE_ALL("terminateAll"),
	ALARM_SOURCE("alarm source"),
	PROBLEM_KEY("problem key");

	private String methodName;

	/**
	 * Retrieves an Enum by its value
	 * 
	 * @param methodName
	 *            a value which is contained by Enum
	 * @return Enum corresponding to its value, or NULL in case if non of Emums
	 *         contains a value such as the method name argument
	 */
	public static Alarm2LvMethods getEnum(String methodName) 
	{
		Alarm2LvMethods[] values = Alarm2LvMethods.values();
		for (Alarm2LvMethods alarmMethod : values) 
		{
			String standartMethodName = alarmMethod.getMethodName();
			if (standartMethodName.equals(methodName))
			{
				return alarmMethod;
			}
		}
		return null;
	}

	/**
	 * Retrieves a TGM method name
	 * 
	 * @return
	 */
	public String getMethodName() 
	{
		return methodName;
	}

	private Alarm2LvMethods(String methodName)
	{
		this.methodName = methodName;
	}
}
