package cern.rade.datacoding;

import java.io.IOException;
import java.util.ArrayList;
import cern.japc.core.ParameterException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataContainerTest
{

	DataContainer dataContainer;
	String dataString;

	@BeforeEach

	void setUp()
	        throws Exception
	{

		ArrayList<DataCluster> list = new ArrayList<DataCluster>();

		byte[] data = {123, 12, 23};

		TypeDescriptor intTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.INT, "Cluster");

		list.add(new DataCluster("Field1", intTypeDescriptor, data));
		list.add(new DataCluster("Field2", intTypeDescriptor, data));
		list.add(new DataCluster("Field3", intTypeDescriptor, data));

		dataContainer = new DataContainer(ContainerType.ARRAY, list);

	}

	@Test

	public void testGetWriteString()
	{
		String fieldName = "SomeField";
		String data = "kjsdhkjdhkjashdkjashdkj";
		try 
		{
			dataContainer.writeString(fieldName, data);
			String dataDecoded = dataContainer.getString(fieldName);
			assertEquals(data, dataDecoded);
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteStringArr()
	{
		String fieldName = "SomeField_Str_Arr";
		String[] data = {"kjsdhkjdhkjashdkjashdkj", "dsjkfyksyfiusyfiusyduif"};
		try 
		{
			dataContainer.writeStringArr(fieldName, data);
			String[] dataDecoded = dataContainer.getStringArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i], dataDecoded[i]);
			}
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteString2DArr()
	{
		String fieldName = "SomeField_Str_2D_Arr";
		String data[][] = {{"kjsdhkjdhkjashdkjashdkj", "usdyfui"},{"asdjhkasd", "saldjkhaks"}};
		try
		{
			dataContainer.writeString2DArr(fieldName, data);
			String[][] dataDecoded = dataContainer.getString2DArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i].length, data[i].length);
				for (int j=0; j<data[i].length; j++)
					assertEquals(data[i][j], dataDecoded[i][j]);
			}
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteBoolean()
	{
		String fieldName = "SomeField_Bool";
		boolean data = true;
		try
		{
			dataContainer.writeBoolean(fieldName, data);
			boolean dataDecoded = dataContainer.getBoolean(fieldName);
			assertEquals(data, dataDecoded);
		} 
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteBooleanArr()
	{
		String fieldName = "SomeField_Bool_Arr";
		boolean[] data = {true, false, true};
		try
		{
			dataContainer.writeBooleanArr(fieldName, data);
			boolean[] dataDecoded = dataContainer.getBooleanArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i], dataDecoded[i]);
			}
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteBoolean2DArr()
	{
		String fieldName = "SomeField_Bool_2D_Arr";
		boolean data[][] = {{true, false,false},{true,true,true}};
		try
		{
			dataContainer.writeBoolean2DArr(fieldName, data);
			boolean[][] dataDecoded = dataContainer.getBoolean2DArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i].length, data[i].length);
				for (int j=0; j<data[i].length; j++)
					assertEquals(data[i][j], dataDecoded[i][j]);
			}
		} 
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteByte()
	{
		String fieldName = "SomeField_Byte";
		byte data = 56;
		try 
		{
			dataContainer.writeByte(fieldName, data);
			byte dataDecoded = dataContainer.getByte(fieldName);
			assertEquals(data, dataDecoded);
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteByteArr()
	{
		String fieldName = "SomeField_Byte_Arr";
		byte[] data = {12, 34, 22};
		try
		{
			dataContainer.writeByteArr(fieldName, data);
			byte[] dataDecoded = dataContainer.getByteArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i], dataDecoded[i]);
			}
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteByte2DArr()
	{
		String fieldName = "SomeField_Byte_2D_Arr";
		byte data[][] = {{23,123,1},{12,3,2}};
		try 
		{
			dataContainer.writeByte2DArr(fieldName, data);
			byte[][] dataDecoded = dataContainer.getByte2DArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i].length, data[i].length);
				for (int j=0; j<data[i].length; j++)
					assertEquals(data[i][j], dataDecoded[i][j]);
			}
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteShort()
	{
		String fieldName = "SomeField_Short";
		short data = 56;
		try
		{
			dataContainer.writeShort(fieldName, data);
			short dataDecoded = dataContainer.getShort(fieldName);
			assertEquals(data, dataDecoded);
		} 
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteShortArr()
	{
		String fieldName = "SomeField_Short_Arr";
		short[] data = {12, 34, 22};
		try
		{
			dataContainer.writeShortArr(fieldName, data);
			short[] dataDecoded = dataContainer.getShortArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i], dataDecoded[i]);
			}
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteShort2DArr()
	{
		String fieldName = "SomeField_Short_2D_Arr";
		short data[][] = {{23,123,1},{12,3,2}};
		try
		{
			dataContainer.writeShort2DArr(fieldName, data);
			short[][] dataDecoded = dataContainer.getShort2DArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i].length, data[i].length);
				for (int j=0; j<data[i].length; j++)
					assertEquals(data[i][j], dataDecoded[i][j]);
			}
		} 
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteInt()
	{
		String fieldName = "SomeField_Int";
		int data = 22145;
		try 
		{
			dataContainer.writeInt(fieldName, data);
			int dataDecoded = dataContainer.getInt(fieldName);
			assertEquals(data, dataDecoded);
		} 
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteIntArr()
	{
		String fieldName = "SomeField_Int_Arr";
		int[] data = {14, 34, 22145, 566, 687678};
		try 
		{
			dataContainer.writeIntArr(fieldName, data);
			int[] dataDecoded = dataContainer.getIntArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i], dataDecoded[i]);
			}
		} 
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteInt2DArr()
	{
		String fieldName = "SomeField_Int_2D_Arr";
		int data[][] = {{23,12563,1},{12,342343,2}};
		try 
		{
			dataContainer.writeInt2DArr(fieldName, data);
			int[][] dataDecoded = dataContainer.getInt2DArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i].length, data[i].length);
				for (int j=0; j<data[i].length; j++)
					assertEquals(data[i][j], dataDecoded[i][j]);
			}
		} 
		
		catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteLong()
	{
		String fieldName = "SomeField_Long";
		long data = 523424346;
		try
		{
			dataContainer.writeLong(fieldName, data);
			long dataDecoded = dataContainer.getLong(fieldName);
			assertEquals(data, dataDecoded);
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteLongArr()
	{
		String fieldName = "SomeField_Long_Arr";
		long[] data = {122342342, 34, 22342342};
		try
		{
			dataContainer.writeLongArr(fieldName, data);
			long[] dataDecoded = dataContainer.getLongArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++){
				assertEquals(data[i], dataDecoded[i]);
			}
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteLong2DArr()
	{
		String fieldName = "SomeField_Long_2D_Arr";
		long data[][] = {{23,1233423,1324234},{1234234232,3,223423423}};
		try
		{
			dataContainer.writeLong2DArr(fieldName, data);
			long[][] dataDecoded = dataContainer.getLong2DArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i].length, data[i].length);
				for (int j=0; j<data[i].length; j++)
					assertEquals(data[i][j], dataDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteDouble()
	{
		String fieldName = "SomeField_Double";
		double data = 56.23487;
		try
		{
			dataContainer.writeDouble(fieldName, data);
			double dataDecoded = dataContainer.getDouble(fieldName);
			assertEquals(data, dataDecoded);
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteDoubleArr()
	{
		String fieldName = "SomeField_Double_Arr";
		double[] data = {12.987, 34.487, 22.9834};
		try 
		{
			dataContainer.writeDoubleArr(fieldName, data);
			double[] dataDecoded = dataContainer.getDoubleArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++){
				assertEquals(data[i], dataDecoded[i]);
			}
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteDouble2DArr()
	{
		String fieldName = "SomeField_Double_2D_Arr";
		double data[][] = {{23,123.23423,1},{12.234234,3,2}};
		try 
		{
			dataContainer.writeDouble2DArr(fieldName, data);
			double[][] dataDecoded = dataContainer.getDouble2DArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i].length, data[i].length);
				for (int j=0; j<data[i].length; j++)
					assertEquals(data[i][j], dataDecoded[i][j]);
			}
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteFloat()
	{
		String fieldName = "SomeField_Float";
		float data = 56;
		try
		{
			dataContainer.writeFloat(fieldName, data);
			float dataDecoded = dataContainer.getFloat(fieldName);
			assertEquals(data, dataDecoded);
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteFloatArr()
	{
		String fieldName = "SomeField_Float_Arr";
		float[] data = {12, 34, 22};
		try 
		{
			dataContainer.writeFloatArr(fieldName, data);
			float[] dataDecoded = dataContainer.getFloatArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i], dataDecoded[i]);
			}
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testGetWriteFloat2DArr()
	{
		String fieldName = "SomeField_Float_2D_Arr";
		float data[][] = {{23,123,1},{12,3,2}};
		try
		{
			dataContainer.writeFloat2DArr(fieldName, data);
			float[][] dataDecoded = dataContainer.getFloat2DArr(fieldName);

			assertEquals(data.length, dataDecoded.length);

			for (int i=0; i<data.length; i++)
			{
				assertEquals(data[i].length, data[i].length);
				for (int j=0; j<data[i].length; j++)
				{
					assertEquals(data[i][j], dataDecoded[i][j]);
				}
			}
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}


	@Test


	public void testGetWriteDataCluster() 
	        throws ParameterException
	{
		try
		{
			DataContainer cluster = new DataContainer(ContainerType.CLUSTER);
			String boolName = "Boolean";
			cluster.writeBoolean(boolName, true);
			String byteName = "Byte";
			cluster.writeByte(byteName, (byte)87);
			String strName = "String";
			cluster.writeString(strName, "SomeString");
			double[] arr = {345.3, 34.4, 67.4};
			String dblName = "double[]";
			cluster.writeDoubleArr(dblName, arr);

			String clusterName = "cluster";
			dataContainer.writeCluster(clusterName, cluster);

			DataContainer clusterDecoded = dataContainer.getCluster(clusterName);

			assertEquals(cluster.getDataClusters().size(), clusterDecoded.getDataClusters().size());
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}

	@Test

	public void testIsFieldCluster() 
	        throws IOException, ParameterException
	{
		DataContainer cluster = new DataContainer(ContainerType.CLUSTER);
		String boolName = "Boolean";
		cluster.writeBoolean(boolName, true);
		String byteName = "Byte";
		cluster.writeByte(byteName, (byte)87);
		String strName = "String";
		cluster.writeString(strName, "SomeString");
		double[] arr = {345.3, 34.4, 67.4};
		String dblName = "double[]";
		cluster.writeDoubleArr(dblName, arr);

		String clusterName = "cluster-cluster";
		dataContainer.writeCluster(clusterName, cluster);
		String singleFieldName = "bool";
		dataContainer.writeBoolean(singleFieldName, true);

		assertEquals(dataContainer.isFieldCluster(clusterName), true);
		assertEquals(dataContainer.isFieldCluster(singleFieldName), false);
		assertEquals(dataContainer.isFieldSingleValue(singleFieldName), true);
		assertEquals(dataContainer.isFieldSingleValue(clusterName), false);

	}

	@Test

	public void testToString()
	        throws IOException
	{
		DataContainer cluster = new DataContainer(ContainerType.CLUSTER);
		String boolName = "Boolean";
		cluster.writeBoolean(boolName, true);
		String byteName = "Byte";
		cluster.writeByte(byteName, (byte)87);
		String strName = "String";
		cluster.writeString(strName, "SomeString");
		double[] arr = {345.3, 34.4, 67.4};
		String dblName = "double[]";
		cluster.writeDoubleArr(dblName, arr);

		String clusterData = cluster.toString();

		assertTrue(clusterData.contains(boolName));
		assertTrue(clusterData.contains(byteName));
		assertTrue(clusterData.contains(dblName));
	}

	@Test

	public void testGetWriteEnum8() 
	        throws IOException, ParameterException
	{
		ArrayList<String> items = new ArrayList<String>();
		items.add("one");
		items.add("two");
		items.add("three");
		byte enumValue = 8;
		dataContainer.writeEnum8(enumValue, items, "enum8");
		byte dataDecoded = dataContainer.getEnum8("enum8");
		assertEquals(enumValue, dataDecoded);
	}

	@Test

	public void testGetWriteEnum16()
	        throws IOException, ParameterException
	{
		ArrayList<String> items = new ArrayList<String>();
		items.add("one");
		items.add("two");
		items.add("three");
		short enumValue = 7657;
		dataContainer.writeEnum16(enumValue, items, "enum16");
		short dataDecoded = dataContainer.getEnum16("enum16");
		assertEquals(enumValue, dataDecoded);
	}

	@Test

	public void testGetWriteEnum32()
	        throws IOException, ParameterException
	{
		ArrayList<String> items = new ArrayList<String>();
		items.add("one");
		items.add("two");
		items.add("three");
		int enumValue = 765765;
		dataContainer.writeEnum32(enumValue, items, "enum32");
		int dataDecoded = dataContainer.getEnum32("enum32");
		assertEquals(enumValue, dataDecoded);
	}
}
