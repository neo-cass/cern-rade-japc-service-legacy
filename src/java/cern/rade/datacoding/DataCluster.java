package cern.rade.datacoding;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.rade.datacoding.encoderdecoder.DataDecoder;
import cern.rade.japcnaming.Japc2LvMethod;

/**
 * Data cluster class
 * @author atarasen
 *
 */
public class DataCluster 
{
    private static final Logger LOGGER = LoggerFactory.getLogger(DataCluster.class);
    //this is the name of the field used to decoded, for example for data it will be "data"
    private final String fieldName;
    private final TypeDescriptor typeDescriptor;
    private byte[] data;

	@Override
	public String toString()
	{
		String dataAsString = "";

		dataAsString += fieldName + ": ";
		dataAsString += typeDescriptor.toString() + "=";
		try
		{
			if (!fieldName.equals(Japc2LvMethod.PASSWORD.getMethodName()))
			{
				dataAsString += DataDecoder.dataToString(typeDescriptor.getType(), data);
			}
		} 
		catch (IOException e)
		{
		    LOGGER.error(e.getMessage());
		}

		return dataAsString;
	}



	public DataCluster(String fieldName, TypeDescriptor fieldType, byte[] data)
	{
		this.fieldName = fieldName;
		this.data = data;
		this.typeDescriptor = fieldType;
	}

	public boolean dataEqual(DataCluster cluster)
	{

		boolean dataEquals = (this.data.length == cluster.getData().length);

		for (int i=0;i<data.length; i++)
		{
			dataEquals = dataEquals&&(this.data[i]==cluster.getData()[i]);
		}
		return (this.fieldName.equals(cluster.fieldName))&&
			(this.typeDescriptor.getType()==cluster.typeDescriptor.getType())&&
			dataEquals;
	}

	public String getFieldName() 
	{
		return fieldName;
	}

	public TypeDescriptor getTypeDescriptor()
	{
		return typeDescriptor;
	}

	public DataType getType()
	{
		return typeDescriptor.getType();
	}

	public boolean isSingleType()
	{
	    return typeDescriptor.isSingleType();
	}

	public byte[] getData() 
	{
		return data;
	}

	public void setData(byte[] data) 
	{
		this.data = data;
	}

    public boolean isUnknown() 
    {
        return typeDescriptor.isUnknown();
    }
}
