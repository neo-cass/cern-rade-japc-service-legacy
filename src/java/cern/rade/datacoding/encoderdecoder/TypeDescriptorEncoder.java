package cern.rade.datacoding.encoderdecoder;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import cern.rade.datacoding.DataType;
import cern.rade.datacoding.LVDataType;
import cern.rade.datacoding.TypeDescriptor;
/**
 * Encoding TypeDescriptor
 *http://zone.ni.com/reference/en-XX/help/371361H-01/lvconcepts/type_descriptors/
 * @author 
 */
public class TypeDescriptorEncoder 
{

    /** 
     * Encodes TypeDescriptor to send it to LabVIEW
     * @param typeDescriptor TypeDescriptor to encode
     * @return array the bytes to later encode as short array
     * @throws IOException
     */
	static public byte[] encodeTypeDescriptor(TypeDescriptor typeDescriptor)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		encodeTypeDescriptor(typeDescriptor, dos);
		return bos.toByteArray();
	}

	/**
	 * Write the string inside the DataOutputStream, first writes the length and then the bytes of the string
	 * @param str string to write
	 * @param dos Stream where it is written
	 * @throws IOException
	 */
	static private void writePascalString(String str, DataOutputStream dos)
	        throws IOException
	{
		dos.writeByte(str.length());
		dos.write(str.getBytes());
	}

	/**
	 * Encode the TypeDescritor inside the DataOutputStream
	 * @param typeDescriptor 
	 * @param dos data to send to labVIEW
	 * @throws IOException
	 */
	static public void encodeTypeDescriptor(TypeDescriptor typeDescriptor, DataOutputStream dos) 
	        throws IOException
	{

		//without size
		ByteArrayOutputStream localBos = new ByteArrayOutputStream();
		DataOutputStream localDos = new DataOutputStream(localBos);

		//Main data of TypeDescriptor
		if (typeDescriptor.getFieldNameDecoded()==null)
		{
			localDos.writeByte(LVDataType.SKIPPED_WITHOUT_NAME);
		}
		else
		{
			localDos.writeByte(LVDataType.SKIPPED_WITH_NAME);
		}

		byte type = getLVCodeByType(typeDescriptor.getType());
		localDos.writeByte(type);

		//Additional data for some types
		if (TypeDescriptorDecoder.isArray(type))
		{
		    //Flattened 32-bit integers that record the size, in elements, of each of the dimensions 
		    //of an array precede the data for a flattened array. 
		    //size.40.dimensions.size_in_elements_of_each_dimension.type_descriptor_of_the_elements_of_the_array
			short numOfDim = getNumOfDimOfArray(typeDescriptor.getType());
			localDos.writeShort(numOfDim);
			for (short i=0; i<numOfDim; i++)
			{
				//for every dimension it is needed to specify the size, if it is variable it's FFFF FFFF (2bytes of -1)
				localDos.writeInt(-1);
			}
			TypeDescriptorEncoder.encodeTypeDescriptor(typeDescriptor.getArrayElementTypeDescriptor(), localDos);

		} 
		else if (TypeDescriptorDecoder.isCluster(type)) 
		{
			//A flattened cluster is the concatenation, in cluster order, of the flattened data of its elements
		    //size.50.numberofitems.type_descriptor_of_eachelement
			short numOfElements = (short) typeDescriptor.getClusterElementsTypeDescriptors().size();
			localDos.writeShort(numOfElements);

			for (short i=0; i<numOfElements; i++)
			{
				TypeDescriptor elementTypeDescriptor = typeDescriptor.getClusterElementsTypeDescriptors().get(i);
				TypeDescriptorEncoder.encodeTypeDescriptor(elementTypeDescriptor, localDos);
			}
		}
		else if (TypeDescriptorDecoder.isString(type))
		{
			localDos.writeInt(-1);
		}
		else if (TypeDescriptorDecoder.isEnum(type))
		{
			short numOfItems = (short)typeDescriptor.getEnumItems().size();
			localDos.writeShort(numOfItems);
			for (String item: typeDescriptor.getEnumItems())
			{
				writePascalString(item, localDos);
			}
			if (localDos.size()%2!=0)
			{
				localDos.writeByte(0);
			}
		}

		if (typeDescriptor.getFieldNameDecoded()!=null)
		{
			writePascalString(typeDescriptor.getFieldNameDecoded(), localDos);
			if (localDos.size()%2!=0)
			{
				localDos.writeByte(0);
			}
		}

		//with size
		dos.writeShort(localDos.size()+2);
		dos.write(localBos.toByteArray());
	}

	/**
	 * Return the number of dimensions of the array
	 * @param type DataTyoe
	 * @return number of dimensions
	 */
	private static short getNumOfDimOfArray(DataType type)
	{
		if ((type == DataType.BOOLEAN_2D_ARR) ||
			(type == DataType.BYTE_2D_ARR) ||
			(type == DataType.INT_2D_ARR) ||
			(type == DataType.SHORT_2D_ARR) ||
			(type == DataType.LONG_2D_ARR) ||
			(type == DataType.FLOAT_2D_ARR) ||
			(type == DataType.DOUBLE_2D_ARR) ||
			(type == DataType.STRING_2D_ARR))
			return 2;

		if ((type == DataType.BOOLEAN_ARR) ||
				(type == DataType.BYTE_ARR) ||
				(type == DataType.INT_ARR) ||
				(type == DataType.SHORT_ARR) ||
				(type == DataType.LONG_ARR) ||
				(type == DataType.FLOAT_ARR) ||
				(type == DataType.DOUBLE_ARR) ||
				(type == DataType.STRING_ARR) ||
				(type == DataType.CLUSTER_ARR)||
				(type == DataType.CLUSTER_ARR_OLD_VERSION))
				return 1;

		return 0;
	}

	/**
     * Returns LVDataType according to the data code
     * @param type DataType
     * @return type of labVIEW data
     */
	private static byte getLVCodeByType(DataType type)
	{
		switch(type)
		{
			case BOOLEAN: return LVDataType.BOOL;
			case BYTE: return LVDataType.INT_8;
			case SHORT: return LVDataType.INT_16;
			case INT: return LVDataType.INT_32;
			case LONG: return LVDataType.INT_64;
			case FLOAT: return LVDataType.SGL;
			case DOUBLE: return LVDataType.DBL;
			case STRING: return LVDataType.STRING;
			case U8: return LVDataType.UINT_8;
			case U16: return LVDataType.UINT_16;
			case U32: return LVDataType.UINT_32;

			case ENUM8: return LVDataType.ENUM_8;
			case ENUM16: return LVDataType.ENUM_16;
			case ENUM32: return LVDataType.ENUM_32;

			case CLUSTER: return LVDataType.CLUSTER;
			case BOOLEAN_ARR: return LVDataType.ARRAY;
			case BYTE_ARR: return LVDataType.ARRAY;
			case SHORT_ARR: return LVDataType.ARRAY;
			case INT_ARR: return LVDataType.ARRAY;
			case LONG_ARR: return LVDataType.ARRAY;
			case FLOAT_ARR: return LVDataType.ARRAY;
			case DOUBLE_ARR: return LVDataType.ARRAY;
			case STRING_ARR: return LVDataType.ARRAY;
			case BOOLEAN_2D_ARR: return LVDataType.ARRAY;
			case BYTE_2D_ARR: return LVDataType.ARRAY;
			case SHORT_2D_ARR: return LVDataType.ARRAY;
			case INT_2D_ARR: return LVDataType.ARRAY;
			case LONG_2D_ARR: return LVDataType.ARRAY;
			case FLOAT_2D_ARR: return LVDataType.ARRAY;
			case DOUBLE_2D_ARR: return LVDataType.ARRAY;
			case STRING_2D_ARR: return LVDataType.ARRAY;
			case CLUSTER_ARR: return LVDataType.ARRAY;
			case CLUSTER_ARR_OLD_VERSION: return LVDataType.ARRAY;
			default: return LVDataType.UNKNOWN;
		}
	}
}
