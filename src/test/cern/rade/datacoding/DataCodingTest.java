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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataCodingTest {

	@Test

	public void testDataClusterCodingAsArray() throws ParameterException {
		ArrayList<DataCluster> list = new ArrayList<DataCluster>();

		byte[] someData = {32, 32, 34, 4};

		TypeDescriptor intTypeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.INT, "Some cluster");

		list.add(new DataCluster("Field1", intTypeDescriptor, someData));
		list.add(new DataCluster("Field2", intTypeDescriptor, someData));
		list.add(new DataCluster("Field3", intTypeDescriptor, someData));

		DataContainer container = new DataContainer(ContainerType.ARRAY, list);

		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataContainerEncoder.encodeAsArray(container, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			DataContainer containerDecoded = DataContainerDecoder.decodeAsArray(dis);
			List<DataCluster> listDecoded = containerDecoded.getDataClusters();

			assertEquals(list.size(), listDecoded.size());

			for (int i=0; i<list.size(); i++){
				assertTrue(list.get(i).dataEqual(listDecoded.get(i)));
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testIntCoding(){
		int value = 22145;
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeInt(value, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);      String fieldName = "SomeName";
	        DataType fieldType = DataType.INT;
	        byte[] data = {123, 12, 23};
	        TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.INT, fieldName);
	        DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
	        assertEquals(fieldName, dataCluster.getFieldName());
	        assertTrue(fieldType == dataCluster.getTypeDescriptor().getType());
	        assertEquals(data, dataCluster.getData());

			int valueDecoded = DataDecoder.readInt(dis);

			assertEquals(value, valueDecoded);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testIntArrCoding(){
		int[] arr = {14, 34, 224};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeIntArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			int[] arrDecoded = DataDecoder.readIntArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++)
				assertEquals(arr[i], arrDecoded[i]);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testInt2DArrCoding(){
		int[][] arr = {{3,4,5,67,456546}, {4,5,23,56,546}, {123,7567,34534,234,234}};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeInt2DArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			int[][] arrDecoded = DataDecoder.readInt2DArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++){
				assertEquals(arr[i].length, arrDecoded[i].length);
				for (int j=0; j<arr[i].length; j++)
					assertEquals(arr[i][j], arrDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testShortCoding(){
		short value = 27368;
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeShort(value, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			short valueDecoded = DataDecoder.readShort(dis);

			assertEquals(value, valueDecoded);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testShortArrCoding(){
		short[] arr = {3,4,5,67,6546};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeShortArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			short[] arrDecoded = DataDecoder.readShortArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++)
				assertEquals(arr[i], arrDecoded[i]);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testShort2DArrCoding(){
		short[][] arr = {{3,4,5,67,5646}, {4,5,23,56,546}, {123,7567,4534,234,234}};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeShort2DArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			short[][] arrDecoded = DataDecoder.readShort2DArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++){
				assertEquals(arr[i].length, arrDecoded[i].length);
				for (int j=0; j<arr[i].length; j++)
					assertEquals(arr[i][j], arrDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testByteCoding(){
		byte value = 68;
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeByte(value, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			byte valueDecoded = DataDecoder.readByte(dis);

			assertEquals(value, valueDecoded);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testByteArrCoding(){
		byte[] arr = {3,4,5,67,66};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeByteArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			byte[] arrDecoded = DataDecoder.readByteArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++)
				assertEquals(arr[i], arrDecoded[i]);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testByte2DArrCoding(){
		byte [][] arr = {{3,4,5,67,56}, {4,5,23,56,56}, {123,77,44,2,24}};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeByte2DArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			byte[][] arrDecoded = DataDecoder.readByte2DArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++){
				assertEquals(arr[i].length, arrDecoded[i].length);
				for (int j=0; j<arr[i].length; j++)
					assertEquals(arr[i][j], arrDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testLongCoding(){
		long value = 68;
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeLong(value, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			long valueDecoded = DataDecoder.readLong(dis);

			assertEquals(value, valueDecoded);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testLongArrCoding(){
		long[] arr = {3,4,5,67,66};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeLongArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			long[] arrDecoded = DataDecoder.readLongArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++)
				assertEquals(arr[i], arrDecoded[i]);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testLong2DArrCoding(){
		long [][] arr = {{3,4,5,67,56}, {4,5,23,56,56}, {123,77,44,2,24}};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeLong2DArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			long[][] arrDecoded = DataDecoder.readLong2DArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++){
				assertEquals(arr[i].length, arrDecoded[i].length);
				for (int j=0; j<arr[i].length; j++)
					assertEquals(arr[i][j], arrDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testFloatCoding(){
		float value = 68.2f;
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeFloat(value, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			float valueDecoded = DataDecoder.readFloat(dis);

			assertEquals(value, valueDecoded);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testFloatArrCoding(){
		float[] arr = {3,4,5,67,66.89f};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeFloatArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			float[] arrDecoded = DataDecoder.readFloatArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++)
				assertEquals(arr[i], arrDecoded[i]);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testFloat2DArrCoding(){
		float [][] arr = {{3,4,5,67,56}, {4,5,23,56,56}, {12.9f,77,44,2,24}};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeFloat2DArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			float[][] arrDecoded = DataDecoder.readFloat2DArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++){
				assertEquals(arr[i].length, arrDecoded[i].length);
				for (int j=0; j<arr[i].length; j++)
					assertEquals(arr[i][j], arrDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testDoubleCoding(){
		double value = 68.2;
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeDouble(value, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			double valueDecoded = DataDecoder.readDouble(dis);

			assertEquals(value, valueDecoded);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testDoubleArrCoding(){
		double[] arr = {3,4,5,67,66.89f};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeDoubleArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			double[] arrDecoded = DataDecoder.readDoubleArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++)
				assertEquals(arr[i], arrDecoded[i]);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testDouble2DArrCoding(){
		double [][] arr = {{3,4,5,67,56}, {4,5,23,56,56}, {12.9f,77,44,2,24}};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeDouble2DArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			double[][] arrDecoded = DataDecoder.readDouble2DArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++){
				assertEquals(arr[i].length, arrDecoded[i].length);
				for (int j=0; j<arr[i].length; j++)
					assertEquals(arr[i][j], arrDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testBooleanCoding(){
		boolean value = true;
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeBoolean(value, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			boolean valueDecoded = DataDecoder.readBoolean(dis);

			assertEquals(value, valueDecoded);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testBooleanArrCoding(){
		boolean[] arr = {true, false, true};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeBooleanArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			boolean[] arrDecoded = DataDecoder.readBooleanArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++)
				assertEquals(arr[i], arrDecoded[i]);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testBoolean2DArrCoding(){
		boolean [][] arr = {{true,false,true}, {false,false,false}, {true,true,true}};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeBoolean2DArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			boolean[][] arrDecoded = DataDecoder.readBoolean2DArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++){
				assertEquals(arr[i].length, arrDecoded[i].length);
				for (int j=0; j<arr[i].length; j++)
					assertEquals(arr[i][j], arrDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testStringCoding(){
		String value = "dfjsdhgfjhsdgfjsdgjfhg";
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeString(value, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			String valueDecoded = DataDecoder.readString(dis);

			assertEquals(value, valueDecoded);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testStringArrCoding(){
		String[] arr = {"asiduoiasudoiaudogjh","","asuydiuaysd"};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeStringArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			String[] arrDecoded = DataDecoder.readStringArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++)
				assertEquals(arr[i], arrDecoded[i]);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test

	public void testString2DArrCoding(){
		String [][] arr = {{"euiaou", "ldsifjlsdf", "dsfioisdufoisd"}, {"dljfhshfkjs", "skjdfhkj", "lfhksjhfkj"}};
		try {

			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);

			DataEncoder.writeString2DArr(arr, dos);

			ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
			DataInputStream dis = new DataInputStream(bis);

			String[][] arrDecoded = DataDecoder.readString2DArr(dis);

			assertEquals(arr.length, arrDecoded.length);

			for (int i=0; i<arr.length; i++){
				assertEquals(arr[i].length, arrDecoded[i].length);
				for (int j=0; j<arr[i].length; j++)
					assertEquals(arr[i][j], arrDecoded[i][j]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}


	@Test


	public void testBooleanEncodingDecoding() throws IOException{
		boolean bool = true;
		byte[] data = DataEncoder.encodeBoolean(bool);
		assertEquals(bool, DataDecoder.decodeBoolean(data));
	}

	@Test

	public void testBooleanArrEncodingDecoding() throws IOException{

		boolean[] boolArr = {true, false, false};
		byte[] data = DataEncoder.encodeBooleanArr(boolArr);
		boolean[] boolArrDecoded = DataDecoder.decodeBooleanArr(data);
		assertEquals(boolArr.length, boolArrDecoded.length);
		for (int i=0; i<boolArr.length; i++)
			assertEquals(boolArr[i], boolArrDecoded[i]);
	}

	@Test

	public void testBoolean2DArrEncodingDecoding() throws IOException{
		boolean[][] bool2DArr = {{true, false, false}, {true, true, false}};
		byte[] data = DataEncoder.encodeBoolean2DArr(bool2DArr);
		boolean[][] bool2DArrDecoded = DataDecoder.decodeBoolean2DArr(data);
		assertEquals(bool2DArr.length, bool2DArrDecoded.length);
		for (int i=0; i<bool2DArr.length; i++){
			assertEquals(bool2DArr[i].length, bool2DArrDecoded[i].length);
			for (int j=0; j<bool2DArr[i].length; j++)
				assertEquals(bool2DArr[i][j], bool2DArrDecoded[i][j]);
		}
	}

	@Test

	public void testIntEncodingDecoding() throws IOException{
		int value = 1;
		byte[] data = DataEncoder.encodeInt(value);
		assertEquals(value, DataDecoder.decodeInt(data));
	}

	@Test

	public void testIntArrEncodingDecoding() throws IOException{

		int[] arr = {12312312, 12313, 31231};
		byte[] data = DataEncoder.encodeIntArr(arr);
		int[] arrDecoded = DataDecoder.decodeIntArr(data);
		assertEquals(arr.length, arrDecoded.length);
		for (int i=0; i<arr.length; i++)
			assertEquals(arr[i], arrDecoded[i]);
	}

	@Test

	public void testInt2DArrEncodingDecoding() throws IOException{
		int[][] arr2D = {{1213, 123123, 435345}, {34535, 345345, 435345}};
		byte[] data = DataEncoder.encodeInt2DArr(arr2D);
		int[][] arr2DDecoded = DataDecoder.decodeInt2DArr(data);
		assertEquals(arr2D.length, arr2DDecoded.length);
		for (int i=0; i<arr2D.length; i++){
			assertEquals(arr2D[i].length, arr2DDecoded[i].length);
			for (int j=0; j<arr2D[i].length; j++)
				assertEquals(arr2D[i][j], arr2DDecoded[i][j]);
		}
	}

	@Test

	public void testShortEncodingDecoding() throws IOException{
		short value = 2313;
		byte[] data = DataEncoder.encodeShort(value);
		assertEquals(value, DataDecoder.decodeShort(data));
	}

	@Test

	public void testShortArrEncodingDecoding() throws IOException{

		short[] arr = {234, 546, 678};
		byte[] data = DataEncoder.encodeShortArr(arr);
		short[] arrDecoded = DataDecoder.decodeShortArr(data);
		assertEquals(arr.length, arrDecoded.length);
		for (int i=0; i<arr.length; i++)
			assertEquals(arr[i], arrDecoded[i]);
	}

	@Test

	public void testShort2DArrEncodingDecoding() throws IOException{
		short[][] arr2D = {{23424, 646, 5464}, {32434, 5757, 234}};
		byte[] data = DataEncoder.encodeShort2DArr(arr2D);
		short[][] arr2DDecoded = DataDecoder.decodeShort2DArr(data);
		assertEquals(arr2D.length, arr2DDecoded.length);
		for (int i=0; i<arr2D.length; i++){
			assertEquals(arr2D[i].length, arr2DDecoded[i].length);
			for (int j=0; j<arr2D[i].length; j++)
				assertEquals(arr2D[i][j], arr2DDecoded[i][j]);
		}
	}

	@Test

	public void testLongEncodingDecoding() throws IOException{
		long value = 2313;
		byte[] data = DataEncoder.encodeLong(value);
		assertEquals(value, DataDecoder.decodeLong(data));
	}

	@Test

	public void testLongArrEncodingDecoding() throws IOException{

		long[] arr = {234, 546, 678};
		byte[] data = DataEncoder.encodeLongArr(arr);
		long[] arrDecoded = DataDecoder.decodeLongArr(data);
		assertEquals(arr.length, arrDecoded.length);
		for (int i=0; i<arr.length; i++)
			assertEquals(arr[i], arrDecoded[i]);
	}

	@Test

	public void testLong2DArrEncodingDecoding() throws IOException{
		long[][] arr2D = {{23424, 646, 5464}, {32434, 5757, 234}};
		byte[] data = DataEncoder.encodeLong2DArr(arr2D);
		long[][] arr2DDecoded = DataDecoder.decodeLong2DArr(data);
		assertEquals(arr2D.length, arr2DDecoded.length);
		for (int i=0; i<arr2D.length; i++){
			assertEquals(arr2D[i].length, arr2DDecoded[i].length);
			for (int j=0; j<arr2D[i].length; j++)
				assertEquals(arr2D[i][j], arr2DDecoded[i][j]);
		}
	}

	@Test

	public void testByteEncodingDecoding() throws IOException{
		byte value = 23;
		byte[] data = DataEncoder.encodeByte(value);
		assertEquals(value, DataDecoder.decodeByte(data));
	}

	@Test

	public void testByteArrEncodingDecoding() throws IOException{

		byte[] arr = {4, 46, 78};
		byte[] data = DataEncoder.encodeByteArr(arr);
		byte[] arrDecoded = DataDecoder.decodeByteArr(data);
		assertEquals(arr.length, arrDecoded.length);
		for (int i=0; i<arr.length; i++)
			assertEquals(arr[i], arrDecoded[i]);
	}

	@Test

	public void testByte2DArrEncodingDecoding() throws IOException{
		byte[][] arr2D = {{23, 46, 54}, {34, 5, 24}};
		byte[] data = DataEncoder.encodeByte2DArr(arr2D);
		byte[][] arr2DDecoded = DataDecoder.decodeByte2DArr(data);
		assertEquals(arr2D.length, arr2DDecoded.length);
		for (int i=0; i<arr2D.length; i++){
			assertEquals(arr2D[i].length, arr2DDecoded[i].length);
			for (int j=0; j<arr2D[i].length; j++)
				assertEquals(arr2D[i][j], arr2DDecoded[i][j]);
		}
	}

	@Test

	public void testFloatEncodingDecoding() throws IOException{
		float value = 2313;
		byte[] data = DataEncoder.encodeFloat(value);
		assertEquals(value, DataDecoder.decodeFloat(data));
	}

	@Test

	public void testFloatArrEncodingDecoding() throws IOException{

		float[] arr = {234, 546, 678};
		byte[] data = DataEncoder.encodeFloatArr(arr);
		float[] arrDecoded = DataDecoder.decodeFloatArr(data);
		assertEquals(arr.length, arrDecoded.length);
		for (int i=0; i<arr.length; i++)
			assertEquals(arr[i], arrDecoded[i]);
	}

	@Test

	public void testFloat2DArrEncodingDecoding() throws IOException{
		float[][] arr2D = {{23424, 646, 5464}, {32434, 5757, 234}};
		byte[] data = DataEncoder.encodeFloat2DArr(arr2D);
		float[][] arr2DDecoded = DataDecoder.decodeFloat2DArr(data);
		assertEquals(arr2D.length, arr2DDecoded.length);
		for (int i=0; i<arr2D.length; i++){
			assertEquals(arr2D[i].length, arr2DDecoded[i].length);
			for (int j=0; j<arr2D[i].length; j++)
				assertEquals(arr2D[i][j], arr2DDecoded[i][j]);
		}
	}

	@Test

	public void testDoubleEncodingDecoding() throws IOException{
		double value = 2313;
		byte[] data = DataEncoder.encodeDouble(value);
		assertEquals(value, DataDecoder.decodeDouble(data));
	}

	@Test

	public void testDoubleArrEncodingDecoding() throws IOException{

		double[] arr = {234, 546, 678};
		byte[] data = DataEncoder.encodeDoubleArr(arr);
		double[] arrDecoded = DataDecoder.decodeDoubleArr(data);
		assertEquals(arr.length, arrDecoded.length);
		for (int i=0; i<arr.length; i++)
			assertEquals(arr[i], arrDecoded[i]);
	}

	@Test

	public void testDouble2DArrEncodingDecoding() throws IOException{
		double[][] arr2D = {{23424, 646, 5464}, {32434, 5757, 234}};
		byte[] data = DataEncoder.encodeDouble2DArr(arr2D);
		double[][] arr2DDecoded = DataDecoder.decodeDouble2DArr(data);
		assertEquals(arr2D.length, arr2DDecoded.length);
		for (int i=0; i<arr2D.length; i++){
			assertEquals(arr2D[i].length, arr2DDecoded[i].length);
			for (int j=0; j<arr2D[i].length; j++)
				assertEquals(arr2D[i][j], arr2DDecoded[i][j]);
		}
	}

	@Test

	public void testStringEncodingDecoding() throws IOException{
		String value = "jhgjhgfjhsdgjfhgsdjhfgsjdf";
		byte[] data = DataEncoder.encodeString(value);
		assertEquals(value, DataDecoder.decodeString(data));
	}

	@Test

	public void testStringArrEncodingDecoding() throws IOException{

		String[] arr = {"kdkajhdjkad", "sdhfgjsdhgfsdhgfjsdhgf", "kjdfhksjdfhkjsdf"};
		byte[] data = DataEncoder.encodeStringArr(arr);
		String[] arrDecoded = DataDecoder.decodeStringArr(data);
		assertEquals(arr.length, arrDecoded.length);
		for (int i=0; i<arr.length; i++)
			assertEquals(arr[i], arrDecoded[i]);
	}

	@Test

	public void testString2DArrEncodingDecoding() throws IOException{
		String[][] arr2D = {{"sdfhgsdfgsdhfgs", "ksdfoyiuyjhgvjhs", "sdkfjhsjkdfhksjdfh"},
							{"sdfjhskjdfhkjsdfhkjsdfh", "dlfjkhkhdajksdhkjasd", "ajdhajkdhkjadhkjadhkajhdkjas"}};
		byte[] data = DataEncoder.encodeString2DArr(arr2D);
		String[][] arr2DDecoded = DataDecoder.decodeString2DArr(data);
		assertEquals(arr2D.length, arr2DDecoded.length);
		for (int i=0; i<arr2D.length; i++){
			assertEquals(arr2D[i].length, arr2DDecoded[i].length);
			for (int j=0; j<arr2D[i].length; j++)
				assertEquals(arr2D[i][j], arr2DDecoded[i][j]);
		}
	}
}
