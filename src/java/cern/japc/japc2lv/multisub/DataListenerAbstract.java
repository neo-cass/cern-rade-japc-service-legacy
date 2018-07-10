package cern.japc.japc2lv.multisub;

import java.util.Observable;

import cern.japc.japc2lv.multisub.blm.BlmListener;
import cern.japc.japc2lv.multisub.rdasub.RdaListenerAbstract;

/**
 * Abstraction class for {@link RdaListenerAbstract} and {@link BlmListener}.
 * @author vshaipov
 *
 */
public abstract class DataListenerAbstract extends Observable implements Activable 
{
	protected SubscriberPropertiesComparable propertiesComparator;
	
	/**
	 * @param propertiesComparator contains methods for checking whether a subscriber belongs to the listener 
	 */
	public DataListenerAbstract(SubscriberPropertiesComparable propertiesComparator) 
	{
		this.propertiesComparator = propertiesComparator;
	}

	/**
	 * Checks whether a subscriber belongs to the listener
	 * 
	 * @param subscriber
	 *            subscriber for checking
	 * @return true if the subscriber belongs to the listener; false otherwise
	 */
	public abstract boolean checkBelongingToDataListener(Subscription subscriber);

	/** Sets a value to the propertiesComparator property
	 * @param propertiesComparator a new value to the propertiesComparator property 
	 */
	public void setPropertiesComparator(SubscriberPropertiesComparable propertiesComparator) 
	{
		this.propertiesComparator = propertiesComparator;
	}

	/** Gets the current value of the propertiesComparator property
	 * @return value of the propertiesComparator property
	 */
	public SubscriberPropertiesComparable getPropertiesComparator()
	{
		return propertiesComparator;
	}
}