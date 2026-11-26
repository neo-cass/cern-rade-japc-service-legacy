package cern.rbac;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExpiredTokenChekingThreadTest {
	
	ExpiredTokenChekingThread expiredTokenChecking;	

	@BeforeEach
	public void setUp() throws Exception {
		expiredTokenChecking = new ExpiredTokenChekingThread();
	}

	@AfterEach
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
