package cern.japc.japc2lv.multisub.rdasub;

import java.util.concurrent.ConcurrentLinkedQueue;
import cern.japc.core.AcquiredParameterValue;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;
/**
 *
 * @author vshaipov
 *
 */
public class RdaSecureSubscription extends RdaSubscription {
	private String password;
	private int requiredTokenId;
    //Because the protection could also be from location and it is needed in this case the location name
    //The only different between the two listeners is that one use password and the other location name.
    private String locationName = null; 

	public RdaSecureSubscription(SubscriptionPrototype subPrototype,
			ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend,
			String password, int requiredTokenId) {
		super(subPrototype, dataToSend);
		this.password = password;
		this.requiredTokenId = requiredTokenId;
		this.locationName = null;
		
		
		//  System.out.println("AppName: " + subPrototype.getAppName());
	      //  System.out.println("DataInfo: " +subPrototype.getDataInfo());
	       // System.out.println("Id: " + subPrototype.getId());
	        //System.out.println("MachineName: " + subPrototype.getMachineName());
	        //System.out.println("Selector: " + subPrototype.getSelector());
	        //System.out.println("SubInitTime: " + subPrototype.getSubInitTime());
	        //System.out.println("Url: " + subPrototype.getUrl());
	       // System.out.println("UserName: " + subPrototype.getUserName());
	       // System.out.println("OldVersion: " +subPrototype.isOldVersion());
	       // System.out.println("DataTypeCluster: " + subPrototype.getDataTypeCluster());
	       // System.out.println("DataTypeSimple: " + subPrototype.getDataTypeSimple());
	        //System.out.println("Mode: " + subPrototype.getMode());
	}

    public RdaSecureSubscription(SubscriptionPrototype subPrototype,
            ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend,
            int requiredTokenId, String locationName) {
        super(subPrototype, dataToSend);
        this.locationName = locationName;
        this.requiredTokenId = requiredTokenId;
        this.password = null;
        
      

//        System.out.println("AppName: " + subPrototype.getAppName());
//        System.out.println("DataInfo: " +subPrototype.getDataInfo());
//        System.out.println("Id: " + subPrototype.getId());
//        System.out.println("MachineName: " + subPrototype.getMachineName());
//        System.out.println("Selector: " + subPrototype.getSelector());
//        System.out.println("SubInitTime: " + subPrototype.getSubInitTime());
//        System.out.println("Url: " + subPrototype.getUrl());
//        System.out.println("UserName: " + subPrototype.getUserName());
//        System.out.println("OldVersion: " +subPrototype.isOldVersion());
//        System.out.println("DataTypeCluster: " + subPrototype.getDataTypeCluster());
//        System.out.println("DataTypeSimple: " + subPrototype.getDataTypeSimple());
//        System.out.println("Mode: " + subPrototype.getMode());
//        System.out.println("Data: " + subPrototype.getDataInfo());









    }
    
	@Override
	public String toString() {
		return super.toString() + "token ID - " + requiredTokenId + "\n";
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getRequiredTokenId() {
		return requiredTokenId;
	}

	public void setRequiredTokenId(int requiredTokenId) {
		this.requiredTokenId = requiredTokenId;
	}
	
	public String getLocationName()
	{
	    return locationName;
	}
	
	public void setLocationName(String location)
	{
	    this.locationName = location;
	}
}
