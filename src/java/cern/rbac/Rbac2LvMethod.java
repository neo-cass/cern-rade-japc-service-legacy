package cern.rbac;


public enum Rbac2LvMethod 
{
    METHOD_NAME("method"), //added when it was splitted in two services
	CREATE_NEW_TOKEN("createNewToken"),
	ADD_TOKEN_BY_LOCATION("addTokenByLocation"), //add token in location that was already created
	REMOVE_TOKEN_BY_LOCATION("removeTokenByLocation"),//to remove a token created with rbac in location
	REMOVE_ALL_TOKENS("removeAllTokens"),
	REMOVE_TOKEN_BY_ID("removeTokenByID"),
	TOKEN("token"),
	TOKEN_ID("tokenId"), //added for removethistoken operation in japc
	BINARY_TOKEN("binaryToken"),
    PASSWORD("password"), //added when it was splitted in two services
	SERIAL_ID("serialId"),
	AUTH_TIME("authTime"),
	EXPR_TIME("exprTime"),
	APP_NAME("appName"), 
	IS_APP_CRITICAL("isAppCritical"),
    APP_TIMEOUT("appTimeOut"),
    LOCATION_NAME("locationName"),
    LOCATION_ADDRESS("locationAddress"),
    IS_AUTH_REQIRED("isAuthRequred"),
    USER("user"),
    ROLES("roles");
	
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
	public static Rbac2LvMethod getEnum(String methodName) 
	{
		Rbac2LvMethod[] values = Rbac2LvMethod.values();
		for (Rbac2LvMethod rbac2LvMethod : values) 
		{
			String standatrMethodName = rbac2LvMethod.getMethodName();
			if (standatrMethodName.equals(methodName))
			{
				return rbac2LvMethod;
			}
		}
		return null;
	}

	private Rbac2LvMethod(String methodName)
	{
		this.methodName = methodName;
	}	
}
