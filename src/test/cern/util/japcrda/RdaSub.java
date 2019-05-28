package cern.util.japcrda;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.ParameterValueListener;
import cern.japc.core.Selector;
import cern.japc.core.SubscriptionConfigurator;
import cern.japc.core.SubscriptionHandle;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;

public class RdaSub implements ParameterValueListener
{

	public static void main(String[] args) 
	{
//		String url = "Random-abcopm01/RandomP#Rando";
		//String selector = "";
		
	    String url = "BR2.BCT-ST/Samples";
	    String selector = "PSB.USER.STAGISO";

		try 
		{
			SubscriptionHandle sh = null;
			Parameter p = ParameterFactory.newInstance().newParameter(url);
			Selector sl = SelectorFactory.newSelector(selector);
			RdaSub subTest = new RdaSub();
			sh = p.createSubscription(sl, subTest);
			sh.setDataDeliveryMode(SubscriptionConfigurator.PUSH_MODE);
			sh.startMonitoring();
		}
		catch (ParameterException e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public void exceptionOccured(String arg0, String arg1,
			ParameterException arg2) 
	{

	}

	@Override
	public void valueReceived(String arg0, AcquiredParameterValue apv)
	{
//		System.out.println(apv);
	}

}
