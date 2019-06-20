//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import java.util.concurrent.ConcurrentLinkedQueue;
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.SubscriptionPrototype;
//import cern.rbac.RbacService;
//import cern.rbac.Token;
//
///**
// * This class is for subscribing with RBAC protection and and filter in the subscription.
// * 
// * @author adediosf
// */
//public class FesaSecureSubscription extends FesaSubscription 
//{
//	/**
//	 * user password for creating a RBAC token
//	 */
//	private String password;
//	
//	/**
//     * The location name where the token was created 
//     * The only different between the two listeners is that one use password and the other location name.
//     */
//    private String locationName;
//    
//	/**
//	 * a token ID, serves for obtaining the token created from
//	 * {@link RbacService}
//	 *
//	 * @see RbacService#getRbacUserList()
//	 */
//	private int requiredTokenId;
//
//	/**
//	 * Initializes a complete newly created FESA Secure Subscriber object
//	 *
//	 * @param url
//	 *            - JAPC url to be subscribed -
//	 *            'deviceName/propertyName#fieldName'
//	 * @param subId
//	 *            - ID of the subscriber in {@link RbacService}
//	 * @param clientMachineName
//	 *            - machine name which requests a subscriber of type
//	 *            {@link FesaSecureSubscriber}
//	 * @param applicationName
//	 *            - client application name which requests a subscriber of type
//	 *            {@link FesaSecureSubscriber}
//	 * @param userName
//	 *            - user name who requests a subscriber of type
//	 *            {@link FesaSecureSubscriber}
//	 * @param selector
//	 *            - JAPC selector
//	 * @param mode
//	 *            - JAPC mode of {@link Mode} type
//	 * @param dataToSend
//	 *            - queue storing objects of {@link AcquiredParameterValue}
//	 *            type, this queue fills with data up while subscribing to the
//	 *            url with the selector and the mode
//	 * @param filterName
//	 *            - name of device filter
//	 * @param filterStrValue
//	 *            - value of filter converted to {@link String}
//	 * @param login
//	 *            - user login for creating a RBAC token
//	 * @param password
//	 *            - user password for creating a RBAC token
//	 * @param locationName
//	 *            - location name where the token was created 
//	 * @param requiredTokenId
//	 *            - RBAC token ID is used for searching a token created in
//	 *            {@link RbacService}
//	 * @param subInitTime
//	 *            - the time of the subscriber instance instantiation
//	 */
//	public FesaSecureSubscription(SubscriptionPrototype subPrototype,
//			ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend,
//			String filterName, String filterStrValue, String password, int requiredTokenId) {
//		super(subPrototype, dataToSend, filterName, filterStrValue);
//		this.password = password;
//		this.requiredTokenId = requiredTokenId;
//		this.locationName = null;
//	}
//	
//    /**
//     * It's the constructor when the token was created by location instead of login&password
//     * @param subPrototype
//     * @param dataToSend
//     * @param filterName
//     * @param filterStrValue
//     * @param requiredTokenId
//     * @param password
//     */
//    public FesaSecureSubscription(SubscriptionPrototype subPrototype,ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend,
//            String filterName, String filterStrValue, int requiredTokenId, String locationName) 
//    {
//        super(subPrototype, dataToSend, filterName, filterStrValue);
//        this.password = null;
//        this.requiredTokenId = requiredTokenId;
//        this.locationName = locationName;
//    }
//
//	@Override
//	public String toString() 
//	{
//		return super.toString() +
//			"login - " + userName + "\n" +
//			"token ID - " + requiredTokenId + "\n";
//	}
//
//
//	/**
//	 * Retrieving a password of the subscriber
//	 *
//	 * @return password
//	 */
//	public String getPassword()
//	{
//		return password;
//	}
//
//	/**
//	 * Sets a password to the subscriber
//	 *
//	 * @param password
//	 *            - password is normally used for creating a FESA secure
//	 *            subscriber
//	 */
//	public void setPassword(String password) 
//	{
//		this.password = password;
//	}
//
//	/**
//	 * Retrieves a required token ID. For creating a fesa secure subscription a
//	 * token object of {@link Token} type is needed. The token has its ID. There
//	 * for the ID required for looking for a token object which was created by
//	 * {@link RbacService} class before the fesa secure subscriber
//	 *
//	 * @return required token ID.
//	 */
//	public int getRequiredTokenId()
//	{
//		return requiredTokenId;
//	}
//
//	/**
//	 * Sets a required token ID.
//	 *
//	 * @param requiredTokenId
//	 * @see #getRequiredTokenId()
//	 */
//	public void setRequiredTokenId(int requiredTokenId)
//	{
//		this.requiredTokenId = requiredTokenId;
//	}
//	
//	/**
//	 * Retrieve the locationName of the token
//	 * @return locationName
//	 */
//	public String getLocationName()
//	{
//	    return locationName;
//	}
//	
//	/** 
//	 * Set the location name
//	 * @param location locationName
//	 */
//	public void setLocationName(String location)
//	{
//	    this.locationName = location;
//	}
//
//}
