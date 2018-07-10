package cern.japc.japc2lv.multisub.blm;

import static org.junit.Assert.*;

import org.junit.Test;

public class BlmUrlTest {

	@Test
	public void testGetBlmUrl() {
		assertNotNull(BlmUrl.EXPERT_NAMES_URL.getBlmUrl());
		assertNotNull(BlmUrl.LOSS_FILTERD_URL.getBlmUrl());
		assertNotNull(BlmUrl.LOSS_URL.getBlmUrl());
		assertNotNull(BlmUrl.THRESHOLD_URL.getBlmUrl());
		assertNotNull(BlmUrl.BLM_URL.getBlmUrl());
	}

}
