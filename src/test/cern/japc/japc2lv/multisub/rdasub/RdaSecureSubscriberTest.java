package cern.japc.japc2lv.multisub.rdasub;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RdaSecureSubscriberTest extends RdaSubscriberTest {
	protected String password = "rda secure subscriber password";
	protected int requiredTokenId = 21312312;

	@Override
	@BeforeEach
	public void setUp() {
		subscriber = new RdaSecureSubscription(createPrototype(), dataToSend, password, requiredTokenId);
	}

	@Override
	@AfterEach
	public void tearDown() throws Exception {
		subscriber = null;
	}

	@Test
	public void getSetPasswordTest(){
		RdaSecureSubscription rdaSecureSubscriber = (RdaSecureSubscription) subscriber;
		rdaSecureSubscriber.setPassword(password);
		String actualPassword = rdaSecureSubscriber.getPassword();
		Assertions.assertNotNull(actualPassword);
		Assertions.assertEquals(password, actualPassword);
	}
	
	@Test
	public void getSetRequiredTokenId(){
		RdaSecureSubscription rdaSecureSubscriber = (RdaSecureSubscription) subscriber;
		rdaSecureSubscriber.setRequiredTokenId(requiredTokenId);
		long actualRequiredTokenId = rdaSecureSubscriber.getRequiredTokenId();
		Assertions.assertEquals(true, actualRequiredTokenId > 0);
		Assertions.assertEquals(requiredTokenId, actualRequiredTokenId);
	}
}
