package cern.japc.japc2lv.multisub.rdasub;

import java.util.Observer;
import cern.japc.core.ParameterException;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
import cern.japc.japc2lv.multisub.Subscription;

public class RdaListener extends RdaListenerAbstract 
{
	private Subscription subscription;

	public RdaListener(Subscription subscription,
			SubscriberPropertiesComparable propertiesComparator)
	{
		super(subscription, propertiesComparator);
		this.subscription = subscription;
	}

	/**
	 * Checks whether a subscriber belongs to the listener
	 * 
	 * @param subscriber
	 *            subscriber for checking
	 * @return true if the subscriber belongs to the listener; false otherwise
	 */
	@Override
	public boolean checkBelongingToDataListener(Subscription subscriber)
	{
		Class<? extends Subscription> subscriberClass = subscriber
				.getClass();
		if (subscriberClass.equals(RdaSubscription.class)) 
		{
			RdaSubscription sub = (RdaSubscription) subscriber;
			boolean belongingChecker = propertiesComparator
					.checkBelongingToJapcSubscriberListener(this, sub);
			return belongingChecker;
		}
		else
		{
			return false;
		}
	}

	/**
	 * Checks whether a RDA subscriber belongs to the listener
	 * 
	 * @param subscriber
	 *            - subscriber
	 * 
	 * @return true if the RDA subscriber belongs to the listener; false
	 *         otherwise
	 */
	private boolean checkCurrentHierarchyLevelProperties(RdaSubscription subscriber) 
	{
		String urlStr = subscriber.getUrl();
		String selectorStr = subscriber.getSelector();
		Mode modeStr = subscriber.getMode();
		if (this.url.equals(urlStr) && this.selector.equals(selectorStr)
				&& this.mode == modeStr) 
		{
			return true;
		} 
		else
		{
			return false;
		}
	}

	/**
	 * Adds an observer which is an instance of {@link RdaSubscriber} to the the
	 * listener
	 * 
	 * @param newSubscriber
	 *            - a subscriber of {@link RdaSubscriber} type
	 * 
	 * @throws IllegalArgumentException
	 *             if the observer isn't an instance of {@link RdaSubscriber} or
	 *             if the observer has different key properties from the
	 *             listener ones
	 * 
	 */
	@Override
	public synchronized void addObserver(Observer newSubscriber)
	{	
		if (newSubscriber instanceof RdaSubscription) 
		{
			RdaSubscription subscriberCasted = (RdaSubscription) newSubscriber;
			boolean belongingToListner = checkCurrentHierarchyLevelProperties(subscriberCasted);
			if (belongingToListner)
			{
				super.addObserver(newSubscriber);
			} 
			else
			{
				throw new IllegalArgumentException("Subscriber "
						+ newSubscriber + " cannot subscribe to the listener"
						+ this.toString());
			}
		}
		else 
		{
			throw new IllegalArgumentException(newSubscriber.getClass()
					+ " cannot be an observer for " + this.getClass());
		}
	}

	/**
	 * Deletes an observer which is an instance of {@link RdaSubscriber} to the
	 * the listener
	 * 
	 * @param subscriber
	 *            - a subscriber of {@link RdaSubscriber} type
	 * 
	 * @throws IllegalArgumentException
	 *             if the observer has different key properties from the
	 *             listener ones
	 */
	@Override
	public synchronized void deleteObserver(Observer subscriber) 
	{
		if (subscriber instanceof RdaSubscription)
		{
			RdaSubscription subscriberCasted = (RdaSubscription) subscriber;
			boolean belongingToListner = checkCurrentHierarchyLevelProperties(subscriberCasted);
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
	 * Activates a {@link RdaListener}
	 */
	@Override
	public void activate() throws ParameterException
	{
	    System.out.println("ACTIVATION....");
		if (sh == null) 
		{
			sh = RdaJapcManager.startSubscription(subscription, this);
		}
	}

	/**
	 * Deactivates a {@link RdaListener}
	 */
	@Override
	public void diactivate() 
	{
		if (sh != null)
		{
			sh.stopMonitoring();
		}
	}
}
