//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import java.util.Observer;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.DipException;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
//import cern.japc.japc2lv.multisub.rdasub.RdaListenerAbstract;
//
///**
// * This is an abstract class defining a basic behavior for all FESA Listeners
// *
// * @author vshaipov
// */
//public abstract class FesaListenerAbstract extends RdaListenerAbstract 
//{
//    private final static Logger LOGGER = LoggerFactory.getLogger(FesaListenerAbstract.class);
//    /**
//     * filter name of a FESA device
//     */
//    protected String filterName;
//    /**
//     * filter value converted to the type of String
//     */
//    protected String filterStrValue;
//    /**
//     * filed name in the JAPC terms - device/property#<b>fieldName</b>
//     */
//    protected String fieldName;
//    /**
//     * property name in the JAPC terms - device/<b>propertyName</b>#fieldName
//     */
//    protected String propertyName;
//    /**
//     * device name in the JAPC terms - <b>deviceName</b>/propertyName#fieldName
//     */
//    protected String deviceName;
//    /**
//     * FESA subscriber
//     *
//     * @see {@link FesaSubscriber}
//     */
//    protected FesaSubscription fesaSubscription;
//
//    @Override
//    public String toString() 
//    {
//        return super.toString() + "filterName - " + filterName + "\n" + "filterValue - " + filterStrValue + "\n";
//    }
//
//    /**
//     * Initializes a newly created FESA Listener object
//     *
//     * @param fesaSubscriber - FESA subscriber objects containing fields which allow to the subscriber to subscribe to
//     *            the listener
//     * @param propertiesComparator - contains a list of methods checking whether a subscriber belongs to the listener
//     */
//    public FesaListenerAbstract(FesaSubscription fesaSubscription, SubscriberPropertiesComparable propertiesComparator) 
//    {
//        super(fesaSubscription, propertiesComparator);
//        this.fesaSubscription = fesaSubscription;
//        this.filterName = fesaSubscription.getFilterName();
//        this.filterStrValue = fesaSubscription.getFilterStrValue();
//
//        String[] urlSpited = url.split("/");
//        deviceName = urlSpited[0].substring(5);
//        propertyName = urlSpited[1].split("#")[0];
//        if (url.split("#").length == 2) 
//        {
//            this.fieldName = url.split("#")[1];
//        }
//    }
//
//    /**
//     * This method checks the correspondence of the url, selector, mode, {@link #filterName} and {@link #filterStrValue}
//     * of the FESA listener and a subscriber, which is a method argument
//     *
//     * @param subscriber - FESA subscriber
//     * @return TRUE if the url, selector, mode, {@link #filterName} and {@link #filterStrValue} of the subscriber equal
//     *         to the same fields of the FESA listener respectevly
//     * @see {@link FesaSubscriber}
//     */
//    private boolean checkCurrentHierarchyLevelProperties(FesaSubscription subscription) 
//    {
//		String urlStr = subscription.getUrl();
//		String selectorStr = subscription.getSelector();
//		Mode modeStr = subscription.getMode();
//		String filterNameStr = subscription.getFilterName();
//		String filterStrValueStr = subscription.getFilterStrValue();
//
//		return (this.url.equals(urlStr) && this.selector.equals(selectorStr)
//				&& this.mode.equals(modeStr) && this.filterName.equals(filterNameStr)
//				&& this.filterStrValue.equals(filterStrValueStr));
//	}
//
//    /**
//     * Adds an observer, which is an instance of {@link FesaSubscriber} or one of the class extended from it, to the the
//     * listener
//     *
//     * @param newSubscriber - a subscriber of {@link FesaSubscriber} type
//     * @throws IllegalArgumentException if the observer isn't an instance of {@link FesaSubscriber} or if the observer
//     *             has different key properties from the listener ones
//     * @see java.util.Observable#addObserver(java.util.Observer)
//     */
//    @Override
//    public synchronized void addObserver(Observer newSubscriber) 
//    {
//        if (newSubscriber instanceof FesaSubscription)
//        {
//            
//            FesaSubscription subscriberCasted = (FesaSubscription) newSubscriber;
//            boolean belongingToListner = checkCurrentHierarchyLevelProperties(subscriberCasted);
//            if (belongingToListner)
//            {
//                super.addObserver(newSubscriber);
//            } 
//            else 
//            {
//                throw new IllegalArgumentException("Subscriber " + newSubscriber + " cannot subscribe to the listener"
//                        + this.toString());
//            }
//        } 
//        else
//        {
//            throw new IllegalArgumentException(newSubscriber.getClass() + " cannot be an observer for "
//                    + this.getClass());
//        }
//    }
//
//    /**
//     * Deletes an observer which is an instance of {@link FesaSubscriber} to the the listener
//     *
//     * @param subscriber - a subscriber of {@link FesaSubscriber} type
//     * @throws IllegalArgumentException if the observer has different key properties from the listener ones
//     * @see java.util.Observable#deleteObserver(java.util.Observer)
//     */
//    @Override
//    public synchronized void deleteObserver(Observer subscriber)
//    {
//        if (subscriber instanceof FesaSubscription)
//        {
//            FesaSubscription subscriberCasted = (FesaSubscription) subscriber;
//            boolean belongingToListner = checkCurrentHierarchyLevelProperties(subscriberCasted);
//            if (belongingToListner) 
//            {
//                super.deleteObserver(subscriber);
//            }
//
//            int observersNumber = countObservers();
//            if (observersNumber == 0)
//            {
//                try 
//                {
//                    diactivate();
//                } 
//                catch (DipException e)
//                {
//                    LOGGER.error(e.getMessage());
//                }
//            }
//        } 
//        else
//        {
//            throw new IllegalArgumentException("Subscriber " + subscriber + " cannot be deleted from the listener"
//                    + this.toString());
//        }
//    }
//
//    /**
//     * Retrieves a field name of the subscriber, in the JAPC terms - deviceName/propertyName#<b>fieldName</b>
//     *
//     * @return field name - subscriber property name
//     * @see FesaListenerAbstract#fieldName
//     */
//    public String getFieldName()
//    {
//        return fieldName;
//    }
//
//    /**
//     * Sets a field name of the subscriber, in the JAPC terms - deviceName/propertyName#<b>fieldName</b>
//     *
//     * @param fieldName - subscriber filed name
//     */
//    public void setFieldName(String fieldName) 
//    {
//        this.fieldName = fieldName;
//    }
//
//    /**
//     * Retrieves a filter name of the subscriber, in the JAPC terms - deviceName/propertyName#<b>fieldName</b>
//     *
//     * @return subscriber filter name
//     * @see #filterName
//     */
//    public String getFilterName()
//    {
//        return filterName;
//    }
//
//    /**
//     * Sets a filter name of the subscriber
//     *
//     * @param filterName - subscriber filter name
//     * @see #filterName
//     */
//    public void setFilterName(String filterName)
//    {
//        this.filterName = filterName;
//    }
//
//    /**
//     * Retrieves a filter value of the subscriber in the type of {@link String}
//     *
//     * @return string representation of the subscriber filter value
//     * @see #filterStrValue
//     */
//    public String getFilterStrValue()
//    {
//        return filterStrValue;
//    }
//
//    /**
//     * Sets a filter value in the type of {@link String} of the subscriber
//     *
//     * @param filterStrValue - subscriber filter value in the type of {@link String}
//     * @see #filterStrValue
//     */
//    public void setFilterStrValue(String filterStrValue) 
//    {
//        this.filterStrValue = filterStrValue;
//    }
//
//    /**
//     * Retrieves a property name of the subscriber, in the JAPC terms - deviceName/<b>propertyName</b>#fieldName
//     *
//     * @return property name
//     * @see #propertyName
//     */
//    public String getPropertyName() 
//    {
//        return propertyName;
//    }
//
//    /**
//     * Sets a property name of the subscriber, in the JAPC terms - deviceName/<b>propertyName</b>#fieldName
//     *
//     * @param propertyName - subscriber property name
//     * @see #propertyName
//     */
//    public void setPropertyName(String propertyName) 
//    {
//        this.propertyName = propertyName;
//    }
//
//    /**
//     * Retrieves a device name of the subscriber, in the JAPC terms - <b>deviceName</b>/propertyName#fieldName
//     *
//     * @return device name - device name of the subscriber
//     * @see #deviceName
//     */
//    public String getDeviceName() 
//    {
//        return deviceName;
//    }
//
//    /**
//     * Sets a device name of the subscriber, in the JAPC terms - <b>deviceName</b>/propertyName#fieldName
//     *
//     * @param deviceName - subscriber device name
//     * @see #deviceName
//     */
//    public void setDeviceName(String deviceName) 
//    {
//        this.deviceName = deviceName;
//    }
//}
