//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import java.util.concurrent.ConcurrentLinkedQueue;
//
//import org.junit.Assert;
//import org.junit.Test;
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.core.ParameterException;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparator;
//import cern.japc.japc2lv.multisub.SubscriptionPrototype;
//import cern.rade.datacoding.DataCluster;
//import cern.rade.datacoding.DataContainer;
//
//public class FesaListenerFactoryTest {
//	private FesaListenerFactory fesaListenerFactory = new FesaListenerFactory();
//	private SubscriberPropertiesComparator comparator = new SubscriberPropertiesComparator();
//
//	
//	private String expectedUrl = FesaUrl.TEST.getUrl();
//	private String expectedAppName = "dummy app name";
//	private String expectedUserName = "dummy user name";
//	private String expectedSelector = "dummy selector";
//	private Mode expectedMode = Mode.RDA_SUB_PULL;
//	private String expectedFilterName = "dummy filter name";
//	private String expectedFilterStrValue = "dummy filter string name";
//	private String expectedPassword = "dummy password";
//    private String connectionId = "125";
//
//	private FesaSecureSubscription makeFesaSub(){
//				
//		ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//		String subInitTime = "1:2:2";
//		DataContainer dataTypeCluster = null;
//		DataCluster dataTypeSimple = null;
//		String dataInfo = "all";
//		SubscriptionPrototype subPrototype = new SubscriptionPrototype(expectedUrl, expectedSelector, expectedMode , "127.0.0.0", 0, expectedAppName, 
//				expectedUserName, subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);
//		
//		return new FesaSecureSubscription(subPrototype, dataToSend, expectedFilterName, expectedFilterStrValue, expectedPassword, 0);			
//	}
//	
//	@Test
//	public void createFesaListenerTest() throws ParameterException {
//		
//		FesaSecureSubscription subscriber = makeFesaSub();
//		
//		FesaListenerAbstract fesaListener = fesaListenerFactory
//				.createFesaListener(subscriber, comparator);
///*		Assert.assertNotNull(fesaListener);
//		String actualUrl = fesaListener.getUrl();
//		Assert.assertEquals(expectedUrl, actualUrl);
//		String actualAppName = fesaListener.getAppName();
//		Assert.assertEquals(expectedAppName, actualAppName);
//		String actualFilterName = fesaListener.getFilterName();
//		Assert.assertEquals(expectedFilterName, actualFilterName);
//		String actualFilterStrValue = fesaListener.getFilterStrValue();
//		Assert.assertEquals(expectedFilterStrValue, actualFilterStrValue);
//		Mode actualMode = fesaListener.getMode();
//		Assert.assertEquals(expectedMode, actualMode);
//		SubscriberPropertiesComparable actualComparator = fesaListener.getPropertiesComparator();
//		Assert.assertEquals(comparator, actualComparator);
//		String actualSelector = fesaListener.getSelector();
//		Assert.assertEquals(expectedSelector, actualSelector);*/
//		
//		//subscriber.setUrl("dummy URL");
//		//fesaListener = fesaListenerFactory.createFesaListener(subscriber, comparator);
//		Assert.assertNull(fesaListener);
//	}
//}
