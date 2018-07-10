package cern.util.japcrda;

import java.util.HashMap;
import java.util.Map;

import cern.japc.AcquiredParameterValue;
import cern.japc.Parameter;
import cern.japc.ParameterCharacteristics;
import cern.japc.ParameterException;
import cern.japc.ParameterValueListener;
import cern.japc.Selector;
import cern.japc.SubscriptionHandle;
import cern.japc.spi.arraycall.ParameterArrayCallerManager;
import cern.japc.factory.ParameterCharacteristicsFactory;
import cern.japc.factory.ParameterFactory;
import cern.japc.factory.ParameterValueFactory;

public class ArrayCallSub implements ParameterValueListener
{

	public static void main(String[] args)
	{
		ParameterFactory fact = ParameterFactory.newInstance();
		//create an ArrayCallerId
		String arCallId = ParameterArrayCallerManager.get().generateArrayCallerId();
		//create special parameter characteristics containing the ArrayCallerId
		Map<String, Object> addInfo = new HashMap<String, Object>();
		addInfo.put(ParameterCharacteristics.PARAMETER_CHARACTERISTIC_ARRAY_CALL_ID, arCallId);
		ParameterCharacteristics parChar = ParameterCharacteristicsFactory.getParameterCharacteristics(false, false, addInfo);
		//create parameters
		Parameter tp1;
		try 
		{
			tp1 = fact.newParameter("Random-abcopm01/RandomP#Random", parChar);
			Parameter tp2 = fact.newParameter("Random-abcopm01/RandomP#Offset", parChar);
			Parameter tp3 = fact.newParameter("Random-abcopm01/RandomP#Gain", parChar);

			Selector selector = ParameterValueFactory.newSelector("ALL");


			//using different parameter value listener
			SubscriptionHandle sh1 = tp1.createSubscription(selector, new ArrayCallSub());
			SubscriptionHandle sh2 = tp2.createSubscription(selector, new ArrayCallSub());
			SubscriptionHandle sh3 = tp3.createSubscription(selector, new ArrayCallSub());

			//using just one parameter value listener
			ArrayCallSub arrayCallSub = new ArrayCallSub();
//			SubscriptionHandle sh1 = tp1.createSubscription(selector, arrayCallSub);
//			SubscriptionHandle sh2 = tp2.createSubscription(selector, arrayCallSub);
//			SubscriptionHandle sh3 = tp3.createSubscription(selector, arrayCallSub);

			sh1.startMonitoring();    //nothing is actually done
			sh2.startMonitoring();    //nothing is actually done
			sh3.startMonitoring();    //real subscription is started

//			sh3.stopMonitoring();    //nothing is actually done
//			sh1.stopMonitoring();    //nothing is actually done
//			sh2.stopMonitoring();    //the subscription is actually stopped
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
	public void valueReceived(String arg0, AcquiredParameterValue arg1) 
	{
//		System.out.println(arg1);
	}
}
