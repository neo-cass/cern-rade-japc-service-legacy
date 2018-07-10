package cern.util.japcrda;

import cern.japc.AcquiredParameterValue;
import cern.japc.Parameter;
import cern.japc.ParameterException;
import cern.japc.ParameterValueListener;
import cern.japc.Selector;
import cern.japc.SubscriptionConfigurator;
import cern.japc.SubscriptionHandle;
import cern.japc.factory.ParameterFactory;
import cern.japc.factory.ParameterValueFactory;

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
			Selector sl = ParameterValueFactory.newSelector(selector);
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
