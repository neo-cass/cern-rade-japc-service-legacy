/*package cern.japc.japc2lv.multisub.blm;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.ParameterException;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
import cern.japc.japc2lv.multisub.SubscriberPropertiesComparator;
import cern.japc.japc2lv.multisub.Subscription;
import cern.japc.japc2lv.multisub.SubscriptionPrototype;
import cern.lhc.concentration.blm.transform.MessageReader;
import cern.lhc.concentration.blm.transform.MessageValue;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;


@RunWith(MockitoJUnitRunner.class)
public class BlmListenerTest {
    private BlmIntegrationTime integrationTime = BlmIntegrationTime.UNKNOWN;
    
    private String connectionId = "125";
    private BlmListener blmListener;
    @Mock
    private BlmSubscription blmSubscriberMocked;
    @Mock
    private MessageValue messageValueMocked;    
    @Mock 
    private MessageReader messageReader;

    private BlmSubscription createSubcription() {
        ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
        Mode mode = Mode.RDA_SUB_PUSH;
        String subInitTime = "1:2:2";
        DataContainer dataTypeCluster = null;
        DataCluster dataTypeSimple = null;
        String dataInfo = "all";
        BlmIntegrationTime integrationTime = BlmIntegrationTime.MS_10;
        String blmUrl = BlmUrl.BLM_URL.getBlmUrl();

        SubscriptionPrototype subPrototype = new SubscriptionPrototype(blmUrl, integrationTime.toString(), mode,
                "127.0.0.0", 0, "someApp", "User", subInitTime, dataTypeCluster, dataTypeSimple, dataInfo, true,connectionId);

        BlmSubscription blmSubscriber = new BlmSubscription(subPrototype, dataToSend);
        return blmSubscriber;
    }

    private BlmListener createBlmListener(BlmSubscription blmSubscriber) {
        SubscriberPropertiesComparable comparator = new SubscriberPropertiesComparator();
        blmListener = new BlmListener(blmSubscriber, comparator);
        return blmListener;
    }

    @Before
    public void setUp() throws Exception {
        BlmSubscription blmSubscriber = createSubcription();
        blmListener = createBlmListener(blmSubscriber);
    }

    @After
    public void tearDown() throws Exception {
        blmListener = null;
    }

    @Test
    public void checkBelongingToDataListenerNotRdaSubscraberCaseTest() {
        Subscription testSubscriber = createSubcription();
        assertTrue(blmListener.checkBelongingToDataListener(testSubscriber));
        testSubscriber.setUrl("Fake url");
        assertFalse(blmListener.checkBelongingToDataListener(testSubscriber));
    }

    @Test
    public void addObserverTest() {
        BlmSubscription blmSub_2 = createSubcription();
        blmListener.addObserver(blmSub_2);
        int actualObservrsNumber = blmListener.countObservers();
        Assert.assertEquals(1, actualObservrsNumber);
    }

    @Test(expected = IllegalArgumentException.class)
    public void addObserverIllegalArgumentExceptiontTest() {
        Observer observer = new Observer() {
            @Override
            public void update(Observable o, Object arg) {
            }
        };
        blmListener.addObserver(observer);
    }

    @Test(expected = IllegalArgumentException.class)
    public void addObserverIllegalArgumentExceptiontTest_1() {
        when(blmSubscriberMocked.getUrl()).thenReturn(null);
        when(blmSubscriberMocked.getIntegrationTime()).thenReturn(null);
        blmListener.addObserver(blmSubscriberMocked);
    }

    @Test
    public void deleteObserverTest() throws ParameterException {
        int observrsNumber = blmListener.countObservers();
        Assert.assertEquals(0, observrsNumber);

        BlmSubscription blmSub_2 = createSubcription();

        blmListener.addObserver(blmSub_2);
        int actualObservrsNumber = blmListener.countObservers();
        assertEquals(1, actualObservrsNumber);

        BlmSubscription blmSub_3 = createSubcription();
        blmListener.addObserver(blmSub_3);
        actualObservrsNumber = blmListener.countObservers();
        assertEquals(2, actualObservrsNumber);

        blmListener.deleteObserver(blmSub_2);
        actualObservrsNumber = blmListener.countObservers();
        assertEquals(1, actualObservrsNumber);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deleteObserverIllegalArgumentExceptiontTest() {
        Observer observer = new Observer() {
            @Override
            public void update(Observable o, Object arg) {
            }
        };
        blmListener.deleteObserver(observer);
    }


    
//    /**
//     * Test for seeing that if it is not possible to get the messageReader the IllegalArgumentException 
//     * will be throw
//     * @throws ParameterException 
//     */
//    @Test 
//    public void activateTest() throws ParameterException {
//        blmListener.activate();         
//        int numberListeners = blmListener.messageReader.getListeners().size();
//        assertEquals(1, numberListeners);
/*//    }

    *//**
     * Test if there the blmListener is deactivate after it is activated everything is going fine
     * and the number of listener will be 0
     * @throws ParameterException
     *//*
    @Test
    public void diactivateTest() throws ParameterException {
    
        blmListener.messageReader = messageReader;
        blmListener.diactivate();
        int numberListeners2 = blmListener.messageReader.getListeners().size();
        assertEquals(0, numberListeners2);
    }
    
    *//**
     * Test that if the blmListener is deactivate without an activation before it will fail because
     * the messageReader is not initialized. 
     *//*
    @Test (expected = NullPointerException.class)
    public void diactivateNullPointerExceptionExpectTest() { 
        blmListener.diactivate();
    }
    
    // TODO Improve this test
    @Test
    public void valueRecievedTest() {
        blmListener.valueReceived(messageValueMocked);
    }

    @Test
    public void getSetUrlTest() {
        String url = BlmUrl.BLM_URL.getBlmUrl();
        blmListener.setUrl(url);
        String actualUrl = blmListener.getUrl();
        Assert.assertEquals(url, actualUrl);
    }

    @Test
    public void getSetIntegrationTimeTest() {
        blmListener.setIntegrationTime(integrationTime);
        BlmIntegrationTime actualIntTime = blmListener.getIntegrationTime();
        Assert.assertEquals(integrationTime, actualIntTime);
    }

    @Test
    public void getSetAppNameTest() {
        String appName = "Some app";
        blmListener.setAppName(appName);
        String appActual = blmListener.getAppName();
        Assert.assertEquals(appName, appActual);
    }

    @Test
    public void toStringTest() {
        String blmString = blmListener.toString();
        assertTrue(blmString.contains(blmListener.getUrl()));
        assertTrue(blmString.contains(blmListener.getIntegrationTime().toString()));
    }

}*/
