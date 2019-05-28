package cern.japc.japc2lv.multisub.rdasub;

import java.util.Observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.ParameterException;
import cern.japc.core.ParameterValueListener;
import cern.japc.core.SubscriptionHandle;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.DataListenerAbstract;
import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
import cern.japc.japc2lv.multisub.Subscription;

/**
 * Abtsract class for extend the Rda and Fesa Listeners
 * 
 * @author adediosf
 */
public abstract class RdaListenerAbstract extends DataListenerAbstract implements ParameterValueListener
{

    private static final Logger LOGGER = LoggerFactory.getLogger(RdaListenerAbstract.class);
	protected String url;
	protected String selector;
	protected Mode mode;
	protected SubscriptionHandle sh;
	protected String appName;
	protected String userName;
	protected AcquiredParameterValue lastvalue = null;

    public RdaListenerAbstract(Subscription subscriber,
			SubscriberPropertiesComparable propertiesComparator)
    {
		super(propertiesComparator);
		this.url = subscriber.getUrl();
		this.selector = subscriber.getSelector();
		this.mode = subscriber.getMode();
		this.appName = subscriber.getApplicationName();
		this.userName = subscriber.getUserName();
	}

	/**
	 * Prints out a string containing of <br>
	 * url - yourUrl</br> selector - yourSelector<br>
	 * mode - yourMode<br>
	 *
	 * mode of type {@link Mode}
	 */
	@Override
	public String toString() 
	{
		String str = "url - " + url + "\n" + "selector - " + selector + "\n"
				+ "mode - " + mode.toString() + "\n" + "appName - " + appName
				+ "\n" + "userName - " + userName + "\n";
		return str;
	}

	/**
	 * Retrieves an application name of the listener
	 *
	 * @return application name
	 */
	public String getAppName()
	{
		return appName;
	}

	/**
	 * Retrieves a user name of the listener
	 *
	 * @return user name
	 */
	public String getUserName()
	{
		return userName;
	}

	/**
	 * Retrieves a url of the listener
	 *
	 * @return url
	 */
	public String getUrl()
	{
		return url;
	}

	/**
	 * Retrieves a selector of the listener
	 *
	 * @return url
	 */
	public String getSelector() 
	{
		return selector;
	}

	/**
	 * Retrieves a mode of the listener
	 *
	 * @return mode of type {@link Mode}
	 */
	public Mode getMode() 
	{
		return mode;
	}

	/**
	 * Retrieves a subscription handle of the listener
	 *
	 * @return subscription handle of {@link SubscriptionHandle} type
	 */
	public SubscriptionHandle getSubscriptionHandle() 
	{
		return sh;
	}

	/**
	 * Sets a subscription handle of the listener
	 *
	 * @param sh
	 *            subscription handle
	 */
	public void setSubscriptionHandle(SubscriptionHandle sh) 
	{
		this.sh = sh;
	}

	@Override
	public void exceptionOccured(String arg0, String arg1, ParameterException ex) 
	{
	    LOGGER.error("ParamName: " + arg0 + " Error: " + arg1);
	    LOGGER.error("Message: " + ex.getMessage() + " StackTrace: " + ex.getStackTrace());
	}

	@Override
	public void valueReceived(String arg0, AcquiredParameterValue apv)
	{
		lastvalue = apv;
		setChanged();
		notifyObservers(apv);
	}

    @Override
    public synchronized void addObserver(Observer o)
    {
        

        if (lastvalue != null) {            
            o.update(this, lastvalue);
        }

        super.addObserver(o);
    }
}
