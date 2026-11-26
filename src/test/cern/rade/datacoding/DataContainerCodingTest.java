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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataContainerCodingTest {


	@Test


	public void testCodingAsArray() throws IOException, ParameterException{
		ArrayList<DataCluster> dataClusters = new ArrayList<DataCluster>();
		DataContainer container = new DataContainer(ContainerType.ARRAY, dataClusters);

		String boolName = "Boolean";
		container.writeBoolean(boolName, true);

		String byteName = "Byte";
		container.writeByte(byteName, (byte)87);

		String strName = "String";
		container.writeString(strName, "SomeString");

		double[] arr = {345.3, 34.4, 67.4};

		String dblName = "double[]";
		container.writeDoubleArr(dblName, arr);

		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		DataOutputStream dos = new DataOutputStream(bos);
		DataContainerEncoder.encodeAsArray(container, dos);

		ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
		DataInputStream dis = new DataInputStream(bis);

		DataContainer containerDecoded = DataContainerDecoder.decodeAsArray(dis);

		assertEquals(container.getType(), containerDecoded.getType());
		assertEquals(container.getDataClusters().size(), containerDecoded.getDataClusters().size());

		List<DataCluster> clusters = container.getDataClusters();
		List<DataCluster> clusterDecoded = containerDecoded.getDataClusters();

		for (int i=0; i<clusters.size(); i++){
			assertEquals(clusters.get(i).getFieldName(), clusterDecoded.get(i).getFieldName());
			assertEquals(clusters.get(i).getType(), clusterDecoded.get(i).getType());
		}
	}

	@Test

	public void testCodingAsCluster() throws IOException, ParameterException{
		ArrayList<DataCluster> dataClusters = new ArrayList<DataCluster>();
		DataContainer container = new DataContainer(ContainerType.CLUSTER, dataClusters);

		String boolName = "Boolean";
		container.writeBoolean(boolName, true);

		String byteName = "Byte";
		container.writeByte(byteName, (byte)87);

		String strName = "String";
		container.writeString(strName, "SomeString");

		double[] arr = {345.3, 34.4, 67.4};

		String dblName = "double[]";
		container.writeDoubleArr(dblName, arr);

		DataCluster containerDataCluster = DataContainerEncoder.encodeAsCluster(container, "DataContainer");

		assertEquals(containerDataCluster.getFieldName(), "DataContainer");
		assertEquals(containerDataCluster.getType(), DataType.CLUSTER);

		DataContainer containerDecoded = DataContainerDecoder.decodeClusterAsContainer(containerDataCluster);

		assertEquals(container.getType(), containerDecoded.getType());
		assertEquals(container.getDataClusters().size(), containerDecoded.getDataClusters().size());

		List<DataCluster> clusters = container.getDataClusters();
		List<DataCluster> clusterDecoded = containerDecoded.getDataClusters();

		for (int i=0; i<clusters.size(); i++){
			assertEquals(clusters.get(i).getType(), clusterDecoded.get(i).getType());
		}
	}

	@Test

	public void testCodingAsOldVersionCluster() throws IOException{
		ArrayList<DataCluster> dataClusters = new ArrayList<DataCluster>();
		DataContainer container = new DataContainer(ContainerType.OLD_VERSION, dataClusters);
		String boolName = "Boolean";
		container.writeBoolean(boolName, true);

		String byteName = "Byte";
		container.writeByte(byteName, (byte)87);

		String strName = "String";
		container.writeString(strName, "SomeString");

		double[] arr = {345.3, 34.4, 67.4};

		String dblName = "double[]";
		container.writeDoubleArr(dblName, arr);

		DataCluster containerDataCluster = DataContainerEncoder.encodeAsCluster(container, "DataContainer");

		assertEquals(containerDataCluster.getFieldName(), "DataContainer");
		assertEquals(containerDataCluster.getType(), DataType.CLUSTER_ARR_OLD_VERSION);

		assertEquals(containerDataCluster.getTypeDescriptor().getArrayElementTypeDescriptor().getType(), DataType.CLUSTER);
	}

}
