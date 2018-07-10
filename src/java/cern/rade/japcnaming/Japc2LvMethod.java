package cern.rade.japcnaming;
/**
 * 
 * This class contains all names of the japc2lv methods. They are mostly used in
 * {@link JapcService} servlet for distinguishing of which JAPC method should be
 * called on a certain moment
 * 
 * @author vshaipov
 * 
 */
public enum Japc2LvMethod
{
	STOP_SUBSCRIPTION("stop subscription"),
	OBTAIN_LVCLIENT("obtain lvclient"),
	INIT_SUB("init subscription"),
	INIT_SECURE_SUB("init secure sub"),
	INIT_SECURE_FILTERING_SUB("init secure filtering sub"),
	INIT_ARRAY_CALL_SUBSCRIPTION("array call init subscription"),
	INIT_ARRAY_CALL_SECURE_SUBSCRIPTION("array call init secure sub"),
	INIT_SECURE_SUB_BY_LOCATION("initSecureSubByLocation"),
	INIT_SECURE_FILTERING_SUB_BY_LOCATION("initSecureFilteringSubByLocation"),
	GET_PARAMETER("getJParameter"),
	GET_SECURE_PARAMETER("getJsecureParameter"),
	GET_SECURE_BY_LOCATION_PARAMETER("getJsecureByLocationParameter"),
	GET_ENUM_ITEMS("get enum items"),
	ARRAY_CALL_GET("array call get"),
	ARRAY_CALL_SECURE_GET("array call secure get"),
	SET_PARAMETER("setJParameter"),
	SET_SECURE_PARAMETER("setSecureJParameter"),
	SET_SECURE_BY_LOCATION_PARAMETER("setJsecureByLocationParameter"),
	METHOD_NAME("method"),
	URL("URL"),
	SELECTOR("selector"),
	DATA_TYPE("dataType"),
	DATA("data"),
	DATA_INFO("dataInfo"),
	DATA_INFO_NONE("none"),
	DATA_INFO_ALL("all info"),
	DATA_INFO_ACQ_STAMP("acq stamp"),
	CYCLE_STAMP("cycleStamp"),
	STATUS("status"),
	CLIENT_MACHINE ("clientMachine"),
	NOTIF_PORT("notifierPort"),
	SENDER_PORT("senderPort"),
	IS_ACTIVE("isActiveFieldName"),
	MODE("mode"),
	SUB_ID("subId"),
	APPLICATION_NAME("appName"),
	USER("user"),
	PASSWORD("password"),
	SUB_INIT_TIME("subInitTime"),
	TOKEN_ID("tokenId"),
	FILTER_NAME("filterName"),
	FILTER_VALUE("filterValue"),
	PARAM_TYPE("paramType"),
	IS_OLD_VERSION("isOldVersion"),
	GET_DEVICE_PROPERTIES("readDevicePopertyNames"),
	GET_DEVICE_ACTIVE_CYCLES("readCycleNames"),
	GET_MACHINE_NAMES("readMachineNames"),
	GET_GROUPS("readGroups"),
	GET_ALL_CYCLES("getAllCycles"),
	GET_ACTIVE_CYCLES("getActiveCycles"),
	DEVICE_NAME("device name"),
	MACHINE_NAME("machine name"),
	GROUP_NAME("group name"),
	GET_DESCRIPTION("get description"),
	FIELD_NAMES("field names"),
	FIELD_TYPES("field types"),
    LOCATION_NAME("locationName"), //added for the rbac token by location functionality
	ERROR ("error"),
    CLIENT_UNIQUE_ID ("clientJavaId");

	
	
	private final String methodName;

	/**
	 * Retrieves a method name
	 * 
	 * @return a value containing by the Enum
	 */
	public String getMethodName()
	{
		return methodName;
	}

	/**
	 * Retrieves an Enum by its value
	 * 
	 * @param methodName
	 *            a value which is contained by Enum
	 * @return Enum corresponding to its value, or NULL in case if non of Emums
	 *         contains a value such as the method name argument
	 */
	public static Japc2LvMethod getEnum(String methodName)
	{
		Japc2LvMethod[] values = Japc2LvMethod.values();
		for (Japc2LvMethod japc2LvMethod : values) 
		{
			String standatrMethodName = japc2LvMethod.getMethodName();
			if (standatrMethodName.equals(methodName))
			{
				return japc2LvMethod;
			}
		}
		return null;
	}

	private Japc2LvMethod(String methodName)
	{
		this.methodName = methodName;
	}
}
