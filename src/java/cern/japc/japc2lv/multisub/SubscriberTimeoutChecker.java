package cern.japc.japc2lv.multisub;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Checks if subscriptions are not expired. Removes expired subscriptions.
 * Subscription is Expired if Java haven't received notification from Labview during SUB_CHEKER_TIMEOUT
 * @version $Revision$, $Date$, $Author$
 */
public class SubscriberTimeoutChecker implements Runnable 
{
	public final static long SUB_CHECKER_DELAY = 5000;
	public final static long SUB_CHEKER_TIMEOUT = 60000;

	private final static Logger LOGGER = LoggerFactory.getLogger(SubscriberTimeoutChecker.class);
	private SubscriptionManager subcriptionManager;

	public SubscriberTimeoutChecker(SubscriptionManager subcriptionManager) 
	{
		this.subcriptionManager = subcriptionManager;
	}

	public SubscriptionManager getSubcriptionManager() 
	{
		return subcriptionManager;
	}

	public void setSubcriptionManager(SubscriptionManager subcriptionManager)
	{
		this.subcriptionManager = subcriptionManager;
	}

	/**
	 * Removing expired subscriptions from the subscription manager.
	 * Check if the last notification time was before the SUB_CHEKER_TIMEOUT.
	 * @param client LvClient to check
	 * @param listenersManager manager of the listeners
	 * @param clientsManager manager of the LvClients
	 * @throws DipException
	 */
	public void checkToRemoveExpiredSubscribers(LvClient client,ListenersManager listenersManager, LvClientsManager clientsManager)
			throws DipException
	{
		ConcurrentLinkedQueue<Subscription> subscribers = client.getSubscribers();
		System.out.println("CHECKTOREMOVEEXPIREDSUBSCRIBERS");
		for (Subscription subscriber : subscribers)
		{
			if (System.currentTimeMillis() - subscriber.getNotificationTime() > SUB_CHEKER_TIMEOUT)
			{
				subcriptionManager.removeSubscriber(subscriber, client);
				LOGGER.info("Long inactivity time from  " + subscriber.getUrl() + "\n"
						+ /* subscriber.getSelector() + */" has been stopped");
			}
		}
		// Fix for lvclient which exist without any subscriptons (in case of crash before creating a sub)
        if (subscribers.size() == 0)
        {
            System.out.println("zero subscribers");

            if(client.isActivated()) {
                System.out.println("client activated with 0 subscribers");

                client.diactivate();
                subcriptionManager.getLvClientsManager().removeLvClient(client);
            }
        }
	}

	/**
	 * Runs SubscriberTimeoutChecker thread
	 */
	@Override
	public void run() 
	{
		LvClientsManager clientsManager = subcriptionManager.getLvClientsManager();
		ListenersManager listenersManager = subcriptionManager.getListenersManager();
		ConcurrentLinkedQueue<LvClient> clients = clientsManager.getLvClients();
		
		while (true)
		{
			int clientsSize = clients.size();
			if (clientsSize != 0) 
			{
			    LOGGER.info("SubscriberTimeoutChecker : Number of LVClients = " + clientsSize);
				for (LvClient client : clients)
				{
					if (client != null)
					{
						ConcurrentLinkedQueue<Subscription> subs = client.getSubscribers();
						LOGGER.info("SubscriberTimeoutChecker: Machine "+ client.getClientMachineName() + " ConnectionId: " + client.getConnectionId() + " has this subscriptions = " + subs.size());
					}
				}
			}
			try 
			{
				for (LvClient client : clients)
				{				    
					checkToRemoveExpiredSubscribers(client, listenersManager, clientsManager);
				}
				Thread.sleep(SUB_CHECKER_DELAY);
				
			} 
			catch (InterruptedException e)
			{
			    LOGGER.error(e.getMessage() + e.getStackTrace());
			}
			catch (DipException e) 
			{
			    LOGGER.error(e.getMessage() + e.getStackTrace());
			}
		}
	}
}
