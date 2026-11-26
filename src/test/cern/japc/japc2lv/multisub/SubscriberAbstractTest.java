package cern.japc.japc2lv.multisub;


import java.util.Iterator;
import java.util.Observable;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import cern.japc.core.AcquiredParameterValue;
import cern.japc.japc2lv.mode.Mode;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;
/**
 * 
 * @author vshaipov
 *
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class SubscriberAbstractTest {
	protected Subscription subscriber;
	protected String url = "subscriber abstract url";
	protected String selector = "some selector";
	protected int subId = 123;
	protected long notificationTime = System.currentTimeMillis();
	protected String clientMachineName = "subscriber abstract client machine name";
	protected String applicationName = "subscriber abstract app name";
	protected String userName = "subscriber abstract user name";
	protected ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
	protected String subInitTime = "abstract sub init time";
	protected Mode mode = Mode.UNKNOWN;
    private String connectionId = "125";
		
	@Mock protected AcquiredParameterValue apvMocked;
	
	protected SubscriptionPrototype createPrototype(){
		DataContainer dataTypeCluster = null;
		DataCluster dataTypeSimple = null;
		String dataInfo = "all";
		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, selector, mode , clientMachineName, subId, applicationName, 
				userName, subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);
		return subPrototype;
	}
	
	@BeforeEach
	public void setUp(){
		SubscriptionPrototype prototype = createPrototype();
		subscriber = new Subscription(prototype, dataToSend) {				
		};
	}
	
	@Test
	public void getSetSunInitTime(){
		subscriber.setSubInitTime(subInitTime);
		String actualInitTime = subscriber.getSubInitTime();
		Assertions.assertEquals(subInitTime, actualInitTime);
	}
	
	@Test
	public void updateTest(){
		Observable o = new Observable();
		subscriber.update(o, apvMocked);
		ConcurrentLinkedQueue<AcquiredParameterValue> actualDataToSend = subscriber.getDataToSend();
		Iterator<AcquiredParameterValue> expIter = dataToSend.iterator();
		Iterator<AcquiredParameterValue> actualIterator = actualDataToSend.iterator();
		
		while (expIter.hasNext()){
			AcquiredParameterValue expectedApv = expIter.next();
			AcquiredParameterValue actualApv = actualIterator.next();
			Assertions.assertEquals(expectedApv, actualApv);
		}
	}
	
	@Test
	public void updateIllegalArgumentExceptionTest(){
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			Observable o = new Observable();
			subscriber.update(o, o);
		});
	}
	
	@Test
	public void getDataToSendTest(){
		dataToSend.add(apvMocked);
		subscriber.setDataToSend(dataToSend);
		ConcurrentLinkedQueue<AcquiredParameterValue> actualDataToSend = subscriber.getDataToSend();
		Assertions.assertEquals(1, actualDataToSend.size());
		Iterator<AcquiredParameterValue> expIter = dataToSend.iterator();
		Iterator<AcquiredParameterValue> actIter = actualDataToSend.iterator();
		while (expIter.hasNext()){
			AcquiredParameterValue expectedApv = expIter.next();
			AcquiredParameterValue actualApv = actIter.next();
			Assertions.assertEquals(expectedApv, actualApv);
		}
	}
	
	@Test
	public void getSetAppNameTest(){
		subscriber.setApplicationName(applicationName);
		String actualAppName = subscriber.getApplicationName();
		Assertions.assertEquals(applicationName, actualAppName);
	}
	
	@Test
	public void getSetUserNameTest(){
		subscriber.setUserName(userName);
		String actualUserName = subscriber.getUserName();
		Assertions.assertEquals(userName, actualUserName);
	}
	
	@Test
	public void getSetgetClientMachineNameTest(){
		subscriber.setClientMachineName(clientMachineName);
		String actualClientMachineName = subscriber.getClientMachineName();
		Assertions.assertEquals(clientMachineName, actualClientMachineName);
	}
	
	@Test
	public void getNotificationTimeTest(){
		subscriber.setNotificationTime(notificationTime);
		long actualNotificationTime = subscriber.getNotificationTime();
		Assertions.assertEquals(notificationTime, actualNotificationTime);
	}
	
	@Test
	public void getSetSubIdTest(){
		subscriber.setSubId(subId);
		long actualSubId = subscriber.getSubId();
		Assertions.assertEquals(subId, actualSubId);
	}
	
	@Test
	public void getSetSubUrlTest(){
		subscriber.setUrl(url);
		String actualUrl = subscriber.getUrl();
		Assertions.assertEquals(url, actualUrl);
	}
}
