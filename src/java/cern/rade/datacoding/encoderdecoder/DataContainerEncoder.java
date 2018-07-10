package cern.rade.datacoding.encoderdecoder;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.TypeDescriptor;
import cern.rade.datacoding.TypeDescriptorFactory;

public class DataContainerEncoder 
{

	/**
	 * Encode items of DataContainer to LV format.
	 * First, the numbers of elements of the array and then each element.
	 * String (fieldName) + byte[] (Type Descriptor) + String (data)
	 * @param container @see DataContainer 
	 * @param dos output stream
	 * @throws IOException
	 */
	static public void encodeAsArray(DataContainer container, DataOutputStream dos) 
	        throws IOException
	{
		if (container.getType() == ContainerType.ARRAY)
		{

			List<DataCluster> dataClusters = container.getDataClusters();

			dos.writeInt(dataClusters.size());

			for (int i=0; i< dataClusters.size(); i++)
			{
				DataCluster dataCluster = dataClusters.get(i);

				DataEncoder.writeString(dataCluster.getFieldName(), dos);

				byte[] typeDescriptorData = TypeDescriptorEncoder.encodeTypeDescriptor(dataCluster.getTypeDescriptor());
				short[] tyteDescriptorDataAsShort = ByteConverter.byteArrToShortArr(typeDescriptorData);

				DataEncoder.writeShortArr(tyteDescriptorDataAsShort, dos);
				DataEncoder.writeByteArrAsString(dataCluster.getData(), dos);
			}

		}
		else
		{
			throw new IllegalArgumentException("DataContainerEncode.java: can't encode container, type = " + container.getType().toString());
		}

	}

	/**
	 * Encode items of DataContainer to LV format as old version.
	 * First, number of cluster and then the clusters as String(fieldname) + String(datatype) + Byte[] as String(data)
	 * The difference between the new version is that the typedescriptor is written as string and not like short array.
	 * @param container @see DataContainer
	 * @param dos output stream with the data converter
	 * @throws IOException
	 */
	static public void encodeAsOldVersionArray(DataContainer container, DataOutputStream dos)
	        throws IOException
	{
		if (container.getType() == ContainerType.OLD_VERSION)
		{
			List<DataCluster> dataClusters = container.getDataClusters();
			dos.writeInt(dataClusters.size());

			for (int i=0; i< dataClusters.size(); i++)
			{
				DataCluster dataCluster = dataClusters.get(i);

				DataEncoder.writeString(dataCluster.getFieldName(), dos);
				String dataTypeName = dataCluster.getTypeDescriptor().getType().getStringName();
				DataEncoder.writeString(dataTypeName, dos);
				DataEncoder.writeByteArrAsString(dataCluster.getData(), dos);
			}
		}
		else 
		{
			throw new IllegalArgumentException("DataContainerEncode.java: can't encode container, type = " + container.getType().toString());
		}
	}


	/**
	 * Encode DataContainer as Cluster to send it to labVIEW
	 * @param container container data
	 * @param name 
	 * @return the cluster encoded
	 * @throws IOException
	 */
	static public DataCluster encodeAsCluster(DataContainer container, String name) 
	        throws IOException 
	{
		//saving as array of standard clusters, clusterType=Cluster_arr
		if (container.getType() == ContainerType.ARRAY)
		{
			TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayOfStandartClusterTypeDescriptor();
			typeDescriptor.setFieldNameDecoded(container.getName());
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);
			encodeAsArray(container, dos);
			return new DataCluster(name, typeDescriptor, bos.toByteArray());
		}
		else if (container.getType()== ContainerType.CLUSTER)
		{
			// saving as a cluster, type = Cluster
			ArrayList<TypeDescriptor> elementTypeDescriptors = new ArrayList<TypeDescriptor>();
			ByteArrayOutputStream bos = new ByteArrayOutputStream();

			for (int i = 0; i < container.getDataClusters().size(); i++) 
			{
				DataCluster dataCluster = container.getDataClusters().get(i);
				elementTypeDescriptors.add(dataCluster.getTypeDescriptor());
				bos.write(dataCluster.getData());
			}

			TypeDescriptor typeDescriptor = TypeDescriptorFactory
					.createClustertypeDescriptor(elementTypeDescriptors, name);
			typeDescriptor.setFieldNameDecoded(container.getName());
			return new DataCluster(name, typeDescriptor, bos.toByteArray());
		} 
		else if (container.getType() ==  ContainerType.OLD_VERSION) 
		{
			//Do not need decode for OLD_VERSION. Is used only for getParameter and Sub!!!
			// saving as a cluster, type = OldClusterData
			TypeDescriptor typeDescriptor = TypeDescriptorFactory.createArrayOldVersionClusterTypeDescriptor();
			typeDescriptor.setFieldNameDecoded(container.getName());
			ByteArrayOutputStream bos = new ByteArrayOutputStream();
			DataOutputStream dos = new DataOutputStream(bos);
			encodeAsOldVersionArray(container, dos);
			return new DataCluster(name, typeDescriptor, bos.toByteArray());
		} 
		else
		{
			throw new IllegalArgumentException("DataContainerEncode.java: can't encode container, type = " + container.getType().toString());
		}
	}
}
