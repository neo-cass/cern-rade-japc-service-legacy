package cern.japc.japc2lv.multisub.rdasub;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.SubscriberAbstractTest;

public class RdaSubscriberTest extends SubscriberAbstractTest {

	@Override
	@Before
	public void setUp() {
		subscriber = new RdaSubscription(createPrototype(), dataToSend);
	}

	@After
	public void tearDown() throws Exception {
		subscriber = null;
	}

	@Test
	public void getSetSelectorTest(){
		RdaSubscription rdaSubscriber = (RdaSubscription) subscriber;
		rdaSubscriber.setSelector(selector);
		String actualSelector = rdaSubscriber.getSelector();
		Assert.assertNotNull(actualSelector);
		Assert.assertEquals(selector, actualSelector);
	}
	
	@Test
	public void getSeModeTest(){
		RdaSubscription rdaSubscriber = (RdaSubscription) subscriber;
		rdaSubscriber.setMode(mode);
		Mode actualMode = rdaSubscriber.getMode();
		Assert.assertNotNull(actualMode);
		Assert.assertEquals(mode, actualMode);
	}

	@Test
	public void toStringTest(){
		RdaSubscription rdaSubscriber = (RdaSubscription) subscriber;
		String actualStr = rdaSubscriber.toString();
		Assert.assertNotNull(actualStr);
		Assert.assertTrue(actualStr.contains(url));
		Assert.assertTrue(actualStr.contains(clientMachineName));
		Assert.assertTrue(actualStr.contains(selector));
		Assert.assertTrue(actualStr.contains(mode.toString()));
	}
}
