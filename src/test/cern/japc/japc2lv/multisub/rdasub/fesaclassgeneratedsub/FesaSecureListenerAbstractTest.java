//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//import java.util.Observable;
//import java.util.Observer;
//import java.util.concurrent.ConcurrentLinkedQueue;
//
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
////import org.mockito.Mock;
//import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
//
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.core.ParameterException;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.DataListenerAbstract;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparator;
//import cern.japc.japc2lv.multisub.SubscriptionPrototype;
//import cern.rade.datacoding.DataCluster;
//import cern.rade.datacoding.DataContainer;
//
//@RunWith(MockitoJUnitRunner.class)
//public class FesaSecureListenerAbstractTest {
//	protected String login = "fesa secure listener login";
//	protected String password = "fesa secure listener password";
//	protected String fieldName = "fesa listener field name";
//	protected String filterName = "fesa listener filter name";
//	protected String filterStrValue = "fesa listener filter value in type of String";
//	protected String propertyName = "fesa subscriber property name";
//	protected String deviceName = "fesa subscriber device name";
//    private String connectionId = "125";
//    
//	protected String url = "fesadevice/fesapropert#fesafield";
//	protected int subId = 123;
//	protected long notificationTime = System.currentTimeMillis();
//	protected String clientMachineName = "subscriber abstract client machine name";
//	protected String applicationName = "subscriber abstract app name";
//	protected String userName = "subscriber abstract user name";	
//
//	protected int requiredTokenId = 78548997;
//	
//	@Mock protected FesaSecureSubscription fesaSecureSubscriberMocked;
//	
//	protected FesaSecureListenerAbstract fesaSecureListenerAbstract;
//
//	public FesaSecureSubscription makeSubscriber() {
//		ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//		DataContainer dataTypeCluster = null;
//		DataCluster dataTypeSimple = null;
//		String dataInfo = "all";
//		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, "", Mode.RDA_SUB_PUSH , clientMachineName, subId, applicationName,
//				userName, "21:21312:123" , dataTypeCluster , dataTypeSimple, dataInfo, true, connectionId);
//		
//		return new FesaSecureSubscription(subPrototype, dataToSend, filterName, filterStrValue, password, 0);			
//	}
//
//	public FesaSecureListenerAbstract getDataListener(FesaSecureSubscription subscriber) {
//		SubscriberPropertiesComparable comparator = new SubscriberPropertiesComparator();
//		FesaSecureListenerAbstract fesaSecureListener = new FesaSecureListenerAbstract(subscriber, comparator ) {
//			@Override
//			public void diactivate()  {
//			}
//			@Override
//			public void activate() throws ParameterException {
//			}
//		};
//		return fesaSecureListener;
//	}
//	
//	@BeforeEach
//	public void setUp() throws Exception {		
//		FesaSecureSubscription subscriber = makeSubscriber();
//		fesaSecureListenerAbstract = getDataListener(subscriber);
//	}		
//
//	@Test
//	public void getSetLoginTest() {
//		fesaSecureListenerAbstract.setLogin(login);
//		String actualLogin = fesaSecureListenerAbstract.getLogin();
//		Assertions.assertNotNull(actualLogin);
//		Assertions.assertEquals(login, actualLogin);
//	}
//
//	@Test
//	public void getSetPasswordTest() {
//		fesaSecureListenerAbstract.setPassword(password);
//		String actualPassword = fesaSecureListenerAbstract.getPassword();
//		Assertions.assertNotNull(actualPassword);
//		Assertions.assertEquals(password, actualPassword);
//	}
//
//	@Test
//	public void getSetRequiredTokenIdTest() {
//		fesaSecureListenerAbstract.setRequiredTokenId(requiredTokenId);
//		long actualRequiredTokenId = fesaSecureListenerAbstract
//				.getRequiredTokenId();
//		Assertions.assertEquals(true, actualRequiredTokenId > 0);
//		Assertions.assertEquals(requiredTokenId, actualRequiredTokenId);
//	}
//
//	@Test
//	public void addObserverTest() {
//		int observrsNumber = fesaSecureListenerAbstract.countObservers();
//		FesaSecureSubscription subscriber = makeSubscriber();
//		fesaSecureListenerAbstract.addObserver(subscriber);
//		int actualObservrsNumber = fesaSecureListenerAbstract.countObservers();
//		Assertions.assertEquals(observrsNumber + 1, actualObservrsNumber);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void addObserverIllegalArgumentExceptiontTest() {
//		Observer observer = new Observer() {
//			@Override
//			public void update(Observable o, Object arg) {
//			}
//		};
//		fesaSecureListenerAbstract.addObserver(observer);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void addObserverIllegalArgumentExceptiontTest_1() {
//		when(fesaSecureSubscriberMocked.getUserName()).thenReturn(null);
//		when(fesaSecureSubscriberMocked.getPassword()).thenReturn(null);
//		when(fesaSecureSubscriberMocked.getRequiredTokenId()).thenReturn(-45345);
//		fesaSecureListenerAbstract.addObserver(fesaSecureSubscriberMocked);
//	}
//
//	@Test
//	public void deleteObserverTest() {
//		FesaSecureSubscription fesaSecSub2 = makeSubscriber();
//		DataListenerAbstract fesaListener = getDataListener(fesaSecSub2);
//		int observrsNumber = fesaListener.countObservers();
//		Assertions.assertEquals(0, observrsNumber);
//
//		fesaListener.addObserver(fesaSecSub2);
//		int actualObservrsNumber = fesaListener.countObservers();
//		Assertions.assertEquals(1, actualObservrsNumber);
//
//		FesaSecureSubscription fesaSecSub3 = makeSubscriber();
//		fesaListener.addObserver(fesaSecSub3);
//
//		actualObservrsNumber = fesaListener.countObservers();
//		Assertions.assertEquals(2, actualObservrsNumber);
//
//		fesaListener.deleteObserver(fesaSecSub2);
//		actualObservrsNumber = fesaListener.countObservers();
//		Assertions.assertEquals(1, actualObservrsNumber);
//
//		fesaListener.deleteObserver(fesaSecSub3);
//		actualObservrsNumber = fesaListener.countObservers();
//		Assertions.assertEquals(0, actualObservrsNumber);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void deleteObserverIllegalArgumentExceptiontTest() {
//		Observer observer = new Observer() {
//			@Override
//			public void update(Observable o, Object arg) {
//			}
//		};
//		fesaSecureListenerAbstract.deleteObserver(observer);
//	}
//
//	@Test
//	public void checkBelongingToDataListenerNotFesaSubscraberCaseTest() {
//		FesaSecureSubscription fesaSub = makeSubscriber();		
//		assertTrue(fesaSecureListenerAbstract.checkBelongingToDataListener(fesaSub));
//		
//		fesaSub.setUrl("fake url");
//		assertFalse(fesaSecureListenerAbstract.checkBelongingToDataListener(fesaSub));
//	}
//}
