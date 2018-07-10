package cern.rbac;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class ExpiredTokenChekingThreadTest {
	
	ExpiredTokenChekingThread expiredTokenChecking;	

	@Before
	public void setUp() throws Exception {
		expiredTokenChecking = new ExpiredTokenChekingThread();
	}

	@After
	public void tearDown() throws Exception {
		
	}

	@Test
	public void testRun() {
		expiredTokenChecking.start();
		int activeCount = expiredTokenChecking.activeCount();
		assertTrue(activeCount >= 1);	
		expiredTokenChecking = null;
//		expiredTokenChecking.stop();
//		expiredTokenChecking.destroy();
	}
}
