package cern.japc.japc2lv.multisub.rdasub;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.SubscriptionHandle;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.SubscriberPropertiesComparator;
import cern.japc.japc2lv.multisub.Subscription;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;

@RunWith(MockitoJUnitRunner.class)
public class RdaListenerTest {

	protected String selector = "rda abstract selector";
	protected Mode mode = Mode.UNKNOWN;
	protected RdaSubscription subscription;
	@Mock SubscriptionHandle shMocked;
	@Mock AcquiredParameterValue apvMocked;
	
    private String connectionId = "125";
	protected String url = "abstract url";
	protected int subId = 0;
	protected long notificationTime = 0;
	protected String clientMachineName = "abstract machine name";
	protected String applicationName = "abstract app name";
	protected String userName = "abstract user name";
	protected ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
	protected String subInitTime = "abstract init time";
	protected Subscription subscriber;	
	protected SubscriberPropertiesComparator comparator = new SubscriberPropertiesComparator();	
	
	protected RdaListener listener;
	@Mock private RdaSubscription rdaSubMocked;
	
	@Before
	public void setUp() throws Exception {
		subscriber = makeSubscriber();
		listener = getDataListener((RdaSubscription) subscriber);
	}

	@After
	public void tearDown() throws Exception {
		subscriber = null;
		listener = null;
	}
	
	public RdaListener getDataListener(RdaSubscription subscriber) {
		RdaListener rdaListener = new RdaListener(subscriber, comparator);
		return rdaListener;
	}

	public RdaSubscription makeSubscriber() {
		DataContainer dataTypeCluster = null;
		DataCluster dataTypeSimple = null;
		String dataInfo = "all";
		
		SubscriptionPrototype prototype = new SubscriptionPrototype(url, selector, mode, clientMachineName, subId, applicationName, 
					userName, subInitTime, dataTypeCluster, dataTypeSimple, dataInfo, false,connectionId);
		
		RdaSubscription rdaSubscriber = new RdaSubscription(prototype, dataToSend);
		return rdaSubscriber;
	}

	@Test
	public void checkBelongingToDataListenerNotRdaSubscraberCaseTest() {
		Subscription testSubscriber = makeSubscriber();
		assertTrue(listener.checkBelongingToDataListener(testSubscriber));
		testSubscriber.setUrl("fake url");
		assertFalse(listener.checkBelongingToDataListener(testSubscriber));
	}

	@Test
	public void toStringTest() {
		String actualStr = listener.toString();
		assertTrue(actualStr.contains(url));
		assertTrue(actualStr.contains(selector));
		assertTrue(actualStr.contains(userName));
	}
	
	@Test
	public void addObserverTest(){
		int observrsNumber = listener.countObservers();
		listener.addObserver(subscriber);
		int actualObservrsNumber = listener.countObservers();
		Assert.assertEquals(observrsNumber + 1, actualObservrsNumber);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void addObserverIllegalArgumentExceptiontTest(){
		Observer observer = new Observer() {
			@Override
			public void update(Observable o, Object arg) {
			}
		};
		listener.addObserver(observer);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void addObserverIllegalArgumentExceptiontTest_1(){
		when(rdaSubMocked.getUrl()).thenReturn(null);
		when(rdaSubMocked.getSelector()).thenReturn(null);
		when(rdaSubMocked.getMode()).thenReturn(null);
		listener.addObserver(rdaSubMocked);
	}

	@Test 
	public void deleteObserverTest(){
		int observrsNumber = listener.countObservers();
		Assert.assertEquals(0, observrsNumber);
		
		RdaSubscription rdaSub_2 = makeSubscriber();
		listener.addObserver(rdaSub_2);
		int actualObservrsNumber = listener.countObservers();
		Assert.assertEquals(1, actualObservrsNumber);
		
		RdaSubscription rdaSub_3 = makeSubscriber();
		listener.addObserver(rdaSub_3);

		actualObservrsNumber = listener.countObservers();
		Assert.assertEquals(2, actualObservrsNumber);
		
		listener.deleteObserver(rdaSub_2);
		actualObservrsNumber = listener.countObservers();
		Assert.assertEquals(1, actualObservrsNumber);
		
		listener.deleteObserver(rdaSub_3);
		actualObservrsNumber = listener.countObservers();
		Assert.assertEquals(0, actualObservrsNumber);
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void deleteObserverIllegalArgumentExceptiontTest(){
		Observer observer = new Observer() {
			@Override
			public void update(Observable o, Object arg) {
			}
		};
		listener.deleteObserver(observer);
	}
	
	@Test
	public void deleteObserver_deactivateRdaListener(){
		when(rdaSubMocked.getUrl()).thenReturn(null);
		when(rdaSubMocked.getSelector()).thenReturn(null);
		when(rdaSubMocked.getMode()).thenReturn(null);
		listener.deleteObserver(rdaSubMocked);
		int actualObservrsNumber = listener.countObservers();
		Assert.assertEquals(0, actualObservrsNumber);
	}
}
