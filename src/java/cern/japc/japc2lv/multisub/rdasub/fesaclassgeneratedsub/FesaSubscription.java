//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import java.util.Observable;
//import java.util.concurrent.ConcurrentLinkedQueue;
//
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.Subscription;
//import cern.japc.japc2lv.multisub.SubscriptionPrototype;
///**
// * 
// * @author vshaipov
// *
// */
//public class FesaSubscription extends Subscription {
//	//TODO inject if it's possible
//	private static FesaApvBuilderFactory fesaApvBuilderFactory = new FesaApvBuilderFactory();
//	
//	protected String filterName;
//	protected String filterStrValue;
//	private String fieldName;
//	protected String propertyName;
//	protected String deviceName;
//
//	public FesaSubscription(SubscriptionPrototype subPrototype,
//			ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend, String filterName, String filterStrValue) {
//		super(subPrototype, dataToSend);
//		this.filterName = filterName;
//		this.filterStrValue = filterStrValue;
//		
//		String[] urlSpited = url.split("/");
//		deviceName = urlSpited[0].substring(5);
//		propertyName = urlSpited[1].split("#")[0];
//		if (url.split("#").length == 2) {
//			this.fieldName = url.split("#")[1];
//		}
//	}
//	
//	@Override
//	public String toString() {
//		String str = "url - " + url + "\n"
//			+ "selector - " + selector + "\n"
//			+ "filterName - " + filterName + "\n"
//			+ "filterValue - " + filterStrValue + "\n"
//			+ "userName - " + userName + "\n"
//			+ "appName - " + applicationName + "\n"
//			+ "clientMachineName - " + clientMachineName + "\n" 
//			+ "subscriber ID - " + subId + "\n";
//		return str;
//	}
//	
//	
//	//TODO review if the 4 parameter should be URL instead of fieldname
//	@Override
//	public void update(Observable o, Object apv) {
//		if (apv instanceof AcquiredParameterValue) {
//			AcquiredParameterValue apvCasted = (AcquiredParameterValue) apv;
//			FesaApvBuildable apvBuilder = fesaApvBuilderFactory.getApvBuilder(url);
//			AcquiredParameterValue fesaApv = apvBuilder.buildApv(apvCasted, propertyName, fieldName, fieldName, deviceName);
//			if (fesaApv != null){
//				dataToSend.add(fesaApv);
//			}
//		}
//	}
//	
//	/**
//	 * Retrieves a filter name of the subscriber
//	 * @return filter name - subscriber filter name
//	 */
//	public String getFilterName() {
//		return filterName;
//	}
//
//	/**
//	 * Sets a filter name of the subscriber
//	 * @param filterName - filter name
//	 */
//	public void setFilterName(String filterName) {
//		this.filterName = filterName;
//	}
//
//	/**
//	 * Retrieves a string representation of a filter value of the subscriber
//	 * @return string representation of a filter value
//	 */
//	public String getFilterStrValue() {
//		return filterStrValue;
//	}
//
//	/**
//	 * Sets a string representation of a filter value of the subscriber
//	 * @param filterStrValue - string representation of a filter value
//	 */
//	public void setFilterStrValue(String filterStrValue) {
//		this.filterStrValue = filterStrValue;
//	}
//
//	/**
//	 * Retrieves a field name of the subscriber
//	 * @return field name - subscriber filter name
//	 */
//	public String getFieldName() {
//		return fieldName;
//	}
//
//	/**
//	 * Sets a field name of the subscriber
//	 * @param fieldName - field name
//	 */
//	public void setFieldName(String fieldName) {
//		this.fieldName = fieldName;
//	}
//
//	/**
//	 * Retrieves a property name of the subscriber
//	 * @return property name - subscriber property name
//	 */
//	public String getPropertyName() {
//		return propertyName;
//	}
//
//	/**
//	 * Sets a property name of the subscriber
//	 * @param propertyName - subscriber property name, the same as in the JAPC terms - deviceName/propertyName#fieldName 
//	 */
//	public void setPropertyName(String propertyName) {
//		this.propertyName = propertyName;
//	}
//
//	/**
//	 * Retrieves a device name of the subscriber, the same as in the JAPC terms - deviceName/propertyName#fieldName
//	 * @return device name
//	 */
//	public String getDeviceName() {
//		return deviceName;
//	}
//
//	/**
//	 * Sets a device name of the subscriber, the same as in the JAPC terms - deviceName/propertyName#fieldName
//	 * @param deviceName - subscriber device name
//	 */
//	public void setDeviceName(String deviceName) {
//		this.deviceName = deviceName;
//	}
//
//	/**
//	 * Retrieves a Mode of the subscriber 
//	 * @see {@link Mode}
//	 */
//	@Override
//    public Mode getMode() {
//		return mode;
//	}
//
//	/**
//	 * Sets a Mode of the subscriber 
//	 * @see {@link Mode}
//	 */
//	@Override
//    public void setMode(Mode mode) {
//		this.mode = mode;
//	}
//}
