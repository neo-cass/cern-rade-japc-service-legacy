package cern.japc.japc2lv.multisub.blm;

import java.util.List;
import java.util.Observer;

import cern.japc.core.ParameterException;
import cern.japc.japc2lv.multisub.DataListenerAbstract;
import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
import cern.japc.japc2lv.multisub.Subscription;
import cern.lhc.concentration.blm.transform.MessageListener;
import cern.lhc.concentration.blm.transform.MessageReader;
import cern.lhc.concentration.blm.transform.MessageValue;
import cern.lhc.concentration.blm.transform.ServiceLocator;

public class BlmListener extends DataListenerAbstract implements MessageListener 
{
	protected String url;
	protected BlmIntegrationTime integrationTime;
	protected MessageReader messageReader;
	protected String appName;
	protected String userName;

	public BlmListener(BlmSubscription subscription,
			SubscriberPropertiesComparable propertiesComparator)
	{
		super(propertiesComparator);
		this.url = subscription.getUrl();
		this.integrationTime = subscription.getIntegrationTime();
		this.appName = subscription.getApplicationName();
		this.userName = subscription.getUserName();
	}

	@Override
	public String toString()
	{
		String str = "url - " + url + "\n" + "integrationTime - "
				+ integrationTime + "\n" + "appName - " + appName + "\n"
				+ "userName - " + userName + "\n";
		return str;
	}

	/**
	 * Checks whether a subscriber belongs to the listener
	 * 
	 * @param subscriber
	 *            subscriber for checking
	 * @return true if the subscriber belongs to the listener; false otherwise
	 */
	@Override
	public boolean checkBelongingToDataListener(Subscription subscription)
	{
		Class<? extends Subscription> subscriberClass = subscription
				.getClass();
		if (subscriberClass.equals(BlmSubscription.class)) 
		{
			BlmSubscription sub = (BlmSubscription) subscription;
			boolean belongingChecker = propertiesComparator.checkBelongingToBlmSubscriberListener(this, sub);
			return belongingChecker;
		} 
		else 
		{
			return false;
		}
	}

	/**
	 * Adds an observer which is an instance of {@link BlmSubscriber} to the the
	 * listener
	 * 
	 * @param newSubscriber
	 *            - a subscriber of {@link BlmSubscriber} type
	 * 
	 * @throws IllegalArgumentException
	 *             if the observer isn't an instance of {@link BlmSubscriber} or
	 *             if the observer has different key properties from the
	 *             listener ones
	 * 
	 */
	@Override
	public synchronized void addObserver(Observer newSubscription) 
	{
		if (newSubscription instanceof BlmSubscription) 
		{
			BlmSubscription subscriberCasted = (BlmSubscription) newSubscription;
			boolean belongingToListner = checkBelongingToDataListener(subscriberCasted);
			if (belongingToListner)
			{
				super.addObserver(newSubscription);
			} 
			else 
			{
				throw new IllegalArgumentException("Subscriber "
						+ newSubscription + " cannot subscribe to the listener"
						+ this.toString());
			}
		} 
		else
		{
			throw new IllegalArgumentException(newSubscription.getClass()
					+ " cannot be an observer for " + this.getClass());
		}
	}

	/**
	 * Deletes an observer which is an instance of {@link BlmSubscriber} to the
	 * the listener
	 * 
	 * @param subscriber
	 *            - a subscriber of {@link BlmSubscriber} type
	 * 
	 * @throws IllegalArgumentException
	 *             if the observer has different key properties from the
	 *             listener ones
	 */
	@Override
	public synchronized void deleteObserver(Observer subscriber) 
	{
		if (subscriber instanceof BlmSubscription)
		{
			BlmSubscription subscriberCasted = (BlmSubscription) subscriber;
			boolean belongingToListner = checkBelongingToDataListener(subscriberCasted);
			if (belongingToListner)
			{
				super.deleteObserver(subscriber);
			}
			int observersNumber = countObservers();
			if (observersNumber == 0)
			{
				diactivate();
			}
		} 
		else 
		{
			throw new IllegalArgumentException("Subscriber " + subscriber
					+ " cannot be deleted from the listener" + this.toString());
		}
	}

	/**
	 * Activates a {@link BlmListener}
	 */
	@Override
	public void activate() 
	        throws ParameterException
	{
		messageReader = ServiceLocator.getReader();
		if (messageReader == null) 
		{
			Throwable error = ServiceLocator.getProblem();
			System.err.println("Error in BLM Concentration creation: " + error);
			throw new IllegalArgumentException(error);
		}
		else 
		{
			messageReader.restart();
			messageReader.addListener(this);
		}
	}

	/**
	 * Deactivates a {@link BlmListener}
	 * 
	 * @see cern.japc.japc2lv.multisub.Activable#diactivate()
	 */
	@Override
	public void diactivate()
	{
		messageReader.removeListener(this);
		List<MessageListener> listeners = messageReader.getListeners();
		int size = listeners.size();
		if (size == 0) 
		{
			messageReader.stop();
		}
	}

	@Override
	public void valueReceived(MessageValue messageValue)
	{
		setChanged();
		notifyObservers(messageValue);
	}

	/**
	 * Retrieves a url of the listener
	 * 
	 * @return url
	 */
	public String getUrl() 
	{
		return url;
	}

	/**
	 * Sets a url to the listener
	 * 
	 * @param url
	 *            - url
	 */
	public void setUrl(String url)
	{
		this.url = url;
	}

	/**
	 * Retrieves an integration time of the listener
	 * 
	 * @return integration time of {@link BlmIntegrationTime} type
	 */
	public BlmIntegrationTime getIntegrationTime()
	{
		return integrationTime;
	}

	/**
	 * Sets an integration time of the listener
	 * 
	 * @param integrationTime
	 *            - integration time of {@link BlmIntegrationTime} type
	 */
	public void setIntegrationTime(BlmIntegrationTime integrationTime) 
	{
		this.integrationTime = integrationTime;
	}

	/**
	 * Retrieves a name of the application using this BLM listener
	 * 
	 * @return application name
	 */
	public String getAppName()
	{
		return appName;
	}

	/**
	 * Sets an applicationName to the listener
	 * 
	 * @param appName
	 *            - application name
	 */
	public void setAppName(String appName)
	{
		this.appName = appName;
	}

	/**
	 * Retrieves a user name of the listener
	 * 
	 * @return user name
	 */
	public String getUserName() 
	{
		return userName;
	}

	/**
	 * Sets a user name to the listener
	 * 
	 * @param userName - user name
	 */
	public void setUserName(String userName) 
	{
		this.userName = userName;
	}

}
