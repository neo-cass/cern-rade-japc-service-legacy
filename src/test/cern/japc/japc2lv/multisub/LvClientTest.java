package cern.japc.japc2lv.multisub;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import cern.japc.japc2lv.multisub.LvClient;
import cern.japc.japc2lv.multisub.Notifier;
import cern.japc.japc2lv.multisub.Sender;

@ExtendWith(MockitoExtension.class)

@MockitoSettings(strictness = Strictness.LENIENT)
public class LvClientTest{
	private LvClient lvClient;
	private ConcurrentLinkedQueue<Subscription> subs;
	private ConcurrentLinkedQueue<Integer> spareIds;
	private String clientMachineName = "clientMachineName";
	@Mock private Sender mockedSender;
	@Mock private Notifier mockedNotifier;
	@Mock private Subscription mockedSubscriberA;

	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		MockitoAnnotations.openMocks(LvClient.class);
	}

	@AfterAll
	public static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	public void setUp() throws Exception {
		subs = new ConcurrentLinkedQueue<Subscription>();
		spareIds = new ConcurrentLinkedQueue<Integer>();
	}

	@AfterEach
	public void tearDown() throws Exception {
	}

	@Test
	public void addSubscriberTest() {
		lvClient = new LvClient(subs, spareIds, clientMachineName, mockedSender, mockedNotifier);
		lvClient.addSubscriber(mockedSubscriberA);
		ConcurrentLinkedQueue<Subscription> subscribers = lvClient.getSubscribers();
		int actualSize = subscribers.size();
		Assertions.assertEquals(1, actualSize);
	}
}
