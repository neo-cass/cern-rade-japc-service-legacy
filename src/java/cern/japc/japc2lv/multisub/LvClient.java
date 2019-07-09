package cern.japc.japc2lv.multisub;

import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class which maintains the data from a labview client and all the connections(subscriptions) will go through the same
 * LvClient.
 * @author vshaipov
 *
 */
public class LvClient
{
    //Thread for the Sender class to send data to the Labview clients
	private Thread senderThread = null;
	//Thread for the Notifier class which received the data from the clients
	private Thread notifierThread = null;
	private String clientMachineName;
	// To send data to Labview
	private Sender sender;
	// For receiving data from the labview client
	private Notifier notifier;
	//List of subscriptions related with this LvClient
	private ConcurrentLinkedQueue<Subscription> subscribers;
	private ConcurrentLinkedQueue<Integer> spareIds;
	private boolean activated = false;
    private final static Logger LOGGER = LoggerFactory.getLogger(LvClient.class);
    


    private String connectionId = "-1";
	
	public LvClient(ConcurrentLinkedQueue<Subscription> subscribers,
			ConcurrentLinkedQueue<Integer> spareIds, String clientMachineName,
			Sender sender, Notifier notifier) 
	{
		this.subscribers = subscribers;
		this.spareIds = spareIds;
		this.sender = sender;
		this.notifier = notifier;
		senderThread = new Thread(sender, "SENDER THREAD");
		notifierThread = new Thread(notifier, "NOTIFIER THREAD");
		this.clientMachineName = clientMachineName;
	}

	/**
	 * Convert the LvClient object to the type of String. The result contains
	 * the info such as the client machine name and the summary of all
	 * subscribers which are contained by the LvClient
	 */
	@Override
	public String toString()
	{
		StringBuffer stringBuffer = new StringBuffer(37);
		for (Subscription sub : subscribers)
		{
			stringBuffer.append(sub.toString());
			stringBuffer.append("-----------------------------------\n");
		}
		return stringBuffer.toString();
	}

	public boolean isActivated() 
	{
		return activated;
	}

	public synchronized int countSubscribers()
	{
		return subscribers.size();
	}

	public Thread getSenderThread()
	{
		return senderThread;
	}

	public void setSenderThread(Thread senderThread)
	{
		this.senderThread = senderThread;
	}

	public Thread getNotifierThread()
	{
		return notifierThread;
	}

	public void setNotifierThread(Thread notifierThread)
	{
		this.notifierThread = notifierThread;
	}

	public Sender getSender() 
	{
		return sender;
	}

	public void setSender(Sender sender) 
	{
		this.sender = sender;
	}

	public Notifier getNotifier()
	{
		return notifier;
	}

	public void setNotifier(Notifier notifier)
	{
		this.notifier = notifier;
	}

	public ConcurrentLinkedQueue<Integer> getSpareIds()
	{
		return spareIds;
	}

	public void setSpareIds(ConcurrentLinkedQueue<Integer> spareIds)
	{
		this.spareIds = spareIds;
	}
	
    //TODO: Is it really needed to be synchronized?
	public synchronized void addSubscriber(Subscription subscriber) 
	{
		if (spareIds.size() > 0)
		{
			subscriber.setSubId(spareIds.poll());
		}
		LOGGER.info("LvClient: Added: " + subscriber);
		subscribers.add(subscriber);
	}

	//TODO: Is it really needed to be synchronized? since the subscriber would be per lvclient and operation
	//they are not shared
	public synchronized void removeSubscriber(Subscription subscriber)
	{
	    LOGGER.info("LvClient: Removed Subscription: " + subscriber);
		subscribers.remove(subscriber);
	}

	public ConcurrentLinkedQueue<Subscription> getSubscribers()
	{
		return subscribers;
	}

	public void setSubscribers(ConcurrentLinkedQueue<Subscription> subscribers)
	{
		this.subscribers = subscribers;
	}

	public String getClientMachineName()
	{
		return clientMachineName;
	}

	public void setClientMachineName(String clientMachineName)
	{
		this.clientMachineName = clientMachineName;
	}

	public synchronized void activate() 
	{
	    System.out.println("ACTIVATING!!!!!");
	    LOGGER.info("LvClient: Activate LvClient");
		activated = true;
		senderThread.start();
		notifierThread.start();
	}

	public synchronized void diactivate()
	{
	    System.out.println("REMOVING LISTENER");
	    LOGGER.info("LvClient: Remove LvClient");
		stopNotifier();
		stopSender();
		activated = false;
	}

	public void stopNotifier()
	{
		if (notifier != null)
		{
			notifier.setRun(false);
		}
	}

	public void stopSender()
	{
		if (sender != null) 
		{
			sender.setRun(false);
		}
	}

	public synchronized Subscription findSubscriber(SubscriptionPrototype subscriberPrototype)
	{
		int result = -1;
		for (Subscription sub : subscribers) 
		{
			result = sub.compareTo(subscriberPrototype);
			if (result == 0)
			{
				return sub;
			}
		}
		return null;
	}


    public String getConnectionId() {
        return connectionId;
    }

    public void setConnectionId(String uniqueId) {
        this.connectionId = uniqueId;
    }
}