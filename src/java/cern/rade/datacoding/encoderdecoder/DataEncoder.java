package cern.rade.datacoding.encoderdecoder;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/**
 * Encoding data to DataOutputStream 
 * It has also auxiliary methods to encode from the data to byte[]
 *      write(data, DataOutputStream) 
 *      encode(data)           ---> byte[]
 *      writeByteArrAsString() ---> data to sent to LabVIEW
 * @author ${user} 
 * @version $Revision$, $Date$, $Author$
 */
public class DataEncoder 
{

    /**
     * Encode data from java (byte[]) to String to send it to LabVIEW
     * @param arr array of bytes to encode
     * @param dos DataOutpitStream where is written the data
     * @throws IOException
     */
    static public void writeByteArrAsString(byte[] arr, DataOutputStream dos) 
            throws IOException
    {
		writeByteArr(arr, dos);
	}
	
	static public void writeString (String str, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(str.length());
		dos.write(str.getBytes("UTF-8"));
	}

	static public byte[] encodeString(String str)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeString(str, dos);
		return bos.toByteArray();
	}

	static public void writeStringArr(String[] arr, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(arr.length);
		for (int i=0; i<arr.length; i++)
			writeString(arr[i],dos);
	}

	static public byte[] encodeStringArr(String[] arr) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeStringArr(arr, dos);
		return bos.toByteArray();

	}

	static public void writeString2DArr(String[][] arr2D, DataOutputStream dos)
	        throws IOException
	{
		dos.writeInt(arr2D.length);

		if (arr2D.length > 0)
		{
			dos.writeInt(arr2D[0].length);
			for(int i=0; i<arr2D.length; i++)
			{
				for(int j=0; j<arr2D[0].length; j++)
				{
					writeString(arr2D[i][j],dos);
				}
			}
		} 
		else
		{
			dos.writeInt(0);
		}
	}

	static public byte[] encodeString2DArr(String[][] arr2D)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeString2DArr(arr2D, dos);
		return bos.toByteArray();

	}

	static public void writeInt(int i, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(i);
	}

	static public byte[] encodeInt(int i) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeInt(i, dos);
		return bos.toByteArray();

	}

	static public void writeIntArr(int[] intArr, DataOutputStream dos)
	        throws IOException
	{
		dos.writeInt(intArr.length);
		for (int i=0; i<intArr.length; i++)
		{
			dos.writeInt(intArr[i]);
		}
	}

	static public byte[] encodeIntArr(int[] intArr)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeIntArr(intArr, dos);
		return bos.toByteArray();
	}

	static public void writeInt2DArr(int[][] int2DArr, DataOutputStream dos)
	        throws IOException
	{
		dos.writeInt(int2DArr.length);

		if (int2DArr.length > 0)
		{
			dos.writeInt(int2DArr[0].length);
			for(int i=0; i<int2DArr.length; i++)
			{
				for(int j=0; j<int2DArr[0].length; j++)
				{
					dos.writeInt(int2DArr[i][j]);
				}
			}
		}
		else
		{
			dos.writeInt(0);
			
		}
	}

	static public byte[] encodeInt2DArr(int [][] int2DArr) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeInt2DArr(int2DArr, dos);
		return bos.toByteArray();

	}


	static public void writeShort(short i, DataOutputStream dos)
	        throws IOException
	{
		dos.writeShort(i);
	}

	static public byte[] encodeShort(short i)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeShort(i, dos);
		return bos.toByteArray();

	}

	static public void writeShortArr(short[] shortArr, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(shortArr.length);
		for (int i=0; i<shortArr.length; i++)
			dos.writeShort(shortArr[i]);
	}

	static public byte[] encodeShortArr(short[] shortArr) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeShortArr(shortArr, dos);
		return bos.toByteArray();

	}

	static public void writeShort2DArr(short[][] short2DArr, DataOutputStream dos)
	        throws IOException
	{
		dos.writeInt(short2DArr.length);

		if (short2DArr.length > 0)
		{
			dos.writeInt(short2DArr[0].length);
			for(int i=0; i<short2DArr.length; i++)
			{
				for(int j=0; j<short2DArr[0].length; j++)
				{
					dos.writeShort(short2DArr[i][j]);
				}
			}
		}
		else
		{
		    dos.writeInt(0);
		}
	}

	static public byte[] encodeShort2DArr(short[][] short2DArr)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeShort2DArr(short2DArr, dos);
		return bos.toByteArray();
	}

	static public void writeByte(byte value, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeByte(value);
	}

	static public byte[] encodeByte(byte value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeByte(value, dos);
		return bos.toByteArray();
	}

	static public void writeByteArr(byte[] arr, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(arr.length);
		for (int i=0; i<arr.length; i++)
		{
			dos.writeByte(arr[i]);
		}
	}


	static public byte[] encodeByteArr(byte[] arr)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeByteArr(arr, dos);
		return bos.toByteArray();
	}

	static public void writeByte2DArr(byte[][] arr2D, DataOutputStream dos)
	        throws IOException
	{
		dos.writeInt(arr2D.length);

		if (arr2D.length > 0)
		{
			dos.writeInt(arr2D[0].length);
			for(int i=0; i<arr2D.length; i++)
			{
				for(int j=0; j<arr2D[0].length; j++)
				{
					dos.writeByte(arr2D[i][j]);
				}
			}
		}
		else
		{
			dos.writeInt(0);
		}
	}

	static public byte[] encodeByte2DArr(byte[][] arr2D)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeByte2DArr(arr2D, dos);
		return bos.toByteArray();
	}


	static public void writeLong(long value, DataOutputStream dos)
	        throws IOException
	{
		dos.writeLong(value);
	}

	static public byte[] encodeLong(long value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeLong(value, dos);
		return bos.toByteArray();
	}

	static public void writeLongArr(long[] arr, DataOutputStream dos)
	        throws IOException
	{
		dos.writeInt(arr.length);
		for (int i=0; i<arr.length; i++)
		{
			dos.writeLong(arr[i]);
		}
	}

	static public byte[] encodeLongArr(long[] arr)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeLongArr(arr, dos);
		return bos.toByteArray();
	}


	static public void writeLong2DArr(long[][] arr2D, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(arr2D.length);

		if (arr2D.length > 0)
		{
			dos.writeInt(arr2D[0].length);
			for(int i=0; i<arr2D.length; i++)
			{
				for(int j=0; j<arr2D[0].length; j++)
				{
					dos.writeLong(arr2D[i][j]);
				}
			}
		}
		else
		{
			dos.writeInt(0);
		}
	}

	static public byte[] encodeLong2DArr(long[][] arr2D) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeLong2DArr(arr2D, dos);
		return bos.toByteArray();
	}


	static public void writeFloat(float value, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeFloat(value);
	}

	static public byte[] encodeFloat(float value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeFloat(value, dos);
		return bos.toByteArray();
	}


	static public void writeFloatArr(float[] arr, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(arr.length);
		for (int i=0; i<arr.length; i++)
		{
			dos.writeFloat(arr[i]);
		}
	}

	static public byte[] encodeFloatArr(float[] value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeFloatArr(value, dos);
		return bos.toByteArray();
	}


	static public void writeFloat2DArr(float[][] arr2D, DataOutputStream dos)
	        throws IOException
	{
		dos.writeInt(arr2D.length);

		if (arr2D.length > 0)
		{
			dos.writeInt(arr2D[0].length);
			for(int i=0; i<arr2D.length; i++)
			{
				for(int j=0; j<arr2D[0].length; j++)
				{
					dos.writeFloat(arr2D[i][j]);
				}
			}
		}
		else
		{
			dos.writeInt(0);
		}
	}

	static public byte[] encodeFloat2DArr(float[][] arr2D) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeFloat2DArr(arr2D, dos);
		return bos.toByteArray();
	}


	static public void writeDouble(double value, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeDouble(value);
	}

	static public byte[] encodeDouble(double value) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeDouble(value, dos);
		return bos.toByteArray();
	}


	static public void writeDoubleArr(double[] arr, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(arr.length);
		for (int i=0; i<arr.length; i++)
			dos.writeDouble(arr[i]);
	}

	static public byte[] encodeDoubleArr(double[] arr) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeDoubleArr(arr, dos);
		return bos.toByteArray();
	}

	static public void writeDouble2DArr(double[][] arr2D, DataOutputStream dos) 
	        throws IOException
	{
		
	    dos.writeInt(arr2D.length);
		
		

		if (arr2D.length > 0)
		{
			dos.writeInt(arr2D[0].length);
			for(int i=0; i<arr2D.length; i++)
			{
			    for(int j=0; j<arr2D[0].length; j++)
			    {
					dos.writeDouble(arr2D[i][j]);
				      // System.out.println("value: " + arr2D[i][j]);

			    }
			}
		}
		else
		{
			dos.writeInt(0);
		}
	}

	static public byte[] encodeDouble2DArr(double[][] arr2D) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeDouble2DArr(arr2D, dos);
		return bos.toByteArray();
	}


	static public void writeBoolean(boolean value, DataOutputStream dos)
	        throws IOException
	{
		dos.writeBoolean(value);
	}

	static public byte[] encodeBoolean(boolean value)
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeBoolean(value, dos);
		return bos.toByteArray();
	}


	static public void writeBooleanArr(boolean[] arr, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(arr.length);
		for (int i=0; i<arr.length; i++)
		{
		    dos.writeBoolean(arr[i]);
		}
	}

	static public byte[] encodeBooleanArr(boolean[] arr) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeBooleanArr(arr, dos);
		return bos.toByteArray();
	}


	static public void writeBoolean2DArr(boolean[][] arr2D, DataOutputStream dos) 
	        throws IOException
	{
		dos.writeInt(arr2D.length);

		if (arr2D.length > 0)
		{
			dos.writeInt(arr2D[0].length);
			for(int i=0; i<arr2D.length; i++)
			{
				for(int j=0; j<arr2D[0].length; j++)
				{
					dos.writeBoolean(arr2D[i][j]);
				}
			}
		}
		else
		{
			dos.writeInt(0);
		}
	}

	static public byte[] encodeBoolean2DArr(boolean[][] arr) 
	        throws IOException
	{
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		writeBoolean2DArr(arr, dos);
		return bos.toByteArray();
	}
}
