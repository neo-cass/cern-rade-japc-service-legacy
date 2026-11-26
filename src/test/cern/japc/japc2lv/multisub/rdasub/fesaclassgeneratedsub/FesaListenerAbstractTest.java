//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
////import static org.mockito.Mockito.when;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//import java.util.Observable;
//import java.util.Observer;
//import java.util.concurrent.ConcurrentLinkedQueue;
//
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.core.ParameterException;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparator;
//import cern.japc.japc2lv.multisub.Subscription;
//import cern.japc.japc2lv.multisub.SubscriptionPrototype;
//import cern.rade.datacoding.DataCluster;
//import cern.rade.datacoding.DataContainer;
//
////@RunWith(MockitoJUnitRunner.class)
//public class FesaListenerAbstractTest {
//	protected String fieldName = "fesa listener field name";
//	protected String filterName = "fesa listener filter name";
//	protected String filterStrValue = "fesa listener filter value in type of String";
//	protected String propertyName = "fesa subscriber property name";
//	protected String deviceName = "fesa subscriber device name";
//	private FesaSubscription fesaSub;
//	private FesaListenerAbstract fesaListenerAbstract;
//	private String connectionId = "125";
//	// @Mock
//	// private FesaSubscriber fesaSubMocked;
//
//	private FesaSubscription makeFesaSub(){
//		ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//		Mode mode = Mode.RDA_SUB_PUSH;
//		String subInitTime = "1:2:2";
//		DataContainer dataTypeCluster = null;
//		DataCluster dataTypeSimple = null;
//		String dataInfo = "all";
//		SubscriptionPrototype subPrototype = new SubscriptionPrototype("fesadevice/fesapropert#fesafield", "", mode , "127.0.0.0", 0, "someApp", 
//					"User", subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true, connectionId);
//		
//		return new FesaSubscription(subPrototype, dataToSend, "", "");
//		
//	}
//	
//	@BeforeEach
//	public void setUp() throws Exception {
//		fesaSub = makeFesaSub();
//		
//		SubscriberPropertiesComparable comparator = new SubscriberPropertiesComparator();
//		fesaListenerAbstract = new FesaListenerAbstract(fesaSub, comparator) {
//			
//			@Override
//			public void diactivate()  {
//				// TODO Auto-generated method stub
//				
//			}
//			
//			@Override
//			public void activate() throws ParameterException {
//				// TODO Auto-generated method stub
//				
//			}
//			
//			@Override
//			public boolean checkBelongingToDataListener(Subscription subscriber) {
//				// TODO Auto-generated method stub
//				return false;
//			}
//		};
//		
//	}	
//	
//	
//	
//	@Test
//	public void getSetFieldNameTest() {
//		fesaListenerAbstract.setFieldName(fieldName);
//		String actualFieldName = fesaListenerAbstract.getFieldName();
//		Assertions.assertNotNull(actualFieldName);
//		Assertions.assertEquals(fieldName, actualFieldName);
//	}
//
//	@Test
//	public void getSetFilterNameTest() {
//		fesaListenerAbstract.setFilterName(filterName);
//		String actualFilterName = fesaListenerAbstract.getFilterName();
//		Assertions.assertNotNull(actualFilterName);
//		Assertions.assertEquals(actualFilterName, actualFilterName);
//	}
//
//	@Test
//	public void getSetFilterStrValueTest() {
//		fesaListenerAbstract.setFilterStrValue(filterStrValue);
//		String actualFilterStrValue = fesaListenerAbstract.getFilterStrValue();
//		Assertions.assertEquals(filterStrValue, actualFilterStrValue);
//	}
//
//	@Test
//	public void getSetPropertyNameTest() {
//		fesaListenerAbstract.setPropertyName(propertyName);
//		String actualPropertyName = fesaListenerAbstract.getPropertyName();
//		Assertions.assertNotNull(actualPropertyName);
//		Assertions.assertEquals(propertyName, actualPropertyName);
//	}
//
//	@Test
//	public void getSetDeviceNameTest() {
//		fesaListenerAbstract.setDeviceName(deviceName);
//		String actualDeviceName = fesaListenerAbstract.getDeviceName();
//		Assertions.assertNotNull(actualDeviceName);
//		Assertions.assertEquals(deviceName, actualDeviceName);
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void addObserverToFesaListenerAbstractIllegalArgumentExceptiontTest() {		
//		Subscription fesaSub1 = makeFesaSub();
//		fesaSub1.setUrl("fake url");
//		fesaListenerAbstract.addObserver(fesaSub1);
//	}
//	
//	@Test
//	public void addObserverToFesaListenerAbstractTest() {
//		int count = fesaListenerAbstract.countObservers();
//		Subscription fesaSub1 = makeFesaSub();
//		fesaListenerAbstract.addObserver(fesaSub1);
//		assertEquals(fesaListenerAbstract.countObservers(), count+1);
//	}
//	
//
//	@Test(expected = IllegalArgumentException.class)
//	public void addObserverToFesaListenerAbstractIllegalArgumentExceptiontTest_1() {
//		Observer observer = new Observer() {
//			@Override
//			public void update(Observable o, Object arg) {
//			}
//		};
//		fesaListenerAbstract.addObserver(observer);
//	}
//	
//	@Test (expected = IllegalArgumentException.class)
//	public void deleteObserverFromFesaListenerAbstractIllegalArgumentExceptionTest(){
//		Observer observer = new Observer() {
//			@Override
//			public void update(Observable o, Object arg) {
//			}
//		};
//		fesaListenerAbstract.deleteObserver(observer);
//	}
//}
