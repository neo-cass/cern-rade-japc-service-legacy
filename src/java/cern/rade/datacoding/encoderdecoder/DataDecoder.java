package cern.rade.datacoding.encoderdecoder;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import cern.rade.datacoding.DataType;

/**
 * Decoding data from DataInputStream. 
 * It has also auxiliary methods to decode from byte[] to every type of data.
 *      Read(DataInputStream) ---> data
 *      decode(byte[])        ---> data
 *      readStringAsByteArr() ---> data send by LabVIEW
 *  
 * @author ${user} 
 * @version $Revision$, $Date$, $Author$
 */
public class DataDecoder 
{

    /** 
     * To get a string from the DataInputStream. First the number of bytes and then the data
     * @param dis
     * @return string retrieved
     * @throws IOException
     */
    static public String readString(DataInputStream dis) 
            throws IOException
    {
        String data = "";
        int stringSize = dis.readInt();
        Byte b;
        for (int i = 0; i < stringSize; i++)
        {
            b = dis.readByte();
            data += (char) (b.intValue());
        }
        return data;
    }

    static public String decodeString(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readString(dis);
    }

    /** 
     * To decode data sending by LabVIEW to byte[]
     * @param dis DataInputStream with the data to convert
     * @return array the bytes converted
     * @throws IOException
     */
    static public byte[] readStringAsByteArr(DataInputStream dis) 
            throws IOException 
    {
        return readByteArr(dis);
    }

    static public String[] readStringArr(DataInputStream dis) 
            throws IOException 
    {
        int size = dis.readInt();
        String[] arr = new String[size];

        for (int i = 0; i < size; i++)
        {
            arr[i] = readString(dis);
        }
        return arr;
    }

    static public String[] decodeStringArr(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readStringArr(dis);
    }

    static public String[][] readString2DArr(DataInputStream dis)
            throws IOException
    {
        int n = dis.readInt();
        int m = dis.readInt();

        String[][] arr2D = new String[n][m];

        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < m; j++) 
            {
                arr2D[i][j] = readString(dis);
            }
        }
        return arr2D;
    }

    static public String[][] decodeString2DArr(byte[] data) 
            throws IOException 
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readString2DArr(dis);
    }

    static public int readInt(DataInputStream dis) 
            throws IOException
    {
        return dis.readInt();
    }

    static public int decodeInt(byte[] data)
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readInt(dis);
    }

    static public int[] readIntArr(DataInputStream dis) 
            throws IOException 
    {
        int size = dis.readInt();
        int[] intArr = new int[size];

        for (int i = 0; i < size; i++)
        {
            intArr[i] = dis.readInt();
        }
        return intArr;
    }

    static public int[] decodeIntArr(byte[] data)
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readIntArr(dis);
    }

    static public int[][] readInt2DArr(DataInputStream dis) 
            throws IOException
    {
        int n = dis.readInt();
        int m = dis.readInt();

        int[][] intArr = new int[n][m];

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < m; j++)
            {
                intArr[i][j] = dis.readInt();
            }
        }
        return intArr;
    }

    static public int[][] decodeInt2DArr(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readInt2DArr(dis);
    }

    static public short readShort(DataInputStream dis)
            throws IOException
    {
        return dis.readShort();
    }

    static public short decodeShort(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readShort(dis);
    }

    static public short[] readShortArr(DataInputStream dis) 
            throws IOException
    {
        int size = dis.readInt();
        short[] shortArr = new short[size];

        for (int i = 0; i < size; i++) 
        {
            shortArr[i] = dis.readShort();
        }
        return shortArr;
    }

    static public short[] decodeShortArr(byte[] data) throws IOException {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readShortArr(dis);
    }

    static public short[][] readShort2DArr(DataInputStream dis)
            throws IOException 
    {
        int n = dis.readInt();
        int m = dis.readInt();

        short[][] shortArr = new short[n][m];

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < m; j++)
            {
                shortArr[i][j] = dis.readShort();
            }
        }
        return shortArr;
    }

    static public short[][] decodeShort2DArr(byte[] data)
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readShort2DArr(dis);
    }

    static public byte readByte(DataInputStream dis)
            throws IOException
    {
        return dis.readByte();
    }

    static public byte decodeByte(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readByte(dis);
    }

    /** 
     * Read the DataInput and convert it to byte array
     * @param dis data to read
     * @return array of bytes
     * @throws IOException
     */
    static public byte[] readByteArr(DataInputStream dis)
            throws IOException 
    {
        int size = dis.readInt();
        byte[] arr = new byte[size];

        for (int i = 0; i < size; i++)
        {
            arr[i] = dis.readByte();
        }
        return arr;
    }

    static public byte[] decodeByteArr(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readByteArr(dis);
    }

    static public byte[][] readByte2DArr(DataInputStream dis) 
            throws IOException
    {
        int n = dis.readInt();
        int m = dis.readInt();

        byte[][] arr2D = new byte[n][m];

        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < m; j++) 
            {
                arr2D[i][j] = dis.readByte();
            }
        }
        return arr2D;
    }

    static public byte[][] decodeByte2DArr(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readByte2DArr(dis);
    }

    static public long readLong(DataInputStream dis) 
            throws IOException 
    {
        return dis.readLong();
    }

    static public long decodeLong(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readLong(dis);
    }

    static public long[] readLongArr(DataInputStream dis)
            throws IOException 
    {
        int size = dis.readInt();
        long[] arr = new long[size];

        for (int i = 0; i < size; i++) 
        {
            arr[i] = dis.readLong();
        }
        return arr;
    }

    static public long[] decodeLongArr(byte[] data)
            throws IOException 
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readLongArr(dis);
    }

    static public long[][] readLong2DArr(DataInputStream dis) 
            throws IOException 
    {
        int n = dis.readInt();
        int m = dis.readInt();

        long[][] arr2D = new long[n][m];

        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < m; j++)
            {
                arr2D[i][j] = dis.readLong();
            }
        }
        return arr2D;
    }

    static public long[][] decodeLong2DArr(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readLong2DArr(dis);
    }

    static public float readFloat(DataInputStream dis)
            throws IOException 
    {
        return dis.readFloat();
    }

    static public float decodeFloat(byte[] data)
            throws IOException 
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readFloat(dis);
    }

    static public float[] readFloatArr(DataInputStream dis) 
            throws IOException
    {
        int size = dis.readInt();
        float[] arr = new float[size];

        for (int i = 0; i < size; i++) {
            arr[i] = dis.readFloat();
        }
        return arr;
    }

    static public float[] decodeFloatArr(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readFloatArr(dis);
    }

    static public float[][] readFloat2DArr(DataInputStream dis)
            throws IOException 
    {
        int n = dis.readInt();
        int m = dis.readInt();

        float[][] arr2D = new float[n][m];

        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < m; j++)
            {
                arr2D[i][j] = dis.readFloat();
            }
        }
        return arr2D;
    }

    static public float[][] decodeFloat2DArr(byte[] data)
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readFloat2DArr(dis);
    }

    static public double readDouble(DataInputStream dis)
            throws IOException
    {
        return dis.readDouble();
    }

    static public double decodeDouble(byte[] data) 
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readDouble(dis);
    }

    static public double[] readDoubleArr(DataInputStream dis) 
            throws IOException
    {
        int size = dis.readInt();
        double[] arr = new double[size];

        for (int i = 0; i < size; i++) 
        {
            arr[i] = dis.readDouble();
        }
        return arr;
    }

    static public double[] decodeDoubleArr(byte[] data)
            throws IOException
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readDoubleArr(dis);
    }

    static public double[][] readDouble2DArr(DataInputStream dis) 
            throws IOException 
    {
        int n = dis.readInt();
        int m = dis.readInt();

        double[][] arr2D = new double[n][m];

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < m; j++) 
            {
                arr2D[i][j] = dis.readDouble();
            }
        }
        return arr2D;
    }

    static public double[][] decodeDouble2DArr(byte[] data) 
            throws IOException 
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readDouble2DArr(dis);
    }

    static public boolean readBoolean(DataInputStream dis)
            throws IOException
    {
        return dis.readBoolean();
    }

    static public boolean decodeBoolean(byte[] data)
            throws IOException 
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readBoolean(dis);
    }

    static public boolean[] readBooleanArr(DataInputStream dis) 
            throws IOException
    {
        int size = dis.readInt();
        boolean[] arr = new boolean[size];

        for (int i = 0; i < size; i++) 
        {
            arr[i] = dis.readBoolean();
        }
        return arr;
    }

    static public boolean[] decodeBooleanArr(byte[] data) 
            throws IOException 
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readBooleanArr(dis);
    }

    static public boolean[][] readBoolean2DArr(DataInputStream dis) 
            throws IOException 
    {
        int n = dis.readInt();
        int m = dis.readInt();

        boolean[][] arr2D = new boolean[n][m];

        for (int i = 0; i < n; i++)
        {
            for (int j = 0; j < m; j++) 
            {
                arr2D[i][j] = dis.readBoolean();
            }
        }
        return arr2D;
    }

    static public boolean[][] decodeBoolean2DArr(byte[] data) 
            throws IOException 
    {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        DataInputStream dis = new DataInputStream(bis);
        return readBoolean2DArr(dis);
    }

    public static byte[] readByType(DataType type, DataInputStream dis)
            throws IOException 
    {

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(bos);

        switch (type) 
        {
            case BOOLEAN: 
            {
                boolean value = DataDecoder.readBoolean(dis);
                DataEncoder.writeBoolean(value, dos);
                break;
            }
            case BOOLEAN_ARR: 
            {
                boolean[] value = DataDecoder.readBooleanArr(dis);
                DataEncoder.writeBooleanArr(value, dos);
                break;
            }
            case BOOLEAN_2D_ARR:
            {
                boolean[][] value = DataDecoder.readBoolean2DArr(dis);
                DataEncoder.writeBoolean2DArr(value, dos);
                break;
            }
            case BYTE:
            {
                byte value = DataDecoder.readByte(dis);
                DataEncoder.writeByte(value, dos);
                break;
            }
            case BYTE_ARR:
            {
                byte[] value = DataDecoder.readByteArr(dis);
                DataEncoder.writeByteArr(value, dos);
                break;
            }
            case BYTE_2D_ARR: 
            {
                byte[][] value = DataDecoder.readByte2DArr(dis);
                DataEncoder.writeByte2DArr(value, dos);
                break;
            }
            case SHORT:
            {
                short value = DataDecoder.readShort(dis);
                DataEncoder.writeShort(value, dos);
                break;
            }
            case SHORT_ARR:
            {
                short[] value = DataDecoder.readShortArr(dis);
                DataEncoder.writeShortArr(value, dos);
                break;
            }
            case SHORT_2D_ARR:
            {
                short[][] value = DataDecoder.readShort2DArr(dis);
                DataEncoder.writeShort2DArr(value, dos);
                break;
            }
            case INT:
            {
                int value = DataDecoder.readInt(dis);
                DataEncoder.writeInt(value, dos);
                break;
            }
            case INT_ARR: {
                int[] value = DataDecoder.readIntArr(dis);
                DataEncoder.writeIntArr(value, dos);
                break;
            }
            case INT_2D_ARR:
            {
                int[][] value = DataDecoder.readInt2DArr(dis);
                DataEncoder.writeInt2DArr(value, dos);
                break;
            }
            case LONG: 
            {
                long value = DataDecoder.readLong(dis);
                DataEncoder.writeLong(value, dos);
                break;
            }
            case LONG_ARR:
            {
                long[] value = DataDecoder.readLongArr(dis);
                DataEncoder.writeLongArr(value, dos);
                break;
            }
            case LONG_2D_ARR: 
            {
                long[][] value = DataDecoder.readLong2DArr(dis);
                DataEncoder.writeLong2DArr(value, dos);
                break;
            }
            case FLOAT: {
                float value = DataDecoder.readFloat(dis);
                DataEncoder.writeFloat(value, dos);
                break;
            }
            case FLOAT_ARR: 
            {
                float[] value = DataDecoder.readFloatArr(dis);
                DataEncoder.writeFloatArr(value, dos);
                break;
            }
            case FLOAT_2D_ARR:
            {
                float[][] value = DataDecoder.readFloat2DArr(dis);
                DataEncoder.writeFloat2DArr(value, dos);
                break;
            }
            case DOUBLE: 
            {
                double value = DataDecoder.readDouble(dis);
                DataEncoder.writeDouble(value, dos);
                break;
            }
            case DOUBLE_ARR:
            {
                double[] value = DataDecoder.readDoubleArr(dis);
                DataEncoder.writeDoubleArr(value, dos);
                break;
            }
            case DOUBLE_2D_ARR:
            {
                double[][] value = DataDecoder.readDouble2DArr(dis);
                DataEncoder.writeDouble2DArr(value, dos);
                break;
            }
            case STRING:
            {
                String value = DataDecoder.readString(dis);
                DataEncoder.writeString(value, dos);
                break;
            }
            case STRING_ARR:
            {
                String[] value = DataDecoder.readStringArr(dis);
                DataEncoder.writeStringArr(value, dos);
                break;
            }
            case STRING_2D_ARR: 
            {
                String[][] value = DataDecoder.readString2DArr(dis);
                DataEncoder.writeString2DArr(value, dos);
                break;
            }
            default:
            {
                throw new IllegalArgumentException("Can't decode data with type=UNKNOWN");
            }
        }

        return bos.toByteArray();
    }

    /** 
     * Convert data[] to String taking into account the data type 
     * @param type type of the data to convert
     * @param data array of bytes to convert
     * @return string converted
     * @throws IOException
     */
    public static String dataToString(DataType type, byte[] data) 
            throws IOException
    {

        StringBuffer dataAsString = new StringBuffer(30);


        switch (type)
        {
            case BOOLEAN:
            {
                boolean value = DataDecoder.decodeBoolean(data);
                dataAsString.append(Boolean.toString(value));
                break;
            }
            case BOOLEAN_ARR:
            {
                boolean[] value = DataDecoder.decodeBooleanArr(data);
                dataAsString.append("[");
                for (boolean b : value) 
                {
                    dataAsString.append(Boolean.toString(b) + "; ");
                }
                dataAsString.append("]");
                break;
            }
            case BOOLEAN_2D_ARR:
            {
                boolean[][] value = DataDecoder.decodeBoolean2DArr(data);
                dataAsString.append("[");
                for (boolean[] b : value) 
                {
                    dataAsString.append("[");
                    for (boolean el : b) 
                    {
                        dataAsString.append(Boolean.toString(el) + "; ");
                    }
                    dataAsString.append("]");
                }
                dataAsString.append("]");
                break;
            }
            case BYTE:
            {
                byte value = DataDecoder.decodeByte(data);
                dataAsString.append(Byte.toString(value));
                break;
            }
            case BYTE_ARR:
            {
                byte[] value = DataDecoder.decodeByteArr(data);
                dataAsString.append("[");
                for (byte b : value) 
                {
                    dataAsString.append(Byte.toString(b) + "; ");
                }
                dataAsString.append("]");
                break;
            }
            case BYTE_2D_ARR:
            {
                byte[][] value = DataDecoder.decodeByte2DArr(data);
                dataAsString.append("[");
                for (byte[] bs : value)
                {
                    dataAsString.append("[");
                    for (byte b : bs) 
                    {
                        dataAsString.append(Byte.toString(b) + "; ");
                    }
                    dataAsString.append("]");
                }
                dataAsString.append("]");
                break;
            }
            case SHORT:
            {
                short value = DataDecoder.decodeShort(data);
                dataAsString.append(Short.toString(value));
                break;
            }
            case SHORT_ARR: 
            {
                short[] value = DataDecoder.decodeShortArr(data);
                dataAsString.append("[");
                for (short sh : value)
                {
                    dataAsString.append(Short.toString(sh) + "; ");
                }
                dataAsString.append("]");
    
                break;
            }
            case SHORT_2D_ARR:
            {
                short[][] value = DataDecoder.decodeShort2DArr(data);
                dataAsString.append("[");
                for (short[] bs : value)
                {
                    dataAsString.append("[");
                    for (short b : bs) 
                    {
                        dataAsString.append(Short.toString(b) + "; ");
                    }
                    dataAsString.append("]");
                }
                dataAsString.append("]");
                break;
            }
            case INT: 
            {
                int value = DataDecoder.decodeInt(data);
                dataAsString.append(Integer.toString(value));
                break;
            }
            case INT_ARR: 
            {
                int[] value = DataDecoder.decodeIntArr(data);
                dataAsString.append("[");
                for (int el : value)
                {
                    dataAsString.append(Integer.toString(el) + "; ");
                }
                dataAsString.append("]");
                break;
            }
            case INT_2D_ARR: 
            {
                int[][] value = DataDecoder.decodeInt2DArr(data);
                dataAsString.append("[");
                for (int[] arr : value)
                {
                    dataAsString.append("[");
                    for (int el : arr) 
                    {
                        dataAsString.append(Integer.toString(el) + "; ");
                    }
                    dataAsString.append("]");
                }
                dataAsString.append("]");
                break;
            }
            case LONG: 
            {
                long value = DataDecoder.decodeLong(data);
                dataAsString.append(Long.toString(value));
                break;
            }
            case LONG_ARR: 
            {
                long[] value = DataDecoder.decodeLongArr(data);
                dataAsString.append("[");
                for (long el : value) 
                {
                    dataAsString.append(Long.toString(el) + "; ");
                }
                dataAsString.append("]");
                break;
            }
            case LONG_2D_ARR: 
            {
                long[][] value = DataDecoder.decodeLong2DArr(data);
                dataAsString.append("[");
                for (long[] arr : value)
                {
                    dataAsString.append("[");
                    for (long el : arr) 
                    {
                        dataAsString.append(Long.toString(el) + "; ");
                    }
                    dataAsString.append("]");
                }
                dataAsString.append("]");
                break;
            }
            case FLOAT: 
            {
                float value = DataDecoder.decodeFloat(data);
                dataAsString.append(Float.toString(value));
                break;
            }
            case FLOAT_ARR: 
            {
                float[] value = DataDecoder.decodeFloatArr(data);
                dataAsString.append("[");
                for (float el : value) 
                {
                    dataAsString.append(Float.toString(el) + "; ");
                }
                dataAsString.append("]");
                break;
            }
            case FLOAT_2D_ARR: 
            {
                float[][] value = DataDecoder.decodeFloat2DArr(data);
                dataAsString.append("[");
                for (float[] arr : value)
                {
                    dataAsString.append("[");
                    for (float el : arr)
                    {
                        dataAsString.append(Float.toString(el) + "; ");
                    }
                    dataAsString.append("]");
                }
                dataAsString.append("]");
                break;
            }
            case DOUBLE: 
            {
                double value = DataDecoder.decodeDouble(data);
                dataAsString.append(Double.toString(value));
                break;
            }
            case DOUBLE_ARR:
            {
                double[] value = DataDecoder.decodeDoubleArr(data);
                dataAsString.append("[");
                for (double el : value)
                {
                    dataAsString.append(Double.toString(el) + "; ");
                }
                dataAsString.append("]");
                break;
            }
            case DOUBLE_2D_ARR:
            {
                double[][] value = DataDecoder.decodeDouble2DArr(data);
                dataAsString.append("[");
                for (double[] arr : value)
                {
                    dataAsString.append("[");
                    for (double el : arr)
                    {
                        dataAsString.append(Double.toString(el) + "; ");
                    }
                    dataAsString.append("]");
                }
                dataAsString.append("]");
                break;
            }
            case STRING:
            {
                String value = DataDecoder.decodeString(data);
                dataAsString.append(value);
                break;
            }
            case STRING_ARR:
            {
                String[] value = DataDecoder.decodeStringArr(data);
                dataAsString.append("[");
                for (String el : value) 
                {
                    dataAsString.append(el + "; ");
                }
                dataAsString.append("]");
                break;
            }
            case STRING_2D_ARR: 
            {
                String[][] value = DataDecoder.decodeString2DArr(data);
                dataAsString.append("[");
                for (String[] arr : value) 
                {
                    dataAsString.append("[");
                    for (String el : arr) 
                    {
                        dataAsString.append(el + "; ");
                    }
                    dataAsString.append("]");
                }
                dataAsString.append("]");
                break;
            }
            default: 
            {
                dataAsString.append("[" + data.toString() + "]");
                break;
            }
        }
        return dataAsString.toString();
    }
}
