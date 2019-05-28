package cern.rade.datacoding.encoderdecoder;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;

import cern.japc.core.ParameterException;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.DataType;
import cern.rade.datacoding.TypeDescriptor;

public class DataContainerDecoder 
{

	/**
	 * Parsing list of DataCluster(String, byte[], String) like FieldCluster.
	 * First, it is the numbers of cluster and then for every cluster it is the fieldName, the
	 * type descriptor as short array and then the data itself as String.
	 * @param dis the data input 
	 * @return the data container with the information from labVIEW
	 * @throws IOException
	 * @throws ParameterException
	 */
	static public DataContainer decodeAsArray(DataInputStream dis)
	        throws IOException, ParameterException
	{

		ArrayList<DataCluster> dataClusters = new ArrayList<DataCluster>();

		//When Variant to Flattened String is used, first it puts the size of the string
		int size = dis.readInt();
		
		String fieldName;
		TypeDescriptor fieldType;
		byte[] data;

		for (int i=0; i<size; i++)
		{
			fieldName = DataDecoder.readString(dis);

			//The fieldCluster is mapped with String, short[], String
			short[] descriptorData = DataDecoder.readShortArr(dis);
			byte[] descriptorDataAsByte = ByteConverter.shortArrToByteArr(descriptorData);

			fieldType = TypeDescriptorDecoder.decodeTypeDescriptor(descriptorDataAsByte);

		    data = DataDecoder.readStringAsByteArr(dis);

			DataCluster dataCluster = new DataCluster(fieldName, fieldType, data);
			dataClusters.add(dataCluster);
		}

		return new DataContainer(ContainerType.ARRAY, dataClusters);
	}



	/**
	 * Decoding data of DataCluster as DataContainer sending as it from labVIEW
	 * @param dataCluster @see DataCluster which it's inside the DataContainer
	 * @return the data container with the information of the DataCluster
	 * @throws IOException
	 * @throws ParameterException
	 */
	static public DataContainer decodeClusterAsContainer(DataCluster dataCluster) 
	        throws IOException, ParameterException 
	{

		TypeDescriptor typeDescriptor = dataCluster.getTypeDescriptor();
		byte[] clusterdata = dataCluster.getData();
		ByteArrayInputStream bis = new ByteArrayInputStream(clusterdata);
		DataInputStream dis = new DataInputStream(bis);

		//Array of standard clusters
		if (typeDescriptor.getType()==DataType.CLUSTER_ARR)
		{
			return decodeAsArray(dis);
		}

		//Cluster
		if (typeDescriptor.getClusterElementsTypeDescriptors()==null)
		{
			throw new IllegalArgumentException("Can't decode cluster. Elements type descriptors are null");
		}

		ArrayList<DataCluster> dataClusters = new ArrayList<DataCluster>();
		String fieldName;
		TypeDescriptor fieldType;
		byte[] data;

		int size = typeDescriptor.getClusterElementsTypeDescriptors().size();

		for (int i=0; i<size; i++)
		{

			fieldType = typeDescriptor.getClusterElementsTypeDescriptors().get(i);

			if (fieldType.getFieldNameDecoded()!=null)
			{
				fieldName = fieldType.getFieldNameDecoded();
			} 
			else 
			{
				fieldName = Integer.toString(i);
			}

			if (fieldType.getType()==DataType.CLUSTER)
			{
				throw new IllegalArgumentException("Can't decode cluster inside cluster");
			}

			data = DataDecoder.readByType(fieldType.getType(), dis);

			DataCluster elementDataCluster = new DataCluster(fieldName, fieldType, data);
			dataClusters.add(elementDataCluster);
		}

		return new DataContainer(ContainerType.CLUSTER, dataClusters);
	}
}
