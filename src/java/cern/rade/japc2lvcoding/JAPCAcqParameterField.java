package cern.rade.japc2lvcoding;

import cern.rade.datacoding.DataType;

/**
 * Contains data for AcquiredParameterValue from japc library.
 * @author atarasen
 *
 */
public class JAPCAcqParameterField
{
	private String fieldName = new String();
	private DataType fieldType;
	private Object value = null;
	
	//for test
	public JAPCAcqParameterField(String fieldName, DataType fieldType, Object value)
	{
		this.fieldName=fieldName;
		this.fieldType=fieldType;
		this.value = value;		
	}

	
	public JAPCAcqParameterField()
	{
		
	}

	public String getFieldName()
	{
		return fieldName;
	}
	
	public void setFieldName(String fieldName) 
	{
		this.fieldName = fieldName;
	}
	
	public DataType getFieldType() 
	{
		return fieldType;
	}
	
	public void setFieldType(DataType fieldType)
	{
		this.fieldType = fieldType;
	}
	
	public Object getValue()
	{
		return value;
	}
	
	public void setValue(Object value)
	{
		this.value = value;
	}
}
