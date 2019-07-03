package cern.japc.japc2lv.multisub.rdasub;

import java.util.Observer;

import cern.japc.core.ParameterException;
import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
import cern.japc.japc2lv.multisub.Subscription;

public class RdaSecureListener extends RdaListener {
    private final RdaSecureSubscription subscription;
    protected String password;
    protected long requiredTokenId;
    //Because the protection could also be from location and it is needed in this case the locationname
    //The only different between the two listeners is that one use password and the other location name.
    protected String locationName = null; 

    public RdaSecureListener(RdaSecureSubscription subscription, SubscriberPropertiesComparable propertiesComparator) {
        super(subscription, propertiesComparator);
        this.subscription = subscription;
        this.password = subscription.getPassword();
        this.requiredTokenId = subscription.getRequiredTokenId();
        this.locationName = subscription.getLocationName();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getRequiredTokenId() {
        return requiredTokenId;
    }

    public void setRequiredTokenId(long requiredTokenId) {
        this.requiredTokenId = requiredTokenId;
    }
    
    public String getLocationName()
    {
        return locationName;
    }
    
    /** 
     * To check if there is authentication by location
     * @return true if it is authenticate by location, false if it is by login
     */
    public boolean isAuthenticateByLocation() 
    {
        if(locationName == null)
        {
            return false;
        }
        return true;
    }

    @Override
    public boolean checkBelongingToDataListener(Subscription subscription1) {
        Class<? extends Subscription> subscriptionClass = subscription1.getClass();
        if (subscriptionClass.equals(RdaSecureSubscription.class)) {
            RdaSecureSubscription sub = (RdaSecureSubscription) subscription1;
            if(!isAuthenticateByLocation())
            {
                return propertiesComparator.checkBelongingToJapcSecureSubscriberListener(this, sub);
            }
            else 
            {
                return propertiesComparator.checkBelongingToJapcSecureByLocationSubscriberListener(this, sub);
            }
        } else {
            return false;
        }
    }

    @Override
    public void activate() throws ParameterException {
        System.out.println("ACTIVATION OF SECURE RDA SUB");
        if (sh == null) {
            if(!isAuthenticateByLocation())
            {
                System.out.println("not auth by location");
                sh = RdaJapcManager.startSecureSubscribe(subscription, this);
            }
            else 
            {
                System.out.println("ayth by locaiton");
                sh = RdaJapcManager.startSecureSubscribeByLocation(subscription, this);
            }
        }
    }

    private boolean checkCurrentHierarchyLevelProperties(RdaSecureSubscription subs) {
        String user = subs.getUserName();
        long tokenId = subs.getRequiredTokenId();

        if(isAuthenticateByLocation()) 
        {
            String location = subs.getLocationName();
            return (this.userName.equals(user) && this.locationName.equals(location) && this.requiredTokenId == tokenId);            
        }
        else 
        {
            String pass = subs.getPassword();
            return (this.userName.equals(user) && this.password.equals(pass) && this.requiredTokenId == tokenId);
        }
    }

    @Override
    public synchronized void addObserver(Observer newSubscription) {
        if (newSubscription instanceof RdaSecureSubscription) {
            RdaSecureSubscription subscriptionCasted = (RdaSecureSubscription) newSubscription;
            boolean belongingToListner = checkCurrentHierarchyLevelProperties(subscriptionCasted);
            if (belongingToListner) {
                super.addObserver(newSubscription);
            } else {
                throw new IllegalArgumentException("Secure Subscription " + newSubscription
                        + " cannot subscribe to the listener" + this.toString());
            }
        } else {
            throw new IllegalArgumentException(newSubscription.getClass() + " cannot be an observer for "
                    + this.getClass());
        }
    }

    @Override
    public synchronized void deleteObserver(Observer subs) {
        if (subs instanceof RdaSecureSubscription) {
            RdaSecureSubscription subscriptionCasted = (RdaSecureSubscription) subs;
            boolean belongingToListner = checkCurrentHierarchyLevelProperties(subscriptionCasted);
            if (belongingToListner) {
                super.deleteObserver(subs);
            }

            int observersNumber = countObservers();
            if (observersNumber == 0) {
                diactivate();
            }
        } else {
            throw new IllegalArgumentException("Secure Subscription " + subs
                    + " cannot be deleted from the listener" + this.toString());
        }
    }
}
