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
import cern.japc.japc2lv.multisub.LvClientsManager;

@RunWith(MockitoJUnitRunner.class)
public class LVclientsManagerTest{
	private LvClientsManager manager = new LvClientsManager();
	
	@Mock private LvClient client; 

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		MockitoAnnotations.initMocks(LvClientsManager.class);
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	@Before
	public void setUp() throws Exception {
		manager.setLvClients(new ConcurrentLinkedQueue<LvClient>());
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void addLvClientTest() {
		manager.addLvClient(client);
		ConcurrentLinkedQueue<LvClient> lvClients = manager.getLvClients();
		LvClient actualLvClient = lvClients.peek();
		Assert.assertEquals(client, actualLvClient);
	}

	@Test
	public void removeLvClientTest(){
		manager.addLvClient(client);
		manager.removeLvClient(client);
		ConcurrentLinkedQueue<LvClient> lvClients = manager.getLvClients();
		int size = lvClients.size();
		Assert.assertEquals(0, size);
	}
	
	@Test
	public void findClientTest(){
		String connectionId = "125";
		LvClient findClient = manager.findClientNew(connectionId);
		Assert.assertEquals(null, findClient);
	}
}
