package cern.japc.japc2lv.multisub.rdasub;

import java.util.concurrent.ConcurrentLinkedQueue;

import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.ParameterException;
import cern.japc.core.SubscriptionHandle;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.SubscriberPropertiesComparator;
import cern.japc.japc2lv.multisub.Subscription;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;

@ExtendWith(MockitoExtension.class)

@MockitoSettings(strictness = Strictness.LENIENT)
public class RdaListenerAbstractTest {
	protected String selector = "rda abstract selector";
	protected Mode mode = Mode.UNKNOWN;
	protected RdaSubscription subscription;
	@Mock SubscriptionHandle shMocked;
	@Mock AcquiredParameterValue apvMocked;
	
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
	
    private String connectionId = "125";
	
	
	private RdaListenerAbstract listener;
	
	@BeforeEach
	public void setUp() throws Exception {
		subscription = makeSubscription();
		listener = getRdaListener(subscription);
	}

	@AfterEach
	public void tearDown() throws Exception {
		subscription = null;
		listener = null;
	}	
	
	private RdaSubscription makeSubscription(){
		ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
		DataContainer dataTypeCluster = null;
		DataCluster dataTypeSimple = null;
		String dataInfo = "all";
		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, selector, mode , clientMachineName, subId, applicationName, 
				userName, subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);
		
		return new RdaSubscription(subPrototype, dataToSend);
		
	}	
	
	protected RdaListenerAbstract getRdaListener(RdaSubscription subscription){
		RdaListenerAbstract rdaListenerAbstract = new RdaListenerAbstract(subscription, comparator){

			@Override
			public boolean checkBelongingToDataListener(Subscription subscriber) {
				// TODO Auto-generated method stub
				return false;
			}

			@Override
			public void activate() throws ParameterException {
				// TODO Auto-generated method stub				
			}

			@Override
			public void diactivate() {
				// TODO Auto-generated method stub				
			}
			
		};
		return rdaListenerAbstract;
	}
	
	@Test
	public void getPropertiesTest() {
		String actualAppName = listener.getAppName();
		Assertions.assertEquals(applicationName, actualAppName);
		String actualUserName = listener.getUserName();
		Assertions.assertEquals(userName, actualUserName);
		String actualUrl = listener.getUrl();
		Assertions.assertEquals(url, actualUrl);
		String actualSelector = listener.getSelector();
		Assertions.assertEquals(selector, actualSelector);
		Mode actualMode = listener.getMode();
		Assertions.assertEquals(mode, actualMode);
		listener.setSubscriptionHandle(shMocked);
		SubscriptionHandle actualSH = listener.getSubscriptionHandle();
		Assertions.assertEquals(shMocked, actualSH);
	}
	
	@Test
	public void exceptionOccuredTest(){
		String str1 = "string one";
		String str2 = "string two";
		ParameterException ex = new ParameterException("test", "Test exception!!! for RdaListenerAbstractTest");
		listener.exceptionOccured(str1, str2, ex);
	}

	@Test
	public void valueReceivedTest(){
		listener.addObserver(subscription);
		String str = "str";
		listener.valueReceived(str, apvMocked);
	}
}
