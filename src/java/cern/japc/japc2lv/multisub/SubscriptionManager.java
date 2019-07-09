package cern.japc.japc2lv.multisub;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.japc.core.ParameterException;
import cern.japc.japc2lv.multisub.rdasub.RdaJapcManager;
import cern.japc.japc2lv.multisub.rdasub.RdaListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;

/**
 * Class which manages labView client and listeners
 * @author ${user}
 * @version $Revision$, $Date$, $Author$
 */
public class SubscriptionManager
{
    private final static Logger LOGGER = LoggerFactory.getLogger(SubscriptionManager.class);
    /**
     * Class to manage all the listeners which are connected to a device
     * 1 listener <--> 1 device
     */
	private ListenersManager listenersManager;
	/**
	 * Class for manage all the labview clients which are connected to one specific machine.
	 * If that machine wants to create more subscriptions, all of them will be connected through the same
	 * LvClient
	 */
	private LvClientsManager lvClientsManager;
	/**
	 * To knot which type of listener to create(fesa, rda, rdasecure or blm).
	 */
	private DataListenerFactory dataListenerFactory;

	/**
	 * Returns LabVIEW client manager
	 * @return
	 */
	public LvClientsManager getLvClientsManager()
	{
		return lvClientsManager;
	}

	/**
	 * Returns Data Listener Factory
	 * @return
	 */
	public DataListenerFactory getDataListenerFactory()
	{
		return dataListenerFactory;
	}

	/**
	 * Sets dataListenerFactory
	 * @param dataListenerFactory
	 */
	public void setDataListenerFactory(DataListenerFactory dataListenerFactory)
	{
		this.dataListenerFactory = dataListenerFactory;
	}

	/**
	 * Sets lvClientsManager
	 * @param lvClientsManager
	 */
	public void setLvClientsManager(LvClientsManager lvClientsManager) 
	{
		this.lvClientsManager = lvClientsManager;
	}

	/**
	 * Returns listenersManager
	 * @return
	 */
	public ListenersManager getListenersManager()
	{
		return listenersManager;
	}

	/**
	 * Sets listenersManager
	 * @param listenersManager
	 */
	public void setListenersManager(ListenersManager listenersManager)
	{
		this.listenersManager = listenersManager;
	}

	/**
	 * Starts subscriptions.
	 * Adds subscriptions to Listeners and to LabVIEW Client
	 * @param subs
	 * @return
	 * @throws ParameterException
	 */
	public LvClient startArrayCallSecureSubscription(List<RdaSecureSubscription> subs) 
	        throws ParameterException 
	{
		ArrayList<RdaSecureListener> listeners = new ArrayList<RdaSecureListener>();
		for (RdaSecureSubscription sub : subs)
		{
			RdaSecureListener listener = dataListenerFactory.getSecureDataListener(sub);
			listeners.add(listener);
			listenersManager.addListener(listener);
			listener.addObserver(sub);
		}
		RdaJapcManager.startArrayCallSubscription(subs, listeners);
		RdaSubscription firstSubscriber = subs.get(0);
		String clientMachineName = firstSubscriber.getClientMachineName();
		String connectionId = firstSubscriber.getConnectionId();
		LvClient lvClient = lvClientsManager.getLvClientActivated(connectionId);
		for (RdaSubscription sub : subs)
		{
			lvClient.addSubscriber(sub);
		}
		return lvClient;
	}

	/**
	 * Starts subscriptions.
     * Adds subscriptions to Listeners and to LabVIEW Client.
	 * @param subs
	 * @return
	 * @throws ParameterException
	 */
	public LvClient startArrayCallSubscription(List<RdaSubscription> subs)
			throws ParameterException 
	{
		ArrayList<RdaListener> listeners = new ArrayList<RdaListener>();
		for (RdaSubscription sub : subs)
		{
			RdaListener listener = dataListenerFactory.getRdaDataListener(sub);
			listeners.add(listener);
			listenersManager.addListener(listener);
			listener.addObserver(sub);
		}
		RdaJapcManager.startArrayCallSubscription(subs, listeners);
		RdaSubscription firstSubscriber = subs.get(0);
		String clientMachineName = firstSubscriber.getClientMachineName();
		String connectionId = firstSubscriber.getConnectionId();
		LvClient lvClient = lvClientsManager.getLvClientActivated(connectionId);
		for (RdaSubscription sub : subs)
		{
			lvClient.addSubscriber(sub);
		}
		return lvClient;
	}

	/**
	 * Starts subscription.
     * Adds subscription to Listeners and to LabVIEW Client.
     * @param subscriber
	 * @return
	 * @throws ParameterException
	 * @throws DipException
	 * @throws IllegalArgumentException
	 */
	public LvClient startSubscription(Subscription subscriber)
			throws ParameterException, DipException, IllegalArgumentException 
	{
	    
	    System.out.println("STARTING SUBSCRIPTION");
		LvClient lvClient = null;
		if (subscriber == null) 
		{
			throw new IllegalArgumentException("Subscription wasn't created, check type of subscription");
		} 
		else 
		{

			DataListenerAbstract listener = listenersManager.findListener(subscriber);
			System.out.println("listener ");
			if (listener == null) 
			{
			    System.out.println("listener null");
				listener = dataListenerFactory.getDataListener(subscriber);

				listener.addObserver(subscriber);
				System.out.println("listener added");
				listener.activate();
				System.out.println("listener activated");
				listenersManager.addListener(listener);
			} 
			else 
			{
			    System.out.println("listener found");
				listener.addObserver(subscriber);
				System.out.println("listener added");
			}

			String clientMachineName = subscriber.getClientMachineName();
			System.out.println(clientMachineName);
			//String applicationName = subscriber.getApplicationName();
			

			String connectionId = subscriber.getConnectionId();

			 System.out.println(connectionId);
			lvClient = lvClientsManager.getLvClientActivated(connectionId);
			 System.out.println("lv Cielent activated");
			lvClient.addSubscriber(subscriber);
			 System.out.println("subadded");
		}
		

		return lvClient;
	}

	/**
	 * Stop subscription. Removes it from lvClientsManager and listenersManager
	 * @param subscriberPrototype
	 * @throws DipException
	 */
	public void stopSubscription(SubscriptionPrototype subscriberPrototype)
			throws DipException 
	{
	    System.out.println("STOP SUBSCRIPTION");
		String connectionId = subscriberPrototype.getConnectionId();
		LvClient lvClient = lvClientsManager.findClientNew(connectionId);
		if (lvClient != null)
		{
			Subscription subscriber = lvClient.findSubscriber(subscriberPrototype);
			removeSubscriber(subscriber, lvClient);
		} 
		else
		{
		    String clientMachineName = subscriberPrototype.getMachineName();
			throw new SubscriberManagerException("machine " + clientMachineName	+ " with url " + 
			        subscriberPrototype.getUrl()+"wasn't added to the client manager");
		}
	}

	public void stopAllClientSubs(String clientMachineName, String connectionId) throws DipException
	{
		LvClient lvClient = lvClientsManager.findClientNew(connectionId);
		if (lvClient != null)
		{
			ConcurrentLinkedQueue<Subscription> subs = lvClient.getSubscribers();
			for (Subscription subscriber : subs)
			{
				removeSubscriber(subscriber, lvClient);
			}
		} 
		else
		{
			throw new SubscriberManagerException("machine: " + clientMachineName	+ ", with connection Id:" + connectionId + " wasn't added to the client manager");
		}
	}

	/**
	 * THis method is called to remove the subscription when the close.vi is called and also when is being a lot since
	 * the last notification. 
	 * @param subscriber subscription to delete
	 * @param lvClient lvclient associate with this subscription
	 * @throws DipException
	 */
	//TODO: is it needed to syncrhonized the whole method? should be better just the atomic methods?
	public synchronized void removeSubscriber(Subscription subscriber,LvClient lvClient) 
	        throws DipException
	{
	    System.out.println("CHECKING SUBSCIBERS TO REMOVE");
		if (subscriber != null)
		{
		    System.out.println("CHECKING SUBSCIBERS TO REMOVE2");
			DataListenerAbstract listener = listenersManager.findListener(subscriber);
			if (listener != null) 
			{
				listener.deleteObserver(subscriber);
				int observersNumber = listener.countObservers();
				if (observersNumber == 0)
				{
					LOGGER.info("RemoveListener since the number of observers = 0");
					listener.diactivate();
					listenersManager.removeListener(listener);
				}
				lvClient.removeSubscriber(subscriber);
				int subsNumber = lvClient.countSubscribers();
				if (subsNumber == 0)
				{
					lvClient.diactivate();
					lvClientsManager.removeLvClient(lvClient);
				}
			} 
			else
			{
				throw new IllegalArgumentException("Listener of subscriber with " + subscriber + " wasn't found");
			}
		}
	}
}
