package cern.rade.japc2lvcoding;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.runners.MockitoJUnitRunner;


import cern.japc.core.AcquiredParameterValue;
import cern.japc.value.SimpleParameterValue;
import cern.japc.value.ValueType;
import cern.rade.datacoding.DataType;
import static org.mockito.Mockito.*;


@RunWith (MockitoJUnitRunner.class)
public class AcquiredParameterParcerTest {

	@Mock private SimpleParameterValue mockedSimpleParamValue;
	@Mock private AcquiredParameterValue mockedParameterValue;
	
	private AcquiredParameterParcer acqParameterParcer = new AcquiredParameterParcer();
	
	
	@Before
	public void setUp() throws Exception {
		MockitoAnnotations.initMocks(AcquiredParameterParcer.class);
	}

	@Test
	public void testGetFieldData() {
		Boolean value = new Boolean(true);
		when(mockedSimpleParamValue.getValueType()).thenReturn(ValueType.BOOLEAN);
		when(mockedSimpleParamValue.getBoolean()).thenReturn(value);
		
		String fieldName = "Some name";
		
		JAPCAcqParameterField fieldData = acqParameterParcer.getFieldData(mockedSimpleParamValue, fieldName);
		
		assertEquals(fieldData.getFieldName(), fieldName);
		assertEquals(fieldData.getFieldType(), DataType.BOOLEAN);
		assertEquals(((Boolean)fieldData.getValue()).booleanValue(), true);
		
		String[] strValue = {"one", "two", "three", "four", "five", "six"};
		when(mockedSimpleParamValue.getValueType()).thenReturn(ValueType.STRING_ARRAY_2D);
		when(mockedSimpleParamValue.getStrings()).thenReturn(strValue);
		when(mockedSimpleParamValue.getColumnCount()).thenReturn(3);
		when(mockedSimpleParamValue.getRowCount()).thenReturn(2);
		fieldData = acqParameterParcer.getFieldData(mockedSimpleParamValue, fieldName);
		String[][] returned = (String[][]) fieldData.getValue();
		
		assertEquals(returned.length, 2);
		assertEquals(returned[0].length, 3);
		assertEquals(returned[1][2], strValue[5]);
	}

	@Test
	public void getMainInfo() {
		String paramaterName = "some parameter";
		when(mockedParameterValue.getParameterName()).thenReturn(paramaterName);
		when(mockedParameterValue.getHeader()).thenReturn(null);
		when(mockedParameterValue.getStatus()).thenReturn(null);
		when(mockedParameterValue.getValue()).thenReturn(null);
		when(mockedParameterValue.getDescriptor()).thenReturn(null);
		
		JAPCMainInfo mainInfo = acqParameterParcer.getMainInfo(mockedParameterValue, false);
		JAPCMainInfo defaultValues = new JAPCMainInfo();
		
		assertEquals(mainInfo.getParameterName(), paramaterName);
		assertEquals(mainInfo.getStatus(), defaultValues.getStatus());
		assertEquals(mainInfo.getType(), defaultValues.getType());
		assertEquals(mainInfo.getDescriptor(), defaultValues.getDescriptor());
		assertEquals(mainInfo.getSelector(), defaultValues.getSelector());
	}
}
