package cern.rade.japc2lvcoding;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cern.japc.value.MapParameterValue;
import cern.japc.core.ParameterException;
import cern.japc.value.SimpleParameterValue;
import cern.japc.core.factory.MapParameterValueFactory;
import cern.japc.core.factory.SimpleParameterValueFactory;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;

public class AcquiredParameterObtainerTest {

	private AcquiredParameterObtainer acqParameterObtainer = new AcquiredParameterObtainer();
	
	@BeforeEach
	public void setUp() throws Exception {
	}

	@Test
	public void testExtractSimpleParameterValue() throws IOException, ParameterException {
		DataContainer dataContainer = new DataContainer(ContainerType.ARRAY);
		
		int[][] int2DArr = {{3,4,6},{78,45,24}};
		int[] flat = {3,4,6,78,45,24};
		
		dataContainer.writeInt2DArr("data", int2DArr);
		
		DataCluster dataCluster = dataContainer.getByName("data");
				
	//	ArrayList<String> fieldNameList = new ArrayList<String>();
	//	ArrayList<SimpleParameterValue> spvList = new ArrayList<SimpleParameterValue>();
		MapParameterValue mpV = MapParameterValueFactory.newMapParameterValue();
		
		SimpleParameterValue spv = SimpleParameterValueFactory.newSimpleParameterValue();
		acqParameterObtainer.extractParameterValue(dataCluster, mpV, spv, true, "");
		
		assertEquals(mpV.size(), 1);
		assertEquals(mpV.size(), 1);
		
		 spv = mpV.get("data");
		
		int[] encoded = spv.getInts();
		
		assertEquals(flat.length, encoded.length);
		for (int i = 0; i < flat.length; i++){
			assertEquals(encoded[i], flat[i]);
		}
	}

	@Test
	public void testExtractSimpleParameterValues() throws IOException, ParameterException {
		DataContainer dataContainer = new DataContainer(ContainerType.CLUSTER);
		dataContainer.writeBoolean("boolean", true);
		dataContainer.writeInt("Int", 3754);
		dataContainer.writeLong("Long", 837468726l);
		ArrayList<String> fieldNameList = new ArrayList<String>();
		ArrayList<SimpleParameterValue> spvList = new ArrayList<SimpleParameterValue>();
		//acqParameterObtainer.extractParameterValues(dataContainer, fieldNameList, spvList, true,  "");
		
	//	assertEquals(fieldNameList.size(), 3);
	//	assertEquals(spvList.size(), 3);
	}
}
