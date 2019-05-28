package cern.japc.japc2lv.apvobtainer;

import cern.japc.value.Type;

/**
 * JapcParameter properties container used for ParamDescription.vi
 *
 */
public class JapcParameterDescriptor
{
	private final Type type;
	private final String[] fieldNames;
	private final String[] fieldDataTypes;

	public JapcParameterDescriptor(Type type, String[] fieldNames, String[] fieldTypes)
	{
		this.type = type;
		this.fieldNames = fieldNames;
		this.fieldDataTypes = fieldTypes;
	}

	public Type getType() 
	{
		return type;
	}

	public String[] getFieldNames()
	{
		return fieldNames;
	}

	public String[] getFieldDataTypes()
	{
		return fieldDataTypes;
	}

}
