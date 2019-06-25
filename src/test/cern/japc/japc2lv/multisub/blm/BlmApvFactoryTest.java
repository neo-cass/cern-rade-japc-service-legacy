//package cern.japc.japc2lv.multisub.blm;
//
//import static org.junit.Assert.*;
//import static org.mockito.Mockito.doReturn;
//
//import org.junit.Before;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.mockito.Mock;
//import org.mockito.runners.MockitoJUnitRunner;
//
//import cern.japc.core.AcquiredParameterValue;
//import cern.lhc.concentration.blm.transform.MessageValue;
//import cern.lhc.concentration.blm.transform.MonitorData;
//
//@RunWith(MockitoJUnitRunner.class)
//public class BlmApvFactoryTest {
//
//	@Mock private MessageValue messageValueMocked;
//	@Mock private MonitorData monitorData;
//	
//	private String fakeExpertName = "some fake expert";
//
//	@Before
//	public void setUp() throws Exception {
//		MonitorData[] monitorDatArrr = new MonitorData[1];		
//		monitorDatArrr[0] = monitorData;
//		double[] someDoubles = {1,4,6,7,89,789,345,2,23,5,563,234};	
//		long timeStamp = 5684576l;
//		
//		doReturn(someDoubles).when(monitorData).getLosses();
//		doReturn(someDoubles).when(monitorData).getThresholds();
//		doReturn(fakeExpertName).when(monitorData).getExpertName();
//		doReturn(monitorDatArrr).when(messageValueMocked).getActualMonitorsDcumOrdered();
//		doReturn(timeStamp).when(messageValueMocked).getTimestamp();
//	}
//	
//	@Test
//	public void testBuild() {
//		AcquiredParameterValue acquiredParameterValue = BlmApvFactory.build(BlmUrl.BLM_URL.getBlmUrl(), BlmIntegrationTime.MS_10, messageValueMocked);
//		assertNotNull(acquiredParameterValue);
//		acquiredParameterValue = BlmApvFactory.build(BlmUrl.LOSS_URL.getBlmUrl(), BlmIntegrationTime.MS_10, messageValueMocked);
//		assertNotNull(acquiredParameterValue);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void testBuildWithException(){
//		BlmApvFactory.build("fake url", BlmIntegrationTime.MS_10, messageValueMocked);
//	}
//}
