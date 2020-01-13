 /**
 *
 */
package cern.rade.datacoding;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cern.japc.core.ParameterException;
import cern.rade.datacoding.encoderdecoder.DataContainerDecoder;
import cern.rade.datacoding.encoderdecoder.DataContainerEncoder;
import cern.rade.datacoding.encoderdecoder.DataDecoder;
import cern.rade.datacoding.encoderdecoder.DataEncoder;

/**
 * Data container which contains a collection of DataCluster
 * @author atarasen
 *
 */
public class DataContainer 
{

	private ContainerType type;
	private final ArrayList<DataCluster> dataClusters;

	//was created only for all data container
	private String name = null;

	public List<DataCluster> getDataClusters() 
	{
		return dataClusters;
	}

	public ContainerType getType()
	{
		return type;
	}


	public DataContainer(ContainerType type,ArrayList<DataCluster> dataClusters)
	{
		this.type = type;
		this.dataClusters = dataClusters;
	}

	public DataContainer(ContainerType type)
	{
		this.type = type;
		this.dataClusters = new ArrayList<DataCluster>();
	}

	/** 
	 * Get the data cluster with the fieldname as the fieldname enter by the parameter
	 * @param fieldName
	 * @return DataCluster in case if exits or null if not
	 */
	public DataCluster getByName(String fieldName)
	{
		for(int i=0; i<dataClusters.size(); i++)
		{
			DataCluster dataCluster = dataClusters.get(i);
			if (dataCluster.getFieldName().equals(fieldName))
			{
				return dataCluster;
			}
		}
		return null;
	}

	public DataInputStream getDisByNameAndType(String fieldName, DataType fieldType)
	{
		DataCluster dataCluster = getByName(fieldName);
		if ((dataCluster!=null)&&
				(dataCluster.getTypeDescriptor().getType()==fieldType))
		{
			ByteArrayInputStream bis = new ByteArrayInputStream(dataCluster.getData());
			DataInputStream dis = new DataInputStream(bis);
			return dis;
		}
		throw new IllegalArgumentException("DataContainer.java: Field \"" + fieldName + "\" and type \"" +
				fieldType.getStringName() + "\" not found");
	}

	public String getString(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.STRING);
		return DataDecoder.readString(dis);
	}

	public void writeString(String fieldName, String value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeString(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.STRING, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public String[] getStringArr(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.STRING_ARR);
		return DataDecoder.readStringArr(dis);
	}

	public void writeStringArr(String fieldName, String[] value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeStringArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.STRING, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.STRING_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);	
		dataClusters.add(dataCluster);
	}

	public String[][] getString2DArr(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.STRING_2D_ARR);
		return DataDecoder.readString2DArr(dis);
	}

	public void writeString2DArr(String fieldName, String[][] value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeString2DArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.STRING, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.STRING_2D_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public boolean getBoolean(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.BOOLEAN);
		return DataDecoder.readBoolean(dis);
	}

	public void writeBoolean(String fieldName, boolean value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeBoolean(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.BOOLEAN, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public boolean[] getBooleanArr(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.BOOLEAN_ARR);
		return DataDecoder.readBooleanArr(dis);
	}

	public void writeBooleanArr(String fieldName, boolean[] value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeBooleanArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.BOOLEAN, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.BOOLEAN_ARR, elementTypeDescriptor, fieldName);

		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public boolean[][] getBoolean2DArr(String fieldName) throws IOException{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.BOOLEAN_2D_ARR);
		return DataDecoder.readBoolean2DArr(dis);
	}

	public void writeBoolean2DArr(String fieldName, boolean[][] value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeBoolean2DArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.BOOLEAN, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.BOOLEAN_2D_ARR, elementTypeDescriptor, fieldName);

		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public byte getByte(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.BYTE);
		return DataDecoder.readByte(dis);
	}

	public void writeByte(String fieldName, byte value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeByte(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.BYTE, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public byte[] getByteArr(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.BYTE_ARR);
		return DataDecoder.readByteArr(dis);
	}

	public void writeByteArr(String fieldName, byte[] value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeByteArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.BYTE, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.BYTE_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public byte[][] getByte2DArr(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.BYTE_2D_ARR);
		return DataDecoder.readByte2DArr(dis);
	}

	public void writeByte2DArr(String fieldName, byte[][] value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeByte2DArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.BYTE, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.BYTE_2D_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public short getShort(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.SHORT);
		return DataDecoder.readShort(dis);
	}

	public void writeShort(String fieldName, short value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeShort(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.SHORT, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public short[] getShortArr(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.SHORT_ARR);
		return DataDecoder.readShortArr(dis);
	}

	public void writeShortArr(String fieldName, short[] value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeShortArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.SHORT, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.SHORT_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public short[][] getShort2DArr(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.SHORT_2D_ARR);
		return DataDecoder.readShort2DArr(dis);
	}

	public void writeShort2DArr(String fieldName, short[][] value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeShort2DArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.SHORT, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.SHORT_2D_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}


	public int getInt(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.INT);
		return DataDecoder.readInt(dis);
	}

	public void writeInt(String fieldName, int value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeInt(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.INT, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public int[] getIntArr(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.INT_ARR);
		return DataDecoder.readIntArr(dis);
	}

	public void writeIntArr(String fieldName, int[] value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeIntArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.INT, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.INT_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public int[][] getInt2DArr(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.INT_2D_ARR);
		return DataDecoder.readInt2DArr(dis);
	}

	public void writeInt2DArr(String fieldName, int[][] value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeInt2DArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.INT, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.INT_2D_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public long getLong(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.LONG);
		return DataDecoder.readLong(dis);
	}

	public void writeLong(String fieldName, long value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeLong(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.LONG, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public long[] getLongArr(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.LONG_ARR);
		return DataDecoder.readLongArr(dis);
	}

	public void writeLongArr(String fieldName, long[] value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeLongArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.LONG, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.LONG_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);

		dataClusters.add(dataCluster);
	}

	public long[][] getLong2DArr(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.LONG_2D_ARR);
		return DataDecoder.readLong2DArr(dis);
	}

	public void writeLong2DArr(String fieldName, long[][] value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeLong2DArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.LONG, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.LONG_2D_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public double getDouble(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.DOUBLE);
		return DataDecoder.readDouble(dis);
	}

	public void writeDouble(String fieldName, double value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeDouble(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.DOUBLE, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public double[] getDoubleArr(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.DOUBLE_ARR);
		return DataDecoder.readDoubleArr(dis);
	}

	public void writeDoubleArr(String fieldName, double[] value) 
	        throws IOException
	{
	    
	    
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeDoubleArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.DOUBLE, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.DOUBLE_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		System.out.print("WriteDouble: "  +dataCluster.getData());
		dataClusters.add(dataCluster);
	}

	public double[][] getDouble2DArr(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.DOUBLE_2D_ARR);
		return DataDecoder.readDouble2DArr(dis);
	}

	
	
	public void writeDouble2DArr(String fieldName, double[][] value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeDouble2DArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.DOUBLE, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.DOUBLE_2D_ARR, elementTypeDescriptor, fieldName);
		
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}
	
	
//	
//	   public void writeDouble2DArrDiscrete(String fieldName, double[][] value) 
//	            throws IOException
//	    {
//	        ByteArrayOutputStream bos = new ByteArrayOutputStream();
//	        DataOutputStream dos = new DataOutputStream(bos);
//	        DataEncoder.writeDouble2DArr(value, dos);
//	        byte[] data = bos.toByteArray();
//	        TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.DOUBLE, null);
//	        TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.DISCRETE_FUNCTION, elementTypeDescriptor, fieldName);
//	        DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
//	        dataClusters.add(dataCluster);
//	    }

	public float getFloat(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.FLOAT);
		return DataDecoder.readFloat(dis);
	}

	public void writeFloat(String fieldName, float value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeFloat(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.FLOAT, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public float[] getFloatArr(String fieldName)
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.FLOAT_ARR);
		return DataDecoder.readFloatArr(dis);
	}

	public void writeFloatArr(String fieldName, float[] value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeFloatArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.FLOAT, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.FLOAT_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public float[][] getFloat2DArr(String fieldName) 
	        throws IOException
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.FLOAT_2D_ARR);
		return DataDecoder.readFloat2DArr(dis);
	}

	public void writeFloat2DArr(String fieldName, float[][] value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeFloat2DArr(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor elementTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.FLOAT, null);
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayTypeDescriptor(DataType.FLOAT_2D_ARR, elementTypeDescriptor, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}



	public void writeTestData() 
	        throws IOException
	{
		for (int i = 0; i < dataClusters.size(); i++)
		{
			DataCluster dataCluster = dataClusters.get(i);
			byte[] data;
			switch(dataCluster.getType())
			{
				case BOOLEAN:
				{
					data = DataEncoder.encodeBoolean(true);
					break;
				}
				case BOOLEAN_ARR:
				{
					boolean[] arr = {true, false};
					data = DataEncoder.encodeBooleanArr(arr);
					break;
				}
				case BOOLEAN_2D_ARR:
				{
					boolean[][] arr2D = {{true, true}, {false, true}};
					data = DataEncoder.encodeBoolean2DArr(arr2D);
					break;
				}
				case BYTE:
				{
					data = DataEncoder.encodeByte((byte)72);
					break;
				}
				case BYTE_ARR:
				{
					byte[] arr = {43, 4, 34};
					data = DataEncoder.encodeByteArr(arr);
					break;
				}
				case BYTE_2D_ARR:
				{
					byte[][] arr2D = {{12, 4, 3}, {43, 5, 5}};
					data = DataEncoder.encodeByte2DArr(arr2D);
					break;
				}
				case SHORT:
				{
					data = DataEncoder.encodeShort((short)4757);
					break;
				}
				case SHORT_ARR:
				{
					short[] arr = {34, 43, 34, 5676};
					data = DataEncoder.encodeShortArr(arr);
					break;
				}
				case SHORT_2D_ARR:
				{
					short[][] arr2D = {{67, 34, 43}, {34, 2323, 5343}};
					data = DataEncoder.encodeShort2DArr(arr2D);
					break;
				}
				case INT:
				{
					data = DataEncoder.encodeInt(346345345);
					break;
				}
				case INT_ARR:
				{
					int[] arr = {23424, 54646, 234234};
					data = DataEncoder.encodeIntArr(arr);
					break;
				}
				case INT_2D_ARR:
				{
					int[][] arr2D = {{346, 234234, 234,4}, {342, 2345, 467, 567}};
					data = DataEncoder.encodeInt2DArr(arr2D);
					break;
				}
				case LONG:
				{
					data = DataEncoder.encodeLong(3782468723468723l);
					break;
				}
				case LONG_ARR:
				{
					long[] arr = {362546723, 4588345, 34986789};
					data = DataEncoder.encodeLongArr(arr);
					break;
				}
				case LONG_2D_ARR:
				{
					long[][] arr2D = {{76567, 2378487234l, 2746786, 872487687}, {7476587, 345345, 435345, 345345}};
					data = DataEncoder.encodeLong2DArr(arr2D);
					break;
				}
				case FLOAT:
				{
					data = DataEncoder.encodeFloat(435.34f);
					break;
				}
				case FLOAT_ARR:
				{
					float[] arr = {234.234f, 4234.435f};
					data = DataEncoder.encodeFloatArr(arr);
					break;
				}
				case FLOAT_2D_ARR:
				{
					float[][] arr2D = {{345.234f, 345.456f}, {5345.768f, 73.6f}};
					data = DataEncoder.encodeFloat2DArr(arr2D);
					break;
				}
				case DOUBLE:
				{
					data = DataEncoder.encodeDouble(87234687.54);
					break;
				}
				case DOUBLE_ARR:
				{
					double[] arr = {2423.4, 324234.5, 235435653.5};
					data = DataEncoder.encodeDoubleArr(arr);
					break;
				}
				case DOUBLE_2D_ARR:
				{
					double[][] arr2D = {{783.5, 65665.5}};
					data = DataEncoder.encodeDouble2DArr(arr2D);
					break;
				}
				case STRING:
				{
					data = DataEncoder.encodeString("Some string");
					break;
				}
				case STRING_ARR
				:{
					String[] arr = {"qwe", "ewqwe", "eqweq"};
					data = DataEncoder.encodeStringArr(arr);
					break;
				}
				case STRING_2D_ARR:
				{
					String[][] arr2D = {{"ajdhjka", "asjdjh", "kajshdkjas"}, {"asdasdas", "asdasd", "asdasdasd"}};
					data = DataEncoder.encodeString2DArr(arr2D);
					break;
				}

				default: data = dataCluster.getData();
			}
			dataCluster.setData(data);
		}
	}

	/** 
	 * Get the cluster indicated by fieldName (in case it exits a DataCluster with that name and it's a Cluster) 
	 * inside a DataContainer
	 * @param fieldName the fieldName to look for the cluster
	 * @return DataContainer
	 * @throws IOException
	 * @throws ParameterException
	 */
	public DataContainer getCluster(String fieldName) 
	        throws IOException, ParameterException
	{
		DataCluster dataCluster = getByName(fieldName);
		if ((dataCluster.getTypeDescriptor().getType() == DataType.CLUSTER)||
			(dataCluster.getTypeDescriptor().getType() == DataType.CLUSTER_ARR))
		{
			return DataContainerDecoder.decodeClusterAsContainer(dataCluster);
		}
		return null;
	}

	public void writeCluster(String fieldName, DataContainer cluster)
	        throws IOException
	{
		DataCluster dataCluster = DataContainerEncoder.encodeAsCluster(cluster, fieldName);
		dataClusters.add(dataCluster);
	}

	/** 
	 * Checks if it is a fieldCluster. 
	 * Check if exist inside the container, if the type of data is a cluster and every TypeDescriptor inside is simple (not a cluster)
	 * @param fieldName name of the cluster
	 * @return 
	 * @throws ParameterException
	 */
	public boolean isFieldCluster(String fieldName)
	        throws ParameterException
	{
	    
	    
		DataCluster dataCluster = getByName(fieldName);

		if (dataCluster == null) 
		{
//			throw new ParameterException("Datacluster name = " + fieldName + " not found");
		    return false;
		}
		
		boolean isCluster = (dataCluster.getType()==DataType.CLUSTER);

		if(isCluster)  { 
		}
		boolean clusterWithSingleTypes = true;

		if (!isCluster)
		{
		    return false;
		}

		List<TypeDescriptor> clusterElementsTypeDescriptors = dataCluster.getTypeDescriptor().getClusterElementsTypeDescriptors();

		for (TypeDescriptor typeDescriptor: clusterElementsTypeDescriptors) 
		{
		    clusterWithSingleTypes = clusterWithSingleTypes && typeDescriptor.isSingleType();
		}
        if(isCluster)  { 
        }
		return clusterWithSingleTypes;
	}

	public boolean isFieldSingleValue(String fieldName) 
	        throws ParameterException 
	{

		DataCluster dataCluster = getByName(fieldName);

		if (dataCluster == null)
		{
//			throw new ParameterException("Datacluster name = " + fieldName + " not found");
			return false;
		}

		boolean isSingleField = dataCluster.isSingleType();

		return isSingleField;
	}

	public boolean isFieldEmpty(String fieldName) 
	        throws ParameterException
	{
	    DataCluster dataCluster = getByName(fieldName);
	    if (dataCluster == null)
	    {
	        //throw new ParameterException("Datacluster name = " + fieldName + " not found");
	        //TODO: why did this function throw an exception??
	        return false;
	    }
	    return dataCluster.isUnknown();
	}

	/*
	 * In order to logging, it is better to avoid to print the binary token.
	 * Added the check when it was added also the rbac logging by aspectj
	 */
	@Override
	public String toString()
	{
		String dataAsString = "";
		for (DataCluster dataCluster : dataClusters)
		{
		    if(!dataCluster.getFieldName().equals("binaryToken"))
		    {
		        dataAsString += dataCluster.toString() + "; ";
		    }
		}

		return dataAsString;
	}

	public void writeEnum8(byte value, ArrayList<String> items,	String fieldName) 
	        throws IOException, ParameterException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeByte(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createEnumTypeDescriptor(DataType.ENUM8, items, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public byte getEnum8(String fieldName)
	        throws IOException 
	{	
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.ENUM8);
		return DataDecoder.readByte(dis);
	}

	public void writeEnum16(short value, ArrayList<String> items,String fieldName)
	        throws IOException, ParameterException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeShort(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createEnumTypeDescriptor(DataType.ENUM16, items, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public short getEnum16(String fieldName) 
	        throws IOException 
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.ENUM16);
		return DataDecoder.readShort(dis);
	}

	public void writeEnum32(int value, ArrayList<String> items,String fieldName) 
	        throws IOException, ParameterException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataEncoder.writeInt(value, dos);
		byte[] data = bos.toByteArray();
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createEnumTypeDescriptor(DataType.ENUM32, items, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		dataClusters.add(dataCluster);
	}

	public int getEnum32(String fieldName)
	        throws IOException 
	{
		DataInputStream dis = getDisByNameAndType(fieldName, DataType.ENUM32);
		return DataDecoder.readInt(dis);
	}

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    /**
     * @param methodName
     * @return
     */
    public boolean exist(String methodName) {
                
        try {
            this.getString(methodName);
        } catch (Exception e) {
            return false;
        }
        return true;
    }
}
