package cern.japc.japc2lv.multisub.rdasub;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.SubscriberAbstractTest;

public class RdaSubscriberTest extends SubscriberAbstractTest {

	@Override
	@BeforeEach
	public void setUp() {
		subscriber = new RdaSubscription(createPrototype(), dataToSend);
	}

	@AfterEach
	public void tearDown() throws Exception {
		subscriber = null;
	}

	@Test
	public void getSetSelectorTest(){
		RdaSubscription rdaSubscriber = (RdaSubscription) subscriber;
		rdaSubscriber.setSelector(selector);
		String actualSelector = rdaSubscriber.getSelector();
		Assertions.assertNotNull(actualSelector);
		Assertions.assertEquals(selector, actualSelector);
	}
	
	@Test
	public void getSeModeTest(){
		RdaSubscription rdaSubscriber = (RdaSubscription) subscriber;
		rdaSubscriber.setMode(mode);
		Mode actualMode = rdaSubscriber.getMode();
		Assertions.assertNotNull(actualMode);
		Assertions.assertEquals(mode, actualMode);
	}

	@Test
	public void toStringTest(){
		RdaSubscription rdaSubscriber = (RdaSubscription) subscriber;
		String actualStr = rdaSubscriber.toString();
		Assertions.assertNotNull(actualStr);
		Assertions.assertTrue(actualStr.contains(url));
		Assertions.assertTrue(actualStr.contains(clientMachineName));
		Assertions.assertTrue(actualStr.contains(selector));
		Assertions.assertTrue(actualStr.contains(mode.toString()));
	}
}
