package cern.japc.japc2lv.multisub.blm;

import java.util.Iterator;
import java.util.Observable;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;
import cern.lhc.concentration.blm.transform.MessageValue;
import cern.lhc.concentration.blm.transform.MonitorData;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class BlmSubscriberTest {
	private BlmIntegrationTime integrationTime = BlmIntegrationTime.MS_10;
	private String blmUrl = BlmUrl.BLM_URL.getBlmUrl();
	BlmSubscription blmSubscriber;
	
	private String connectionId = "125";
	
	@Mock private MessageValue messageValueMocked;
	
	
	@Before
	public void setUp() throws Exception {
		ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
		Mode mode = Mode.RDA_SUB_PUSH;
		String subInitTime = "1:2:2";
		DataContainer dataTypeCluster = null;
		DataCluster dataTypeSimple = null;
		String dataInfo = "all";
		SubscriptionPrototype subPrototype = new SubscriptionPrototype(blmUrl, integrationTime.toString(), mode , "127.0.0.0", 0, "someApp", 
					"User", subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);
		blmSubscriber = new BlmSubscription(subPrototype , dataToSend);
	}

	@After
	public void tearDown() throws Exception {
		blmSubscriber = null;
	}
	
	@Test
	public void compareToTest() {
		Mode mode = Mode.RDA_SUB_PUSH;
		String subInitTime = "1:2:2";
		DataContainer dataTypeCluster = null;
		DataCluster dataTypeSimple = null;
		String dataInfo = "all";		
		SubscriptionPrototype subPrototype = new SubscriptionPrototype(blmUrl, integrationTime.toString(), mode , "127.0.0.0", 0, "someApp", 
				"User", subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);		
		
		int actualResult = blmSubscriber.compareTo(subPrototype);
		assertEquals(0, actualResult);
		
		String dummyUrl = "sub prototype dummy url";
		SubscriptionPrototype subPrototype1 = new SubscriptionPrototype(dummyUrl, integrationTime.toString(), mode , "127.0.0.0", 0, "someApp", 
				"User", subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);	
		
		actualResult = blmSubscriber.compareTo(subPrototype1);
		assertEquals(-1, actualResult);
	}
	
	@Test
	public void updateTest(){
		MonitorData[] monitorDatArrr = new MonitorData[1];
		MonitorData monitorData = new MonitorData("monitor name");
		monitorDatArrr[0] = monitorData;
		Observable o = new Observable();
		doReturn(monitorDatArrr).when(messageValueMocked).getActualMonitorsDcumOrdered();
		blmSubscriber.update(o, messageValueMocked);
		ConcurrentLinkedQueue<AcquiredParameterValue> actualDataToSend = blmSubscriber.getDataToSend();
		Iterator<AcquiredParameterValue> actualIterator = actualDataToSend.iterator();
		
		assertTrue(actualIterator.hasNext());
	}
	
	//TODO improve update method ant its test;
	@Test 
	public void updateIllegalArgumentExceptionTest(){
		Observable o = new Observable();
		blmSubscriber.update(o, o);
	}
	
	@Test
	public void getSetIntegrationTime(){
		blmSubscriber.setIntegrationTime(integrationTime);
		BlmIntegrationTime actualIntegrationTime = blmSubscriber.getIntegrationTime();
		assertNotNull(actualIntegrationTime);
		assertEquals(integrationTime, actualIntegrationTime);
	}
	
	@Test
	public void toStringTest(){
		String blmSubAsString = blmSubscriber.toString();
		assertTrue(blmSubAsString.contains(blmSubscriber.getUrl()));
		assertTrue(blmSubAsString.contains(blmSubscriber.getIntegrationTime().toString()));
	}
}
