package cern.rade.datacoding;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DataClusterTest {

	@Test

	public void testDataCluster() {
		String fieldName = "SomeName";
		DataType fieldType = DataType.INT;
		byte[] data = {123, 12, 23};
		TypeDescriptor typeDescriptor = TypeDescriptorFactory.createSimpleTypeDescroptor(DataType.INT, fieldName);
		DataCluster dataCluster = new DataCluster(fieldName, typeDescriptor, data);
		assertEquals(fieldName, dataCluster.getFieldName());
		assertTrue(fieldType == dataCluster.getTypeDescriptor().getType());
		assertEquals(data, dataCluster.getData());
	}
}
