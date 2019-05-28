package cern.rade.datacoding.encoderdecoder;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;

import cern.japc.core.ParameterException;
import cern.rade.datacoding.DataType;
import cern.rade.datacoding.LVDataType;
import cern.rade.datacoding.TypeDescriptor;
import cern.rade.datacoding.TypeDescriptorFactory;

/**
 * Decoding TypeDescriptor
 * 
 * @author ${user} 
 * @version $Revision$, $Date$, $Author$
 */
public class TypeDescriptorDecoder
{

    /**
     * Decodes TypeDescriptor from byte[] 
     * @param typeDescriptorData byte array with the data from labview
     * @return TypeDescriptor
     * @throws IOException
     * @throws ParameterException
     */
	static public TypeDescriptor decodeTypeDescriptor(byte[] typeDescriptorData) 
	        throws IOException, ParameterException
	{
		ByteArrayInputStream bis = new ByteArrayInputStream(typeDescriptorData);
		DataInputStream dis = new DataInputStream(bis);
		return decodeTypeDescriptor(dis);
	}

	/**
	 * Decodes TypeDescriptor of Array type from DataInputStream
	 * @param dis
	 * @return
	 * @throws IOException
	 * @throws ParameterException
	 */
	static private TypeDescriptor decodeArrayTypeDescriptor(DataInputStream dis)
	        throws IOException, ParameterException
	{

		short numberOfDim = dis.readShort();
		int[] dimLength = new int[numberOfDim];

		for (int i = 0; i < numberOfDim; i++)
		{
			dimLength[i] = dis.readInt();
		}

		TypeDescriptor elementTypeDescriptor = TypeDescriptorDecoder.decodeTypeDescriptor(dis);
		DataType dataType = getArrayType(elementTypeDescriptor.getType(), numberOfDim);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(dataType, elementTypeDescriptor, null);

		return typeDescriptor;
	}


	/**
	 * Decodes TypeDescriptor of Simple data type from DataInputStream
	 * @param dis
	 * @param lvType
	 * @return
	 * @throws IOException
	 */
	static private TypeDescriptor decodeSimpleTypeDescriptor(DataInputStream dis, byte lvType)
	        throws IOException
	{
		DataType dataType = getSimpleTypeByLVCode(lvType);
		if(isString(lvType))
		{
			dis.readInt();
		}

		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(dataType, null);

		return typeDescriptor;
	}

	/**
	 * Decodes TypeDescriptor of Cluster data type from DataInputStream
	 * @param dis
	 * @return
	 * @throws IOException
	 * @throws ParameterException
	 */
	static private TypeDescriptor decodeClusterTypeDescriptor(DataInputStream dis)
	        throws IOException, ParameterException
	{
		short numOfElements = dis.readShort();
		ArrayList<TypeDescriptor> typeDescriptors = new ArrayList<TypeDescriptor>();

		for (short i=0; i < numOfElements; i++)
		{
			TypeDescriptor typeDescriptor = decodeTypeDescriptor(dis);
			typeDescriptors.add(typeDescriptor);
		}

		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createClustertypeDescriptor(typeDescriptors, null);
		return typeDescriptor;
	}

	/**
	 * Decodes TypeDescriptor of Enum data type from DataInputStream
	 * @param dis
	 * @param lvType
	 * @return
	 * @throws IOException
	 * @throws ParameterException
	 */
	private static TypeDescriptor decodeEnumTypeDescriptor(DataInputStream dis, byte lvType) 
	        throws IOException, ParameterException
	{
		DataType dataType = getSimpleTypeByLVCode(lvType);
		short numOfElements = dis.readShort();
		ArrayList<String> enumItems = new ArrayList<String>();

		int bytesRead = 0;

		for (int i=0; i<numOfElements; i++)
		{
			String str = readPascalString(dis);
			enumItems.add(str);
			bytesRead += str.length() + 1;
		}

		if (bytesRead %2!=0) 
		{
			dis.readByte();
		}

		return TypeDescriptorFactory.createEnumTypeDescriptor(dataType, enumItems, null);
	}

	/**
	 * Reads Pascal string from DataInputStream
	 * @param dis
	 * @return
	 * @throws IOException
	 */
	static private String readPascalString(DataInputStream dis)
	        throws IOException
	{
		byte strSize = dis.readByte();
		Byte bt;

		String result = "";

		for (int i = 0; i < strSize; i++) 
		{
			bt = Byte.valueOf(dis.readByte());
			result += (char)bt.intValue();
		}

		return result;
	}


	/**
	 * Decodes TypeDescriptor from DataInputStream
	 * First reads the size of the data, then if there is a name for the type descriptor and the type of data and 
	 * it is decoded according to type of data
	 * @param dis
	 * @return TypeDescriptor decoded
	 * @throws IOException
	 * @throws ParameterException
	 */
	static public TypeDescriptor decodeTypeDescriptor(DataInputStream dis)
	        throws IOException, ParameterException
	{
		TypeDescriptor typeDescriptor = null;
		//With Flattened to String in LabVIEW, the array are mapped first with the number of elements preceded by 
		//the data itself
		short size = dis.readShort();
		size -=2;

		byte[] data = new byte[size];

		dis.read(data, 0, size);

		ByteArrayInputStream localBis = new ByteArrayInputStream(data);
		DataInputStream localDis = new DataInputStream(localBis);

		byte isNamed = localDis.readByte();
		byte type = localDis.readByte();
		size -=2;

		if (isArray(type))
		{
			typeDescriptor = decodeArrayTypeDescriptor(localDis);
		}
		else if(isCluster(type))
		{
			typeDescriptor = decodeClusterTypeDescriptor(localDis);
		}
		else if (isEnum(type))
		{
			typeDescriptor = decodeEnumTypeDescriptor(localDis, type);
		}
		else 
		{
			typeDescriptor = decodeSimpleTypeDescriptor(localDis, type);
		}

		//if there is name
		if (isNamed == LVDataType.SKIPPED_WITH_NAME)
		{
			String name = readPascalString(localDis);
			typeDescriptor.setFieldNameDecoded(name);
		}

		return typeDescriptor;
	}

	/**
	 * Checks if array data type
	 * @param code 
	 * @return true if it is an array, false if not
	 */
	public static boolean isArray(byte code)
	{
		return (code == LVDataType.ARRAY);
	}

	/**
	 * Checks if cluster data type
	 * @param code code readed from data
	 * @return true if it is a cluster, false if not
	 */
	public static boolean isCluster(byte code)
	{
		return (code == LVDataType.CLUSTER);
	}

	/**
	 * Checks if string data type
	 * @param code
	 * @return
	 */
	public static boolean isString(byte code){
		return (code == LVDataType.STRING);
	}

	/**
     * Checks if code is Enum data type
     * @param code code of the type of data
     * @return true if it is an enum, false if not
     */
    public static boolean isEnum(byte code) 
    {
        return ((code == LVDataType.ENUM_8)||(code == LVDataType.ENUM_16)||(code == LVDataType.ENUM_32));
    }


	/**
	 * Returns type of array
	 * @param elementType - element data type
	 * @param dim - dimension of array
	 * @return type of array
	 */
	private static DataType getArrayType(DataType elementType, short dim)
	{

		if (dim==1)
		{
			switch(elementType) 
			{
				case BOOLEAN: return DataType.BOOLEAN_ARR;
				case BYTE: return DataType.BYTE_ARR;
				case SHORT: return DataType.SHORT_ARR;
				case INT: return DataType.INT_ARR;
				case LONG: return DataType.LONG_ARR;
				case FLOAT: return DataType.FLOAT_ARR;
				case DOUBLE: return DataType.DOUBLE_ARR;
				case STRING: return DataType.STRING_ARR;
				case CLUSTER: return DataType.CLUSTER_ARR;
				default: return DataType.UNKNOWN;
			}
		}
		else if (dim==2)
		{
			switch(elementType)
			{
				case BOOLEAN: return DataType.BOOLEAN_2D_ARR;
				case BYTE: return DataType.BYTE_2D_ARR;
				case SHORT: return DataType.SHORT_2D_ARR;
				case INT: return DataType.INT_2D_ARR;
				case LONG: return DataType.LONG_2D_ARR;
				case FLOAT: return DataType.FLOAT_2D_ARR;
				case DOUBLE: return DataType.DOUBLE_2D_ARR;
				case STRING: return DataType.STRING_2D_ARR;
				default: return DataType.UNKNOWN;
			}
		} 
		else {
			return DataType.UNKNOWN;
		}
	}

	/**
	 * Returns data type according to LVDataType
	 * @param code
	 * @return type of data
	 */
	public static DataType getSimpleTypeByLVCode(byte code)
	{
		switch(code)
		{
			case LVDataType.BOOL: return DataType.BOOLEAN;
			case LVDataType.INT_8: return DataType.BYTE;
			case LVDataType.INT_16: return DataType.SHORT;
			case LVDataType.INT_32: return DataType.INT;
			case LVDataType.INT_64: return DataType.LONG;
			case LVDataType.SGL: return DataType.FLOAT;
			case LVDataType.DBL: return DataType.DOUBLE;
			case LVDataType.STRING: return DataType.STRING;

			//only for enum
			case LVDataType.ENUM_16: return DataType.ENUM16;
			case LVDataType.ENUM_8: return DataType.ENUM8;
			case LVDataType.ENUM_32: return DataType.ENUM32;
			case LVDataType.UINT_8: return DataType.U8;
			case LVDataType.UINT_16: return DataType.U16;
			case LVDataType.UINT_32: return DataType.U32;

			default: return DataType.UNKNOWN;
		}
	}

}
