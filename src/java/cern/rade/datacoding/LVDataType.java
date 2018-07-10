package cern.rade.datacoding;
/**
 * Interface with all the type of data in LabVIEW used to know which data type to encode or decode.
 *
 * @author adediosf
 */

public interface LVDataType 
{
	public static final byte INT_8 = 1;
	public static final byte INT_16 = 2;
	public static final byte INT_32 = 3;
	public static final byte INT_64 = 4;
	public static final byte UINT_8 = 5;
	public static final byte UINT_16 = 6;
	public static final byte UINT_32 = 7;
	public static final byte UINT_64 = 8;
	public static final byte SGL = 9;
	public static final byte DBL = 10;
	public static final byte EXT = 11;
	public static final byte SGL_CPX = 12;
	public static final byte DBL_CPX = 13;
	public static final byte EXT_CPX = 14;
	public static final byte ENUM_8 = 21;
	public static final byte ENUM_16 = 22;
	public static final byte ENUM_32 = 23;
	public static final byte SGL_PHS = 25;
	public static final byte DBL_PHS = 26;
	public static final byte EXT_PHS = 27;
	public static final byte SGL_PHS_CPX = 28;
	public static final byte DBL_PHS_CPX = 29;
	public static final byte EXT_PHS_CPX = 29;
	
	public static final byte BOOL = 33;
	public static final byte STRING = 48;
	public static final byte PATH = 50;
	public static final byte PICTURE = 51;
	public static final byte ARRAY = 64;
	public static final byte CLUSTER = 80;
	public static final byte WAVE_FORM = 84;
	public static final byte REFNUM = 112;
	public static final byte VARIANT = 83;	
	
	public static final byte UNKNOWN = -1;	
	
	public static final byte SKIPPED_WITH_NAME = 64;
	public static final byte SKIPPED_WITHOUT_NAME = 0;
}
