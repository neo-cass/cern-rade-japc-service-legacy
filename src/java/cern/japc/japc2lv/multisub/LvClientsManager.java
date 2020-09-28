package cern.japc.japc2lv.multisub;

import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jmx.export.UnableToRegisterMBeanException;
import org.springframework.jmx.export.annotation.ManagedAttribute;
import org.springframework.jmx.export.annotation.ManagedResource;

import cern.japc.common.ApplicationContextObtainer;

/**
 *
 * @author vshaipov
 *
 */
@ManagedResource(objectName = "japcSub2LV:name=lvClientsManagerBean", 
    description = "The clients manager describing the info which contains an address of a client machine and all subscribers belonging to the address")
public class LvClientsManager 
{
	private ConcurrentLinkedQueue<LvClient> lvClients;
    private final static Logger LOGGER = LoggerFactory.getLogger(LvClientsManager.class);
    
    private static DataToSendWriter dataToSendWriter;

	@ManagedAttribute(description = "Extracts a number of labview clients belonging to one SubscriptionManager ")
	public int getClientsNumber() 
	{
		return lvClients.size();
	}

	public synchronized void addLvClient(LvClient lvClient) 
	{
		lvClients.add(lvClient);
	}

	public synchronized void removeLvClient(LvClient lvClient)
	{
		lvClients.remove(lvClient);
		if (lvClient.isActivated()) 
		{
			lvClient.diactivate();
		}
	}

	public ConcurrentLinkedQueue<LvClient> getLvClients() 
	{
		return lvClients;
	}

	public void setLvClients(ConcurrentLinkedQueue<LvClient> lvClients)
	{
		this.lvClients = lvClients;
	}

//	/**
//	 * Searches for a labview client initialized
//	 *
//	 * @param newLvClient
//	 *            client requested
//	 * @return labview client or NULL in case it's not found
//	 */
//	public synchronized LvClient findClientss(String newClientMachineName) 
//	{
//		for (LvClient lvClient : lvClients)
//		{
//			String clientMachineName = lvClient.getClientMachineName();
//			
//			if (clientMachineName.equals(newClientMachineName))
//			{
//				return lvClient;
//			}
//		}
//		return null;
//	}
//	
	
	/**
	 * New version of labview client initialized
	 * 
	 */
	   public synchronized LvClient findClientNew(String  connectionId) {
	       
	        for (LvClient lvClient : lvClients) {            
	          
	            if (lvClient.getConnectionId().compareTo(connectionId) == 0) return lvClient;
	            
	        }

	       return null;
	   }


	/**
	 * Creates a labview client of type {@link LvClient}
	 *
	 * @param clientMachineName
	 *            - a name of labview client machine
	 * @return labview client
	 */
	private LvClient createLvClient(String clientMachineName) 
	{

	    
	    try {
            ApplicationContextObtainer  aco = ApplicationContextObtainer.GetInstance();
            ApplicationContext ctx = aco.ctx;
//          ApplicationContext ctx = new ClassPathXmlApplicationContext("cern/japc-app.xml");
             dataToSendWriter = (DataToSendWriter)ctx.getBean("dataToSendWriter");        } 
    catch (UnableToRegisterMBeanException e) 
        {
            LOGGER.error(e.getMessage());
        }

	    
	    
		ConcurrentLinkedQueue<Subscription> subscribers = new ConcurrentLinkedQueue<Subscription>();
		ConcurrentLinkedQueue<Integer> spareIds = new ConcurrentLinkedQueue<Integer>();
		
		Sender sender = new Sender(subscribers, dataToSendWriter);
		
		Notifier notifier = new Notifier(subscribers);
		LvClient lvClient = new LvClient(subscribers, spareIds,	clientMachineName, sender, notifier);
		
		return lvClient;
	}

	/**
	 * Retrieves a labview client of {@link LvClient} type using a client
	 * machine name. In case if the labview client cannot be found by
	 * {@link LvClientsManager} a new one will be created.
	 *
	 * @param clientMachineName
	 *            - name of a client machine for obtaining its labview client
	 * @return labview client
	 */
	public LvClient getLvClient(String connectionId, String clientMachineName) 
	{
	    LvClient lvClient = null;
	    
	    lvClient = findClientNew(connectionId);
		if (lvClient == null)
		{
			LOGGER.info("New LV client, connection Id "+ connectionId);
			lvClient = createLvClient(clientMachineName);		
//			int uniqueId = System.identityHashCode(lvClient); //TODO: what??
			lvClient.setConnectionId(connectionId);
			addLvClient(lvClient);
		}

		return lvClient;
	}

	/**
	 * Retrieves a labview <b>client activated</b> of {@link LvClient} type
	 * using a client machine name. In case if the labview client cannot be
	 * found by {@link LvClientsManager} a new one will be created
	 *
	 * @param clientMachineName
	 *            - name of a client machine for obtaining its lavbiew client
	 * @return labview client
	 */
	public LvClient getLvClientActivated(String connectionId)
	{
		LvClient lvClient = findClientNew(connectionId);
		if (lvClient == null)
		{
			throw new IllegalStateException(
					"A Client for a subscription wasn't found, a new one was created "
							+ "what violates a LvClient creation contract. The client must be assigned to the listener "
							+ "after launching the listener");
		}
		if (!lvClient.isActivated())
		{
			lvClient.activate();
		}
		return lvClient;
	}

	@ManagedAttribute(description = "Retrieves the summmary about all labview clients which are contained by the LvClientsManager")
	public String getLvClientsInfo()
	{
		StringBuffer stringBuffer = new StringBuffer(37);
		for (LvClient client : lvClients)
		{
			String clientInfo = client.toString();
			stringBuffer.append(clientInfo);
			stringBuffer.append("-----------------------------------\n");
		}
		return stringBuffer.toString();
	}
}
