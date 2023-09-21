/**
 * 
 */
package cern.rade.datacoding;

/**
 * Data types enumerator which represents all the types of data in DataCluster
 * @author atarasen
 *
 */
public enum DataType
{
	INT("int"),
	INT_ARR("int[]"),
	INT_2D_ARR("int[][]"),
	SHORT("short"),
	SHORT_ARR("short[]"),
	SHORT_2D_ARR("short[][]"),
	BYTE("byte"),
	BYTE_ARR("byte[]"),
	BYTE_2D_ARR("byte[][]"),
	LONG("long"),
	LONG_ARR("long[]"),
	LONG_2D_ARR("long[][]"),
	FLOAT("float"),
	FLOAT_ARR("float[]"),
	FLOAT_2D_ARR("float[][]"),
	BOOLEAN("boolean"),
	BOOLEAN_ARR("boolean[]"),
	BOOLEAN_2D_ARR("boolean[][]"),
	DOUBLE("double"),
	DOUBLE_ARR("double[]"),
	DOUBLE_2D_ARR("double[][]"),
	STRING("String"),
	STRING_ARR("String[]"),
	STRING_2D_ARR("String[][]"),
	CLUSTER("cluster"),
	CLUSTER_ARR("cluster[]"),
	CLUSTER_ARR_OLD_VERSION("cluster_old[]"),
	ENUM8("enum8"),
	ENUM16("enum16"),
	ENUM32("enum32"),
	U8("u8"),
	U16("u16"),
	U32("u32"),
	ENUM("enum"),
	ENUM_SET("enumSet"),
	ENUM_SET_ARR("enumSet[]"),
	DISCRETE_FUNCTION("discreteFunction"),
	DISCRETE_FUNCTION_LIST("discreteFunction[]"),
	NULL("null"),
	UNKNOWN("unknown");
	
	private final String name;	
	
	DataType (String name)
	{
		this.name = name;
	}
	
	public String getStringName()
	{
		return this.name;
	}
}
