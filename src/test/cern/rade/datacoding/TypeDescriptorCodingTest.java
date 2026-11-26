package cern.rade.datacoding;

import java.io.IOException;
import java.util.ArrayList;

import cern.japc.core.ParameterException;
import cern.rade.datacoding.encoderdecoder.TypeDescriptorDecoder;
import cern.rade.datacoding.encoderdecoder.TypeDescriptorEncoder;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TypeDescriptorCodingTest
{
	@Test
	public void testTypeDescriptorCoding() 
	        throws IOException, ParameterException
	{
		ArrayList<TypeDescriptor> list = new ArrayList<TypeDescriptor>();
		
		list.add(new TypeDescriptor(DataType.BOOLEAN, "Boolean"));
		list.add(new TypeDescriptor(DataType.BOOLEAN_ARR, new TypeDescriptor(DataType.BOOLEAN, "Boolean"), null));
		list.add(new TypeDescriptor(DataType.BOOLEAN_2D_ARR, new TypeDescriptor(DataType.BOOLEAN, "Boolean"), null));
		list.add(new TypeDescriptor(DataType.BYTE, "Byte"));
		list.add(new TypeDescriptor(DataType.BYTE_ARR, new TypeDescriptor(DataType.BYTE, "Byte"), null));
		list.add(new TypeDescriptor(DataType.BYTE_2D_ARR, new TypeDescriptor(DataType.BYTE, "Byte"), null));
		list.add(new TypeDescriptor(DataType.SHORT, "Short"));
		list.add(new TypeDescriptor(DataType.SHORT_ARR, new TypeDescriptor(DataType.SHORT, "Short"), null));
		list.add(new TypeDescriptor(DataType.SHORT_2D_ARR, new TypeDescriptor(DataType.SHORT, "Short"), null));
		list.add(new TypeDescriptor(DataType.INT, "Int"));
		list.add(new TypeDescriptor(DataType.INT_ARR, new TypeDescriptor(DataType.INT, "Int"), null));
		list.add(new TypeDescriptor(DataType.INT_2D_ARR, new TypeDescriptor(DataType.INT, "Int"), null));
		list.add(new TypeDescriptor(DataType.LONG, "Long"));
		list.add(new TypeDescriptor(DataType.LONG_ARR, new TypeDescriptor(DataType.LONG, "Long"), null));
		list.add(new TypeDescriptor(DataType.LONG_2D_ARR, new TypeDescriptor(DataType.LONG, "Long"), null));
		list.add(new TypeDescriptor(DataType.FLOAT, "Float"));
		list.add(new TypeDescriptor(DataType.FLOAT_ARR, new TypeDescriptor(DataType.FLOAT, "Float"), null));
		list.add(new TypeDescriptor(DataType.FLOAT_2D_ARR, new TypeDescriptor(DataType.FLOAT, "Float"), null));
		list.add(new TypeDescriptor(DataType.DOUBLE, "Double"));
		list.add(new TypeDescriptor(DataType.DOUBLE_ARR, new TypeDescriptor(DataType.DOUBLE, "Double"), null));
		list.add(new TypeDescriptor(DataType.DOUBLE_2D_ARR, new TypeDescriptor(DataType.DOUBLE, "Double"), null));
		list.add(new TypeDescriptor(DataType.STRING, "String"));
		list.add(new TypeDescriptor(DataType.STRING_ARR, new TypeDescriptor(DataType.STRING, "String"), null));
		list.add(new TypeDescriptor(DataType.STRING_2D_ARR, new TypeDescriptor(DataType.STRING, "String"), null));

		list.add(new TypeDescriptor(DataType.U8, "U8"));
		list.add(new TypeDescriptor(DataType.U16, "U16"));
		list.add(new TypeDescriptor(DataType.U32, "U32"));


		ArrayList<String> items = new ArrayList<String>();
		items.add("one");
		items.add("two");
		items.add("thre");
		list.add(TypeDescriptorFactory.createEnumTypeDescriptor(DataType.ENUM8, items, null));
		list.add(TypeDescriptorFactory.createEnumTypeDescriptor(DataType.ENUM16, items, null));

		items = new ArrayList<String>();
		items.add("");
		list.add(TypeDescriptorFactory.createEnumTypeDescriptor(DataType.ENUM32, items, null));

		//cluster
		ArrayList<TypeDescriptor> clustreList = new ArrayList<TypeDescriptor>();
		clustreList.addAll(list);
		list.add(new TypeDescriptor(clustreList, null));
		//cluster_arr
		list.add(new TypeDescriptor(DataType.CLUSTER_ARR, new TypeDescriptor(clustreList, null), null));

		for (int i=0; i<list.size(); i++)
		{
			TypeDescriptor typeDescriptor = list.get(i);
			byte[] data = TypeDescriptorEncoder.encodeTypeDescriptor(typeDescriptor);
			TypeDescriptor typeDescriptorDecoded = TypeDescriptorDecoder.decodeTypeDescriptor(data);

			assertEquals(typeDescriptor.getType(), typeDescriptorDecoded.getType());

			if (typeDescriptor.getArrayElementTypeDescriptor()!=null)
			{
				TypeDescriptor elementDescriptor = typeDescriptor.getArrayElementTypeDescriptor();
				TypeDescriptor elementDescriptorDecoded = typeDescriptor.getArrayElementTypeDescriptor();
				assertEquals(elementDescriptor.getType(), elementDescriptorDecoded.getType());
				assertEquals(elementDescriptor.getFieldNameDecoded(), elementDescriptorDecoded.getFieldNameDecoded());
			}

			if (typeDescriptor.getClusterElementsTypeDescriptors()!=null)
			{
				assertEquals(typeDescriptor.getClusterElementsTypeDescriptors().size(),
						typeDescriptorDecoded.getClusterElementsTypeDescriptors().size());
				int size = typeDescriptor.getClusterElementsTypeDescriptors().size();

				for (int j=0; j<size; j++)
				{
					TypeDescriptor source=typeDescriptor.getClusterElementsTypeDescriptors().get(j);
					TypeDescriptor read=typeDescriptorDecoded.getClusterElementsTypeDescriptors().get(j);
					assertEquals(source.getType(), read.getType());
					assertEquals(source.getFieldNameDecoded(), read.getFieldNameDecoded());
				}

			}

			if (typeDescriptor.getEnumItems()!=null)
			{
				assertEquals(typeDescriptor.getEnumItems().size(), typeDescriptorDecoded.getEnumItems().size());
				for (int j=0; j< typeDescriptor.getEnumItems().size(); j++)
				{
					assertEquals(typeDescriptor.getEnumItems().get(j), typeDescriptorDecoded.getEnumItems().get(j));
				}

			}
		}
	}
}
