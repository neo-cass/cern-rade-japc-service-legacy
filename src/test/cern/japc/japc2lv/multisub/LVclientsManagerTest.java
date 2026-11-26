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
import cern.japc.japc2lv.multisub.LvClientsManager;

@ExtendWith(MockitoExtension.class)

@MockitoSettings(strictness = Strictness.LENIENT)
public class LVclientsManagerTest{
	private LvClientsManager manager = new LvClientsManager();
	
	@Mock private LvClient client; 

	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		MockitoAnnotations.openMocks(LvClientsManager.class);
	}

	@AfterAll
	public static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	public void setUp() throws Exception {
		manager.setLvClients(new ConcurrentLinkedQueue<LvClient>());
	}

	@AfterEach
	public void tearDown() throws Exception {
	}

	@Test
	public void addLvClientTest() {
		manager.addLvClient(client);
		ConcurrentLinkedQueue<LvClient> lvClients = manager.getLvClients();
		LvClient actualLvClient = lvClients.peek();
		Assertions.assertEquals(client, actualLvClient);
	}

	@Test
	public void removeLvClientTest(){
		manager.addLvClient(client);
		manager.removeLvClient(client);
		ConcurrentLinkedQueue<LvClient> lvClients = manager.getLvClients();
		int size = lvClients.size();
		Assertions.assertEquals(0, size);
	}
	
	@Test
	public void findClientTest(){
		String connectionId = "125";
		LvClient findClient = manager.findClientNew(connectionId);
		Assertions.assertEquals(null, findClient);
	}
}
