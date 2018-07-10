package cern.japc.japc2lv.multisub;

import java.util.concurrent.ConcurrentLinkedQueue;

import org.springframework.jmx.export.annotation.ManagedAttribute;
import org.springframework.jmx.export.annotation.ManagedOperation;
import org.springframework.jmx.export.annotation.ManagedResource;

/**
 * 
 * @author vshaipov
 */
@ManagedResource(objectName = "japcSub2LV:name=listenersManagerBean", 
    description = "The listeners manager describing all the info about its data listeners, "
            + "such as the url, selector, user name, application name and e.t.c")
public class ListenersManager 
{
    private ConcurrentLinkedQueue<DataListenerAbstract> japcListeners;

    /**
     * Counts a number of listeners in the listener manager
     * 
     * @return number of listeners in the listener manager
     */
    @ManagedOperation(description = "retrieves the total listners number belonging to one SubscriptionManager")
    public synchronized int countListeners() 
    {
        return japcListeners.size();
    }

    /**
     * Gets a queue of listeners registered in the listener manager
     * 
     * @return queue of listeners registered in the listener manager
     */
    public ConcurrentLinkedQueue<DataListenerAbstract> getJapcListeners() 
    {
        return japcListeners;
    }

    /**
     * Sets a queue of listeners to the listener manager
     * 
     * @param japcListeners
     */
    public void setJapcListeners(ConcurrentLinkedQueue<DataListenerAbstract> japcListeners)
    {
        this.japcListeners = japcListeners;
    }

    /**
     * Adds a listener to the listener manager
     * 
     * @param listener
     */
    public synchronized void addListener(DataListenerAbstract listener)
    {
        japcListeners.add(listener);
    }

    /**
     * Removes a listener form the listener manager
     * 
     * @param listener
     */
    public synchronized void removeListener(DataListenerAbstract listener) 
    {
        japcListeners.remove(listener);
    }

    /**
     * Searches for a data listener by subscriber filled with the url, selector, mode
     * 
     * @param newSubscriber subscriber
     * @return data listener or NULL in case it's not found
     */
    public synchronized DataListenerAbstract findListener(Subscription newSubscriber)
    {
        boolean belonging = false;
        for (DataListenerAbstract listener : japcListeners) 
        {
            belonging = listener.checkBelongingToDataListener(newSubscriber);
            if (belonging)
            {
                return listener;
            }
        }
        return null;
    }

    @ManagedAttribute(description = "Retrieves the summmary about all listeners which are contained by the Listener Manager")
    public String getAllListenersInfo() 
    {
        StringBuffer stringBuffer = new StringBuffer(37);
        for (DataListenerAbstract listener : japcListeners)
        {
            String listenerInfo = listener.toString();
            stringBuffer.append(listenerInfo);
            stringBuffer.append("-----------------------------------\n");
        }
        return stringBuffer.toString();
    }
}
