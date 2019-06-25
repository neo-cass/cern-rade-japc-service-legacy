//package cern.japc.japc2lv.multisub;
//
//import java.util.concurrent.ConcurrentLinkedQueue;
//
//import junit.framework.Assert;
//
//import org.junit.After;
//import org.junit.AfterClass;
//import org.junit.Before;
//import org.junit.BeforeClass;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.mockito.runners.MockitoJUnitRunner;
//import org.springframework.beans.factory.BeanFactory;
//import org.springframework.beans.factory.access.BeanFactoryLocator;
//import org.springframework.beans.factory.access.BeanFactoryReference;
//import org.springframework.beans.factory.access.SingletonBeanFactoryLocator;
//
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.blm.BlmIntegrationTime;
//import cern.japc.japc2lv.multisub.blm.BlmListener;
//import cern.japc.japc2lv.multisub.blm.BlmSubscription;
//import cern.japc.japc2lv.multisub.rdasub.RdaListener;
//import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
//
//@RunWith(MockitoJUnitRunner.class)
//public class ListenersManagerTest 
//{
//	private ListenersManager listenersManager;
//	@Mock
//	private DataListenerAbstract mokedDataListener;
//	private String url = "url";
//	private String selector = "selector";
//    private String connectionId = "125";
//    private Mode mode = Mode.UNKNOWN;
//	private int subId = 1;
//	private String clientMachineName = "clientMachneName";
//	private String applicationName = "appName";
//	private String userName = "userName";
//	private ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//	private String subInitTime = String.valueOf(System.currentTimeMillis());
//	private SubscriberPropertiesComparator propertiesComparator = new SubscriberPropertiesComparator();
//
//	@BeforeClass
//	public static void setUpBeforeClass() throws Exception
//	{
//		MockitoAnnotations.initMocks(ListenersManager.class);
//	}
//
//	@AfterClass
//	public static void tearDownAfterClass() throws Exception 
//	{
//	}
//
//	@Before
//	public void setUp() throws Exception {
//
//        BeanFactoryLocator bfl = SingletonBeanFactoryLocator.getInstance("cern/all-spring.xml");
//        BeanFactoryReference bfr = bfl.useBeanFactory("cern.myapp");
//        BeanFactory beanFactory = bfr.getFactory();
//        
//		listenersManager = (ListenersManager) beanFactory.getBean("listenersManagerBean");
//	}
//
//	@After
//	public void tearDown() throws Exception 
//	{
//	}
////
////	@Test
////	public void countListenersTest()
////	{
////		ConcurrentLinkedQueue<DataListenerAbstract> japcListeners = listenersManager.getJapcListeners();
////		
////		int beforeSize = japcListeners.size();
////		listenersManager.addListener(mokedDataListener);
////		int size = listenersManager.countListeners();
////		Assert.assertEquals(beforeSize+1, size);
////	}
////
////	@Test
////	public void removeListenerTest() 
////	{
////	    int beforeInsert = listenersManager.countListeners();
////		listenersManager.addListener(mokedDataListener);
////		int afterInsert = listenersManager.countListeners();
////		Assert.assertEquals(beforeInsert+1, afterInsert);
////
////		listenersManager.removeListener(mokedDataListener);
////		int afterSize = listenersManager.countListeners();
////		Assert.assertEquals(beforeInsert, afterSize);
////	}
////
////	@Test
////	public void findRdaListenerTest() 
////	{
////		SubscriptionPrototype subPrototype = new SubscriptionPrototype("test",
////				selector, mode, clientMachineName, subId, applicationName,
////				userName, subInitTime, null, null,
////				"all", true, connectionId);
////
////		RdaSubscription rdaSubscriber = new RdaSubscription(subPrototype, dataToSend);
////
////		RdaListener rdaListener = new RdaListener(rdaSubscriber,propertiesComparator);
////		rdaListener.addObserver(rdaSubscriber);
////		listenersManager.addListener(rdaListener);
////
////		RdaListener actualListner = (RdaListener) listenersManager.findListener(rdaSubscriber);
////	    Assert.assertEquals(rdaListener, actualListner);
////	}
////
////	@Test
////	public void findBlmListenerTest()
////	{
////		BlmIntegrationTime integrationTime = BlmIntegrationTime.MS_10;
////		
////		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url,	integrationTime.name(), 
////		        mode, clientMachineName, subId, applicationName, userName, subInitTime, null, null,
////				"all", true, connectionId);
////		
////		BlmSubscription blmSubscriber = new BlmSubscription(subPrototype, dataToSend);
////		BlmListener blmListener = new BlmListener(blmSubscriber,propertiesComparator);
////		blmListener.addObserver(blmSubscriber);
////		listenersManager.addListener(blmListener);
////
////		DataListenerAbstract actualListner = listenersManager.findListener(blmSubscriber);
////		Assert.assertEquals(blmListener, actualListner);
////	}
////
////	@Test
////	public void findListenerNullTest()
////	{
////		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url,	selector, mode, clientMachineName, 
////		        subId, applicationName,	userName, subInitTime, null, null,"all", true, connectionId);
////
////		RdaSubscription rdaSubscriber = new RdaSubscription(subPrototype, dataToSend);
////
////		subPrototype = new SubscriptionPrototype("some dummy url",selector, mode, clientMachineName, subId, 
////		        applicationName,userName, subInitTime, null, null,"all", true,connectionId);
////
////		RdaSubscription anotherSubscriber = new RdaSubscription(subPrototype, dataToSend);
////
////		listenersManager.findListener(anotherSubscriber);
////		RdaListener rdaListener = new RdaListener(rdaSubscriber,propertiesComparator);
////		listenersManager.addListener(rdaListener);
////
////		DataListenerAbstract actualListener = listenersManager.findListener(anotherSubscriber);
////		Assert.assertNull(actualListener);
////	}
//}
