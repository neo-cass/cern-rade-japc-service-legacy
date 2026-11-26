package cern.rade.datacoding;

import cern.rade.datacoding.encoderdecoder.ByteConverter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ByteConverterTest {
	@Test
	public void testByteToShortConvertion(){
		byte[] byteArr = {3, 4, -128, 127, 7, 8, 0};
		short[] shortArr = ByteConverter.byteArrToShortArr(byteArr);
		byte[] byteArrDecoded = ByteConverter.shortArrToByteArr(shortArr);
		
		assertTrue(byteArr.length <= byteArrDecoded.length);
		for (int i=0; i < byteArr.length; i++)
			assertEquals(byteArr[i], byteArrDecoded[i]);
	}
	
	@Test
	
	public void testShortToByteConvertion(){
		short[] shortArr = {455, 435, 3243, -32768, 32767, 0};
		byte[] byteArr = ByteConverter.shortArrToByteArr(shortArr);
		short[] shortArrDecoded = ByteConverter.byteArrToShortArr(byteArr);
		
		assertEquals(shortArr.length, shortArrDecoded.length);
		for (int i=0; i < shortArr.length; i++)
			assertEquals(shortArr[i], shortArrDecoded[i]);
		
	}
}
