//package cern.japc.japc2lv.multisub;
//
//import java.util.concurrent.ConcurrentLinkedQueue;
//
//import org.junit.jupiter.api.Assertions;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
////import org.mockito.MockitoAnnotations;
//import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
//
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.core.ParameterException;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.blm.BlmIntegrationTime;
//import cern.japc.japc2lv.multisub.blm.BlmSubscription;
//import cern.japc.japc2lv.multisub.rdasub.RdaSecureSubscription;
//import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaListenerFactory;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaUrl;
//import cern.rade.datacoding.DataCluster;
//import cern.rade.datacoding.DataContainer;
//
//@RunWith(MockitoJUnitRunner.class)
//public class DataListenerFactoryTest{
//	private static DataListenerFactory dataListenerFactory = new DataListenerFactory();
//	private String url = "device/property#field";
//	private String selector = "selector";
//	private Mode mode = Mode.UNKNOWN;
//	private int subId = 1;
//	private String clientMachineName = "clientMachneName";
//	private String applicationName = "appName";
//	private String userName = "userName";
//	private ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//	private String subInitTime = String.valueOf(System.currentTimeMillis());
//	private int requiredTokenId = 846287;
//	private SubscriptionPrototype prototype;
//	private String connectionId = "-1";
//
//	private SubscriptionPrototype createPrototype(){
//		DataContainer dataTypeCluster = null;
//		DataCluster dataTypeSimple = null;
//		String dataInfo = "all";
//		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, selector, mode , clientMachineName, subId, applicationName, 
//				userName, subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);
//		return subPrototype;
//	}
//
//	@BeforeEach
//	public void setUpBeforeClass() throws Exception {
//		MockitoAnnotations.openMocks(DataListenerFactory.class);
//		SubscriberPropertiesComparator propertiesComparator = new SubscriberPropertiesComparator();
//		FesaListenerFactory fesaListenerFactory = new FesaListenerFactory();
//		dataListenerFactory.setPropertiesComparator(propertiesComparator);
//		dataListenerFactory.setFesaListenerFactory(fesaListenerFactory);
//		prototype = createPrototype();
//	}
//
//	@AfterEach
//	public void tearDownAfterClass() throws Exception {
//	}
//
//	@BeforeEach
//	public void setUp() throws Exception {
//	}
//
//	@AfterEach
//	public void tearDown() throws Exception {
//	}
//
//	@Test
//	public void JapcListenerTest() throws ParameterException {
//		Subscription japcSubscriber = new RdaSubscription(prototype, dataToSend);
//
//		DataListenerAbstract dataListener = dataListenerFactory
//				.getDataListener(japcSubscriber);
//		boolean belongingToDataListener = dataListener
//				.checkBelongingToDataListener(japcSubscriber);
//		Assertions.assertEquals(true, belongingToDataListener);
//	}
//
//	@Test
//	public void JapcSecureListenerTest() throws ParameterException {
//		Subscription subscriber = new RdaSecureSubscription (prototype, dataToSend, userName, requiredTokenId);
//
//		DataListenerAbstract dataListener = dataListenerFactory
//				.getDataListener(subscriber);
//		boolean belongingToDataListener = dataListener
//				.checkBelongingToDataListener(subscriber);
//		Assertions.assertEquals(true, belongingToDataListener);
//	}
//
//	@Test
//	public void JapcSecureFesaListenerTest() throws ParameterException {
///*		url = FesaUrl.TEST.getUrl();
//		Subscription subscriber = new FesaSecureSubscription(createPrototype(),	dataToSend, 
//				"filterName", "filterStrValue", "password", 567);
//
//		DataListenerAbstract dataListener = dataListenerFactory
//				.getDataListener(subscriber);
//		boolean belongingToDataListener = dataListener
//				.checkBelongingToDataListener(subscriber);
//		Assertions.assertEquals(true, belongingToDataListener);
//*/
//	}
//
//	@Test
//	public void JapcBlmListenerTest() throws ParameterException {
//		selector = BlmIntegrationTime.MS_10.name(); 
//		Subscription subscriber = new BlmSubscription(createPrototype(), dataToSend);
//
//		DataListenerAbstract dataListener = dataListenerFactory
//				.getDataListener(subscriber);
//		boolean belongingToDataListener = dataListener
//				.checkBelongingToDataListener(subscriber);
//		Assertions.assertEquals(true, belongingToDataListener);
//	}
//
//	@Test
//	public void JapcDipListenerTest() throws ParameterException {
//		//TODO move to dip
///*		SubscriberAbstract subscriber = new DipSubscriber(url, subId,
//				clientMachineName, applicationName, userName, dataToSend,
//				subInitTime);
//
//		DataListenerAbstract dataListener = dataListenerFactory
//				.getDataListener(subscriber);
//		boolean belongingToDataListener = dataListener
//				.checkBelongingToDataListener(subscriber);
//		Assertions.assertEquals(true, belongingToDataListener);*/
//	}
//
//	@Test(expected = IllegalArgumentException.class)
//	public void getDataListenerIllegalArgumentExceptionTest()
//			throws ParameterException {
//		Subscription subscriberAbstract = new Subscription (createPrototype(), dataToSend) {
//		};
//		dataListenerFactory.getDataListener(subscriberAbstract);
//	}
//	
//}
