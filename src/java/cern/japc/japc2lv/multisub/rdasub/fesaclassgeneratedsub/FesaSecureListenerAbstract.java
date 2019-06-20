//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import java.util.Observer;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import cern.japc.japc2lv.multisub.DipException;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
//import cern.japc.japc2lv.multisub.Subscription;
//
//public abstract class FesaSecureListenerAbstract extends FesaListenerAbstract
//{
//	protected String login;
//	protected String password;
//	//For token by location secure subscription
//    //The only different between the two listeners is that one use password and the other location name.
//	protected String locationName = null;
//	protected int requiredTokenId;
//	private final static Logger LOGGER = LoggerFactory.getLogger(FesaSecureListenerAbstract.class);
//
//	public FesaSecureListenerAbstract(FesaSecureSubscription fesaSubscription,SubscriberPropertiesComparable propertiesComparator)
//	{
//		super(fesaSubscription, propertiesComparator);
//		this.login = fesaSubscription.getUserName();
//		this.password = fesaSubscription.getPassword();
//		this.requiredTokenId = fesaSubscription.getRequiredTokenId();
//		this.locationName = fesaSubscription.getLocationName();
//	}
//	
//    
//    /** 
//     * To check if there is authentication by location
//     * @return true if it is authenticate by location, false if it is by login
//     */
//    public boolean isAuthenticateByLocation() 
//    {
//        if(locationName == null)
//        {
//            return false;
//        }
//        return true;
//    }
//
//
//	@Override
//	public String toString()
//	{
//		String str = super.toString() + "login - " + login + "\n" +
//			"token ID - " + requiredTokenId + "\n";
//		return str;
//	}
//
//	@Override
//	public boolean checkBelongingToDataListener(Subscription subscriber)
//	{
//		Class<? extends Subscription> subscriberClass = subscriber
//				.getClass();
//		if (subscriberClass.equals(FesaSecureSubscription.class)) 
//		{
//			FesaSecureSubscription sub = (FesaSecureSubscription) subscriber;
//			if(!isAuthenticateByLocation()) 
//			{			
//			    return propertiesComparator.checkBelongingToFesaSecureSubscriberListener(this, sub);			    
//			}
//			else
//			{
//			    return propertiesComparator.checkBelongingToFesaSecureByLocationSubscriberListener(this, sub);
//			}
//		} 
//		else
//		{
//			return false;
//		}
//	}
//
//	private boolean checkCurrentHierarchyLevelProperties(FesaSecureSubscription subscriber) 
//	{
//		String user = subscriber.getUserName();
//		long tokenId = subscriber.getRequiredTokenId();
//		
//		if(!isAuthenticateByLocation())
//		{
//		      String pass = subscriber.getPassword();
//   	          return (this.login.equals(user) && this.password.equals(pass)
//		                && this.requiredTokenId == tokenId);
//		}
//		else 
//		{
//		    String location = subscriber.getLocationName();
//		      return (this.login.equals(user) && this.locationName.equals(location)
//		                && this.requiredTokenId == tokenId);
//		}
//	}
//
//	@Override
//	public synchronized void addObserver(Observer newSubscription)
//	{
//		if (newSubscription instanceof FesaSecureSubscription) 
//		{
//			FesaSecureSubscription subscriberCasted = (FesaSecureSubscription) newSubscription;
//			boolean belongingToListner = checkCurrentHierarchyLevelProperties(subscriberCasted);
//			if (belongingToListner)
//			{
//				super.addObserver(newSubscription);
//			} 
//			else
//			{
//				throw new IllegalArgumentException("Subscriber "
//						+ newSubscription + " cannot subscribe to the listener"
//						+ this.toString());
//			}
//		}
//		else 
//		{
//			throw new IllegalArgumentException(newSubscription.getClass()
//					+ " cannot be an observer for " + this.getClass());
//		}
//	}
//
//	@Override
//	public synchronized void deleteObserver(Observer subscriber) 
//	{
//		if (subscriber instanceof FesaSecureSubscription)
//		{
//			FesaSecureSubscription subscriberCasted = (FesaSecureSubscription) subscriber;
//			boolean belongingToListner = checkCurrentHierarchyLevelProperties(subscriberCasted);
//			if (belongingToListner)
//			{
//				super.deleteObserver(subscriber);
//			}
//
//			int observersNumber = countObservers();
//			if (observersNumber == 0) 
//			{
//				try
//				{
//					diactivate();
//				} 
//				catch (DipException e)
//				{
//				    LOGGER.error(e.getMessage());
//				}
//			}
//		} 
//		else 
//		{
//			throw new IllegalArgumentException("Subscriber " + subscriber
//					+ " cannot be deleted from the listener" + this.toString());
//		}
//	}
//
//	public String getLogin()
//	{
//		return login;
//	}
//
//	public void setLogin(String login)
//	{
//		this.login = login;
//	}
//
//	public String getPassword()
//	{
//		return password;
//	}
//
//	public void setPassword(String password)
//	{
//		this.password = password;
//	}
//
//	public int getRequiredTokenId() 
//	{
//		return requiredTokenId;
//	}
//
//	public void setRequiredTokenId(int requiredTokenId)
//	{
//		this.requiredTokenId = requiredTokenId;
//	}
//	
//	public String getLocationName()
//	{
//	    return locationName;
//	}
//	
//	public void setLocationName(String locationName)
//	{
//	    this.locationName = locationName;
//	}
//}
