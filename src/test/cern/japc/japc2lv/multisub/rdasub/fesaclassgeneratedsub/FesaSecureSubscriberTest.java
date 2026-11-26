//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import java.util.concurrent.ConcurrentLinkedQueue;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.SubscriptionPrototype;
//import cern.rade.datacoding.DataCluster;
//import cern.rade.datacoding.DataContainer;
//
//public class FesaSecureSubscriberTest {
//	
//	protected String url = "subscriber abstract url";
//	protected int subId = 123;
//	protected long notificationTime = System.currentTimeMillis();
//	protected String clientMachineName = "subscriber abstract client machine name";
//	protected String applicationName = "subscriber abstract app name";
//	protected String userName = "subscriber abstract user name";
//	protected ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//	protected String subInitTime = "abstract sub init time";
//	
//	protected String login = "fesa secure subscriber test";
//	protected String password = "fesa secure subscriber password";
//	protected int requiredTokenId = 123123;
//    private String connectionId = "125";
//	protected FesaSecureSubscription fesaSecureSubscriber; 
//
//	public FesaSecureSubscription makeSubscriber() {
//		DataContainer dataTypeCluster = null;
//		DataCluster dataTypeSimple = null;
//		String dataInfo = "all";
//		
//		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, "", Mode.RDA_SUB_PUSH , clientMachineName, subId, applicationName,
//				userName, subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);
//		
//		return new FesaSecureSubscription(subPrototype, dataToSend, "Some filter", "Some filter value", password, 0);			
//	}
//
//	@BeforeEach
//	public void setUp() throws Exception {
//		url = FesaUrl.TEST.getUrl();
//		fesaSecureSubscriber = makeSubscriber();
//	}
//
//	@AfterEach
//	public void tearDown() throws Exception {
//		fesaSecureSubscriber = null;
//	}	
//	
//	@Test
//	public void getSetLoginTest(){
//		fesaSecureSubscriber.setUserName(login);
//		String actualLogin = fesaSecureSubscriber.getUserName();
//		Assertions.assertNotNull(actualLogin);
//		Assertions.assertEquals(login, actualLogin);
//	}
//	
//	@Test
//	public void getSetPasswordTest(){
//		fesaSecureSubscriber.setPassword(password);
//		String actualPassword = fesaSecureSubscriber.getPassword();
//		Assertions.assertNotNull(actualPassword);
//		Assertions.assertEquals(password, actualPassword);
//	}
//	
//	@Test
//	public void getSetRequiredTokenIdTest(){
//		fesaSecureSubscriber.setRequiredTokenId(requiredTokenId);
//		long actualRequiredTokenId = fesaSecureSubscriber.getRequiredTokenId();
//		Assertions.assertEquals(true, actualRequiredTokenId > 0);
//		Assertions.assertEquals(requiredTokenId, actualRequiredTokenId);
//	}
//}
