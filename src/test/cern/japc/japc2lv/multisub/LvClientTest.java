package cern.japc.japc2lv.multisub;

import java.util.concurrent.ConcurrentLinkedQueue;
import junit.framework.Assert;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.runners.MockitoJUnitRunner;
import cern.japc.japc2lv.multisub.LvClient;
import cern.japc.japc2lv.multisub.Notifier;
import cern.japc.japc2lv.multisub.Sender;

@RunWith(MockitoJUnitRunner.class)
public class LvClientTest{
	private LvClient lvClient;
	private ConcurrentLinkedQueue<Subscription> subs;
	private ConcurrentLinkedQueue<Integer> spareIds;
	private String clientMachineName = "clientMachineName";
	@Mock private Sender mockedSender;
	@Mock private Notifier mockedNotifier;
	@Mock private Subscription mockedSubscriberA;

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		MockitoAnnotations.initMocks(LvClient.class);
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	@Before
	public void setUp() throws Exception {
		subs = new ConcurrentLinkedQueue<Subscription>();
		spareIds = new ConcurrentLinkedQueue<Integer>();
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void addSubscriberTest() {
		lvClient = new LvClient(subs, spareIds, clientMachineName, mockedSender, mockedNotifier);
		lvClient.addSubscriber(mockedSubscriberA);
		ConcurrentLinkedQueue<Subscription> subscribers = lvClient.getSubscribers();
		int actualSize = subscribers.size();
		Assert.assertEquals(1, actualSize);
	}
}
