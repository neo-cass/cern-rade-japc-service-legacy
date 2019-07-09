package cern.japc.japc2lv.multisub.rdasub;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import cern.japc.core.Parameter;
import cern.japc.core.ParameterCharacteristics;
import cern.japc.core.ParameterException;
import cern.japc.core.Selector;
import cern.japc.core.SubscriptionConfigurator;
import cern.japc.core.SubscriptionHandle;
import cern.japc.core.factory.ParameterCharacteristicsFactory;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;
import cern.japc.core.spi.arraycall.ParameterArrayCallerManager;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.Subscription;
import cern.rbac.RbacService;
import cern.rbac.RbacUser;
import cern.rbac.RbacUserManager;
import cern.rbac.Token;
import cern.rbac.util.holder.MiddleTierRbaTokenHolder;
import cern.servicetools.ExceptionSender;


public class RdaJapcManager
{
	/**
	 * Setting a Data Delivery Mode to SubscriptionHandle object
	 *
	 * @param mode
	 *            the Data Delivery Mode either PUSH_MODE or PULL_MODE
	 * @param sh
	 *            subscription handler
	 * @throws ParameterException
	 */
	public static void setDataDeliveryMode(Mode mode, SubscriptionHandle sh) throws ParameterException 
	{
		if (mode.equals(Mode.INCA_SUB_PUSH) || mode.equals(Mode.RDA_SUB_PUSH))
		{
			sh.setDataDeliveryMode(SubscriptionConfigurator.PUSH_MODE);
		} 
		else if (mode.equals(Mode.INCA_SUB_PULL) || mode.equals(Mode.RDA_SUB_PULL)) 
		{
			sh.setDataDeliveryMode(SubscriptionConfigurator.PULL_MODE);
		} 
		else 
		{
			throw new ParameterException("Unknown mode for subscription");
		}
	}

	public static SubscriptionHandle startSubscription(Subscription subscriber, RdaListener valueListener)
			throws ParameterException 
	{
	    
	    System.out.println("start sub"); 
		String url = subscriber.getUrl();
		String selector = subscriber.getSelector();
		Mode mode = subscriber.getMode();

		Parameter p = ParameterFactory.newInstance().newParameter(url);

		Selector sl = SelectorFactory.newSelector(selector);

		SubscriptionHandle sh = p.createSubscription(sl, valueListener);

		  System.out.println(p.getDeviceName());
          System.out.println(p.getPropertyName());
          System.out.println(sl.getId());
          
		setDataDeliveryMode(mode, sh);
	      System.out.println(sh.getDataDeliveryMode()); 

		sh.startMonitoring();
        System.out.println("start monitoring"); 

		return sh;
	}

	public static <T extends Subscription, E extends RdaListener> void startArrayCallSubscription(List<T> subs, List<E> listeners)
			throws ParameterException
	{
		ParameterFactory fact = ParameterFactory.newInstance();
		String arCallId = ParameterArrayCallerManager.get()
				.generateArrayCallerId();
		Map<String, Object> addInfo = new HashMap<String, Object>();
		addInfo.put(ParameterCharacteristics.PARAMETER_CHARACTERISTIC_ARRAY_CALL_ID,arCallId);
		ParameterCharacteristics parChar = ParameterCharacteristicsFactory.getParameterCharacteristics(false, addInfo);
		T firstSub = subs.get(0);
		String selector = firstSub.getSelector();
		Selector sl = SelectorFactory.newSelector(selector);
		ArrayList<Parameter> params = new ArrayList<Parameter>();
		for (Subscription sub : subs) 
		{
			String url = sub.getUrl();
			Parameter p = fact.newParameter(url, parChar);
			params.add(p);
		}

		Iterator<Parameter> paramsIter = params.iterator();
		Iterator<T> subsIter = subs.iterator();
		Iterator<E> listenerIter = listeners.iterator();
		
		while (paramsIter.hasNext() && subsIter.hasNext()) 
		{
			Parameter parameter = paramsIter.next();
			RdaListener listener = listenerIter.next();
			SubscriptionHandle sh = parameter.createSubscription(sl, listener);
			Subscription subscriber = subsIter.next();
			Mode mode = subscriber.getMode();
			setDataDeliveryMode(mode, sh);
			sh.startMonitoring();
			listener.setSubscriptionHandle(sh);
		}
	}

	public static SubscriptionHandle startSecureSubscribe(RdaSecureSubscription subscriber, RdaSecureListener valueListener)
			throws ParameterException
	{

	    System.out.println("start secure subscribe");
		String userName = subscriber.getUserName();
		String password = subscriber.getPassword();
		 System.out.println(password + userName);
		int requiredTokenId = subscriber.getRequiredTokenId();
		 System.out.println(requiredTokenId);
		
        
        
        
        
        
        for ( RbacUser i : RbacService.getRbacUserList()) {

        }

        
		Token token = RbacUserManager.getRequredToken(userName, password,requiredTokenId, RbacService.getRbacUserList());
        
		 System.out.println("tekn" + token);
		 MiddleTierRbaTokenHolder.set(token.getRbaToken());
		SubscriptionHandle sh = null;
		try
		{
		    System.out.println("start sub");
		    
			sh = startSubscription(subscriber, valueListener);
		}
		catch (ParameterException e)
		{
			throw new ParameterException(e.getMessage(), e);
		} 
		finally
		{
		    MiddleTierRbaTokenHolder.clear();
		}
		

		return sh;
	}
	
	/**
	 * To start the subscription with RBAC when the token is created in the location.
	 */
    public static SubscriptionHandle startSecureSubscribeByLocation(RdaSecureSubscription subscriber, RdaSecureListener valueListener)
            throws ParameterException 
    {
        
        
        String userName = subscriber.getUserName();
        String locationName = subscriber.getLocationName();
        int requiredTokenId = subscriber.getRequiredTokenId();

        Token token = RbacUserManager.getRequiredToken(userName, locationName,
                requiredTokenId, RbacService.getRbacUserList());
        MiddleTierRbaTokenHolder.set(token.getRbaToken());
        SubscriptionHandle sh = null;
        try
        {
            sh = startSubscription(subscriber, valueListener);
        } 
        catch (ParameterException e) 
        {
            throw new ParameterException(e.getMessage(), e);
        } 
        finally
        {
            MiddleTierRbaTokenHolder.clear();
        }

        return sh;
        
    }	
}
