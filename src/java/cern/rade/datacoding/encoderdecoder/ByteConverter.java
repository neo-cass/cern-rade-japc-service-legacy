package cern.rade.datacoding.encoderdecoder;

public class ByteConverter
{
    
    /** 
     * Method to decode data from LabVIEW to byte[]
     * @param shortArr array of shorts
     * @return array of bytes with the information
     */
    public static byte[] shortArrToByteArr(short[] shortArr) 
    {
	    byte[] byte_array = new byte[shortArr.length*2];
	    //When it is written a short the high byte is first.
	    for (int i = 0; i < shortArr.length; ++i)
	    {
                 byte_array[2*i] = getByte2(shortArr[i]);
                 byte_array[2*i+1] = getByte1(shortArr[i]);
	    }
	    
	    return byte_array;
	}
    
    /**
     * To get the low byte of a short
     * @param s short to analyse
     * @return low byte
     */
    private static byte getByte1(short s)
    {
        return (byte)(s & 0xff);
    }

    /**
     * To get the high byte of a short
     * @param s short to analyse
     * @return high byte
     */
    private static byte getByte2(short s)
    {
    	return (byte)((s >> 8) & 0xff);
    }
    /** 
     * Method call to encode data as Array (LV format)
     * @param byteArr data to encode
     * @return array of shorts  
     */
    public static short[] byteArrToShortArr(byte[] byteArr)
    {
    	
    	short[] shortArr = new short[(byteArr.length + 1)/2];
    	
		for (int i = 0; i < shortArr.length; i++)
		{
			byte byte1 = byteArr[2*i];
			byte byte2 = 0;
			if (2*i+1 < byteArr.length)
			{
			    byte2 = byteArr[2*i+1];
			}				
			shortArr[i] =  (short) ((byte1 & 0xff) << 8 | byte2 & 0xff);;
		}
		
		return shortArr;
    }
}
