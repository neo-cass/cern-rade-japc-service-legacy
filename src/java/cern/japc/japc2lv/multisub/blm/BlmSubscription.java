package cern.japc.japc2lv.multisub.blm;

import java.util.Observable;
import java.util.concurrent.ConcurrentLinkedQueue;
import cern.japc.core.AcquiredParameterValue;
import cern.japc.japc2lv.multisub.Subscription;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;
import cern.lhc.concentration.blm.transform.MessageValue;

/**
 *
 * @author vshaipov
 *
 */
public class BlmSubscription extends Subscription
{
	protected BlmIntegrationTime integrationTime;
	private final String integrationTimeStr;

	public BlmSubscription (SubscriptionPrototype subPrototype, ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend) 
	{
		super(subPrototype, dataToSend);

		BlmIntegrationTime integrationTime1 = BlmIntegrationTime.valueOf(selector);
		this.integrationTime = integrationTime1;
		integrationTimeStr = integrationTime1.toString();
	}

	@Override
	public String toString() 
	{
		String str = "url - " + url + "\n"
		    + "integration time - " + integrationTimeStr + "\n"
			+ "client machine name - " + clientMachineName + "\n"
			+ "appName - " + applicationName + "\n"
			+ "userName - " + userName + "\n"
			+ "subscriber ID - " + subId + "\n"
		    + "Client Java ID - " + connectionId + "\n";
		return str;
	}

	@Override
	public void update(Observable o, Object messageValue) 
	{
		if (messageValue instanceof MessageValue) 
		{
			MessageValue messageValueCasted = (MessageValue) messageValue;
			AcquiredParameterValue apv;
			apv = BlmApvFactory.build(url, integrationTime, messageValueCasted);
			dataToSend.add(apv);
		}
	}

	/**
	 * Checks whether a subscriber prototype has the same url, integration time, client machineName
	 * and subscription ID as the BLM subscriber
	 * @param subcriberPrototype subscriber prototype of {@link SubscriberPrototype} type
	 */
	@Override
	public int compareTo(SubscriptionPrototype subcriberPrototype)
	{
		String prototypeMachineName = subcriberPrototype.getMachineName();
		String prototypeSelector = subcriberPrototype.getSelector();
		String prototypeUrl = subcriberPrototype.getUrl();
		long prototypeId = subcriberPrototype.getId();
		String prototypeSubInit = subcriberPrototype.getSubInitTime();
		if (prototypeUrl.equals(url) && prototypeSelector.equals(integrationTimeStr)
				&& prototypeMachineName.equals(clientMachineName)
				&& prototypeId == subId
				&& prototypeSubInit.equals(this.getSubInitTime())) 
		{
			return 0;
		}
		return -1;
	}

	/**
	 * Retrieves an integration time of the BLM subscriber
	 * @return integration time of {@link BlmIntegrationTime} type
	 */
	public BlmIntegrationTime getIntegrationTime() 
	{
		return integrationTime;
	}

	/**
	 * Sets an integration time to the BLM subscriber
	 * @param integrationTime integration time of {@link BlmIntegrationTime} type
	 */
	public void setIntegrationTime(BlmIntegrationTime integrationTime) 
	{
		this.integrationTime = integrationTime;
	}
}
