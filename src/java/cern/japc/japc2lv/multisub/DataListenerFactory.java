package cern.japc.japc2lv.multisub;

import cern.japc.core.ParameterException;
import cern.japc.japc2lv.multisub.blm.BlmListener;
import cern.japc.japc2lv.multisub.blm.BlmSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaListenerFactory;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureSubscription;

/**
 * Creates data listener for subscription
 *
 */
public class DataListenerFactory
{
	protected SubscriberPropertiesComparable propertiesComparator;
	//protected FesaListenerFactory fesaListenerFactory;

	/**
	 * Factory for fesa listener
	 * @param fesaListenerFactory
	 */
//	public void setFesaListenerFactory(FesaListenerFactory fesaListenerFactory)
//	{
//		this.fesaListenerFactory = fesaListenerFactory;
//	}

	/**
	 * Properties comparator for subscription
	 * @param propertiesComparator
	 */
	public void setPropertiesComparator(SubscriberPropertiesComparable propertiesComparator) 
	{
		this.propertiesComparator = propertiesComparator;
	}

	/**
	 * Creates RDA Listener for RdaSubscription
	 * @param subscription
	 * @return
	 */
	public RdaListener getRdaDataListener(Subscription subscription)
	{
		return new RdaListener(subscription, propertiesComparator);
	}

	/**
	 * Creates RDA Secure Listener for RdaSecureSubscription
	 * @param subscriber
	 * @return
	 */
	public RdaSecureListener getSecureDataListener(RdaSecureSubscription subscriber)
	{
		return new RdaSecureListener(subscriber, propertiesComparator);
	}

	/**
	 * Creates Listener according to type of subscription
	 * @param subscription
	 * @return
	 * @throws ParameterException
	 */
	public DataListenerAbstract getDataListener(Subscription subscription)
	        throws ParameterException
	{
		Class<? extends Subscription> subscriberClass = subscription.getClass();
		if (subscriberClass.equals(RdaSubscription.class))
		{
			RdaSubscription sub = (RdaSubscription) subscription;
			return getRdaDataListener(sub);
		}
		else if(subscriberClass.equals(RdaSecureSubscription.class))
		{
			RdaSecureSubscription sub = (RdaSecureSubscription)subscription;
			return getSecureDataListener(sub);
		}
//		else if (subscriberClass.equals(FesaSecureSubscription.class))
//		{
//			FesaSecureSubscription fesaSecureSubscriber = (FesaSecureSubscription) subscription;
//			return fesaListenerFactory.createFesaListener(fesaSecureSubscriber, propertiesComparator);
//		}
		else if (subscriberClass.equals(BlmSubscription.class))
		{
			BlmSubscription blmSubscriber = (BlmSubscription) subscription;
			return new BlmListener(blmSubscriber, propertiesComparator);
		}
		else
		{
			throw new IllegalArgumentException("Subscriber of " + subscriberClass + " type wasn't define a listener");
		}
	}
}
