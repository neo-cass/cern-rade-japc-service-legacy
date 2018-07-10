package cern.japc.japc2lv.multisub.rdasub;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class RdaSecureSubscriberTest extends RdaSubscriberTest {
	protected String password = "rda secure subscriber password";
	protected int requiredTokenId = 21312312;

	@Override
	@Before
	public void setUp() {
		subscriber = new RdaSecureSubscription(createPrototype(), dataToSend, password, requiredTokenId);
	}

	@Override
	@After
	public void tearDown() throws Exception {
		subscriber = null;
	}

	@Test
	public void getSetPasswordTest(){
		RdaSecureSubscription rdaSecureSubscriber = (RdaSecureSubscription) subscriber;
		rdaSecureSubscriber.setPassword(password);
		String actualPassword = rdaSecureSubscriber.getPassword();
		Assert.assertNotNull(actualPassword);
		Assert.assertEquals(password, actualPassword);
	}
	
	@Test
	public void getSetRequiredTokenId(){
		RdaSecureSubscription rdaSecureSubscriber = (RdaSecureSubscription) subscriber;
		rdaSecureSubscriber.setRequiredTokenId(requiredTokenId);
		long actualRequiredTokenId = rdaSecureSubscriber.getRequiredTokenId();
		Assert.assertEquals(true, actualRequiredTokenId > 0);
		Assert.assertEquals(requiredTokenId, actualRequiredTokenId);
	}
}
