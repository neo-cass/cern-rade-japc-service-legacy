package cern.japc.japc2lv.multisub;

import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.blm.BlmIntegrationTime;
import cern.japc.japc2lv.multisub.blm.BlmListener;
import cern.japc.japc2lv.multisub.blm.BlmSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaListenerAbstract;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureListenerAbstract;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSubscription;


public class SubscriberPropertiesComparator implements	SubscriberPropertiesComparable 
{

	@Override
	public boolean checkBelongingToJapcSubscriberListener(RdaListener japcListener, RdaSubscription subscriber)
	{
		String listenerUrl = japcListener.getUrl();
		String listenerSelector = japcListener.getSelector();
		Mode listenerMode = japcListener.getMode();

		String url = subscriber.getUrl();
		String selector = subscriber.getSelector();
		Mode mode = subscriber.getMode();

		if (listenerUrl.equals(url) && listenerSelector.equals(selector) && listenerMode.equals(mode)) 
		{
			return true;
		} 
		else 
		{
			return false;
		}
	}

	@Override
	public boolean checkBelongingToJapcSecureSubscriberListener(RdaSecureListener listener, RdaSecureSubscription subscriber) 
	{
		String listenerUserName = listener.getUserName();
		String listenerPassword = listener.getPassword();
		long listenerRequiredTokenId = listener.getRequiredTokenId();
		String userName = subscriber.getUserName();
		String password = subscriber.getPassword();
		long requiredTokenId = subscriber.getRequiredTokenId();
		boolean belongigToJapcSubListener = checkBelongingToJapcSubscriberListener(listener, subscriber);
		if (belongigToJapcSubListener && listenerUserName.equals(userName)
				&& listenerPassword.equals(password) && listenerRequiredTokenId == requiredTokenId)
		{
			return true;
		} 
		else
		{
			return false;
		}
	}

	/**
	 * Check if the subscription belongs to the listener specified. 
	 * In this case, it is check the location name instead the password.
	 */
    @Override
    public boolean checkBelongingToJapcSecureByLocationSubscriberListener(RdaSecureListener listener, RdaSecureSubscription subscriber) 
    {
        String listenerUserName = listener.getUserName();
        String listenerLocationName = listener.getLocationName();
        long listenerRequiredTokenId = listener.getRequiredTokenId();
        String userName = subscriber.getUserName();
        String locationName = subscriber.getLocationName();
        long requiredTokenId = subscriber.getRequiredTokenId();
        boolean belongigToJapcSubListener = checkBelongingToJapcSubscriberListener(
                listener, subscriber);
        if (belongigToJapcSubListener && listenerUserName.equals(userName)&& listenerLocationName.equals(locationName)
                && listenerRequiredTokenId == requiredTokenId)
        {
            return true;
        } 
        else 
        {
            return false;
        }
    }
	
//	@Override
//	public boolean checkBelongingToFesaSecureSubscriberListener(
//			FesaSecureListenerAbstract listener,
//			FesaSecureSubscription subscriber) {
//		String listenerLogin = listener.getLogin();
//		String listenerPassword = listener.getPassword();
//		long listenerRequiredTokenId = listener.getRequiredTokenId();
//		String login = subscriber.getUserName();
//		String password = subscriber.getPassword();
//		long requiredTokenId = subscriber.getRequiredTokenId();
//		boolean belongigToFesaSubListener = checkBelongingToFesaSubscriberListener(
//				listener, subscriber);
//		if (belongigToFesaSubListener && listenerLogin.equals(login)
//				&& listenerPassword.equals(password)
//				&& listenerRequiredTokenId == requiredTokenId) {
//			return true;
//		} else {
//			return false;
//		}
//	}

	/**
     * Check if the subscription belongs to the listener specified. 
     * In this case, it is check the location name instead the password.
     */
//    @Override
//    public boolean checkBelongingToFesaSecureByLocationSubscriberListener(FesaSecureListenerAbstract listener,
//            FesaSecureSubscription subscriber) 
//    {
//        String listenerLogin = listener.getLogin();
//        String listenerLocationName = listener.getLocationName();
//        long listenerRequiredTokenId = listener.getRequiredTokenId();
//        String login = subscriber.getUserName();
//        String locationName = subscriber.getLocationName();
//        long requiredTokenId = subscriber.getRequiredTokenId();
//        boolean belongigToFesaSubListener = checkBelongingToFesaSubscriberListener(
//                listener, subscriber);
//        if (belongigToFesaSubListener && listenerLogin.equals(login)
//                && listenerLocationName.equals(locationName)&& listenerRequiredTokenId == requiredTokenId)
//        {
//            return true;
//        }
//        else
//        {
//            return false;
//        }
//    }
	
//	@Override
//	public boolean checkBelongingToFesaSubscriberListener(FesaListenerAbstract listener, FesaSubscription subscriber)
//	{
//		String listenerFilterName = listener.getFilterName();
//		String listenerFilterStrValue = listener.getFilterStrValue();
//		Mode listenerMode = listener.getMode();
//		String listenerSelector = listener.getSelector();
//		String listenerUrl = listener.getUrl();
//
//		String filterName = subscriber.getFilterName();
//		String filterStrValue = subscriber.getFilterStrValue();
//		Mode mode = subscriber.getMode();
//		String selector = subscriber.getSelector();
//		String url = subscriber.getUrl();
//
//		if (listenerFilterName.equals(filterName)
//				&& listenerFilterStrValue.equals(filterStrValue)
//				&& listenerMode.equals(mode)
//				&& listenerSelector.equals(selector) && listenerUrl.equals(url)) 
//		{
//			return true;
//		}
//		else
//		{
//			return false;
//		}
//	}

	@Override
	public boolean checkBelongingToBlmSubscriberListener(BlmListener listener, BlmSubscription subscriber) 
	{
		String listenerUrl = listener.getUrl();
		BlmIntegrationTime listenerIntegrationTime = listener
				.getIntegrationTime();
		String url = subscriber.getUrl();
		BlmIntegrationTime integrationTime = subscriber.getIntegrationTime();
		if (listenerUrl.equals(url)	&& listenerIntegrationTime.equals(integrationTime))
		{
			return true;
		} 
		else
		{
			return false;
		}
	}

	@Override
	public boolean checkBelongingToDipSubscriberListener(DataListenerAbstract listener, Subscription subscriber)
	{	
		return false;
	}
}
