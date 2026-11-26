package cern.japc.japc2lv.multisub.rdasub;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import cern.japc.japc2lv.multisub.Subscription;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;

@ExtendWith(MockitoExtension.class)

@MockitoSettings(strictness = Strictness.LENIENT)
public class RdaSecureListenerTest extends RdaListenerTest {

	private String password = "rda secure listener password";
	private int requiredTokenId = 1212;
    private String connectionId = "125";
	
	@Mock private RdaSecureSubscription rdaSecureSubMocked; 

	@BeforeEach
	public void setUp() throws Exception {
		subscriber =  makeSubscriber();
		listener = getDataListener((RdaSecureSubscription)subscriber);
	}

	@AfterEach
	public void tearDown() throws Exception {
		subscriber = null;
		listener = null;
	}

	@Override
	public RdaListener getDataListener(RdaSubscription subscriber) {
		RdaSecureListener rdaListener = new RdaSecureListener((RdaSecureSubscription)subscriber, comparator);
		return rdaListener;
	}

	@Override
	public RdaSubscription makeSubscriber() {
		DataContainer dataTypeCluster = null;
		DataCluster dataTypeSimple = null;
		String dataInfo = "all";
		
		SubscriptionPrototype prototype = new SubscriptionPrototype(url, selector, mode, clientMachineName, subId, applicationName, 
					userName, subInitTime, dataTypeCluster, dataTypeSimple, dataInfo, false, connectionId);
		
		RdaSecureSubscription rdaSubscriber = new RdaSecureSubscription(prototype, dataToSend, password, requiredTokenId);
		return rdaSubscriber;
	}


	@Test
	public void checkBelongingToDataListenerNotRdaSubscraberCaseTest() {
		Subscription testSubscriber = makeSubscriber(); 
		assertTrue(listener.checkBelongingToDataListener(testSubscriber));
		testSubscriber.setUrl("bla-bla");
		assertFalse(listener.checkBelongingToDataListener(testSubscriber));
	}

	@Test
	public void addObserverTest() {
		int observrsNumber = listener.countObservers();
		listener.addObserver(subscriber);
		int actualObservrsNumber = listener.countObservers();
		Assertions.assertEquals(observrsNumber + 1, actualObservrsNumber);
	}
	
	
	@Override
	public void addObserverIllegalArgumentExceptiontTest_1() {
		when(rdaSecureSubMocked.getUserName()).thenReturn(null);
		when(rdaSecureSubMocked.getPassword()).thenReturn(null);
		when(rdaSecureSubMocked.getRequiredTokenId()).thenReturn(0);;
		listener.addObserver(rdaSecureSubMocked);
	}

	@Test 
	public void deleteObserverTest(){
		int observrsNumber = listener.countObservers();
		Assertions.assertEquals(0, observrsNumber);
		
		Subscription sub1 = makeSubscriber();
		listener.addObserver(sub1);
		int actualObservrsNumber = listener.countObservers();
		Assertions.assertEquals(1, actualObservrsNumber);
		
		Subscription sub2 = makeSubscriber();
		listener.addObserver(sub2);

		actualObservrsNumber = listener.countObservers();
		Assertions.assertEquals(2, actualObservrsNumber);
		
		listener.deleteObserver(sub1);
		actualObservrsNumber = listener.countObservers();
		Assertions.assertEquals(1, actualObservrsNumber);
		
		listener.deleteObserver(sub2);
		actualObservrsNumber = listener.countObservers();
		Assertions.assertEquals(0, actualObservrsNumber);
	}

	@Override
	public void deleteObserver_deactivateRdaListener() {
		when(rdaSecureSubMocked.getUserName()).thenReturn(null);
		when(rdaSecureSubMocked.getPassword()).thenReturn(null);
		when(rdaSecureSubMocked.getRequiredTokenId()).thenReturn(0);
		listener.deleteObserver(rdaSecureSubMocked);
		int actualObservrsNumber = listener.countObservers();
		Assertions.assertEquals(0, actualObservrsNumber);
	}
	
	@Test
	public void getSetPasswordTest(){
		RdaSecureListener rdaSecureListener = (RdaSecureListener) listener;
		rdaSecureListener.setPassword(password);
		String actualPassword = rdaSecureListener.getPassword();
		Assertions.assertEquals(password, actualPassword);
	}
	
	@Test
	public void getSetRequiredTokenIdTest(){
		RdaSecureListener rdaSecureListener = (RdaSecureListener) listener;
		rdaSecureListener.setRequiredTokenId(requiredTokenId);
		long actualRequiredTokenId = rdaSecureListener.getRequiredTokenId();
		Assertions.assertEquals(requiredTokenId, actualRequiredTokenId);
	}
}
