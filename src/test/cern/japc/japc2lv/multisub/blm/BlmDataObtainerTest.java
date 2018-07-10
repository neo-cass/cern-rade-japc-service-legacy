package cern.japc.japc2lv.multisub.blm;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.doReturn;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import cern.lhc.concentration.blm.transform.MessageValue;
import cern.lhc.concentration.blm.transform.MonitorData;


@RunWith(MockitoJUnitRunner.class)
public class BlmDataObtainerTest {
	
	@Mock private MessageValue messageValueMocked;
	@Mock private MonitorData monitorData;
	
	private String fakeExpertName = "some fake expert";

		
	@Before
	public void setUp() throws Exception {
		MonitorData[] monitorDatArrr = new MonitorData[1];		
		monitorDatArrr[0] = monitorData;
		double[] someDoubles = {1,4,6,7,89,789,345,2,23,5,563,234};		
		doReturn(someDoubles).when(monitorData).getLosses();
		doReturn(someDoubles).when(monitorData).getThresholds();
		doReturn(fakeExpertName).when(monitorData).getExpertName();
		doReturn(monitorDatArrr).when(messageValueMocked).getActualMonitorsDcumOrdered();		
	}
	
	@Test
	public void testGetCompleteLoss() {
		MonitorData[] monitorsDcumOrdered = messageValueMocked.getActualMonitorsDcumOrdered();
		double[] completeLoss = BlmDataObtainer.getCompleteLoss(messageValueMocked, BlmIntegrationTime.MS_10);
		assertEquals(monitorsDcumOrdered.length, completeLoss.length);
	}

	@Test
	public void testGetExpertNames() {
		String[] expertNames = BlmDataObtainer.getExpertNames(messageValueMocked);
		assertEquals(expertNames.length, 1);
		assertEquals(expertNames[0], fakeExpertName);
	}


	@Test
	public void testGetTreshold() {
		MonitorData[] monitorsDcumOrdered = messageValueMocked.getActualMonitorsDcumOrdered();
		double[] treshold = BlmDataObtainer.getTreshold(messageValueMocked, BlmIntegrationTime.MS_10);
		assertEquals(monitorsDcumOrdered.length, treshold.length);
	}
}
