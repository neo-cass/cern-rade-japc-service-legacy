package cern.japc.japc2lv.multisub.rdasub;

import java.util.concurrent.ConcurrentLinkedQueue;
import cern.japc.core.AcquiredParameterValue;
import cern.japc.japc2lv.multisub.Subscription;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;


public class RdaSubscription extends Subscription 
{
	public RdaSubscription(SubscriptionPrototype subPrototype, ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend)
	{
		super(subPrototype, dataToSend);
	}
}
