package cern.japc.japc2lv.multisub;

import static org.mockito.Mockito.when;
import junit.framework.Assert;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.runners.MockitoJUnitRunner;

import cern.japc.japc2lv.multisub.blm.BlmListener;
import cern.japc.japc2lv.multisub.blm.BlmSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureListener;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.LhcOfsuOrbitSubscriberListener;

/**
 * 
 * @author vshaipov
 *
 */
@RunWith(MockitoJUnitRunner.class)
public class SubscriberPropertiesComparatorTest{
	private SubscriberPropertiesComparator spc = new SubscriberPropertiesComparator(); 
	@Mock private RdaListener rdaListener;
	@Mock private RdaSubscription rdaSubscriber;
	@Mock private RdaSecureListener rdaSecureListener;
	@Mock private RdaSecureSubscription rdaSecureSubscriber;
	//@Mock private LhcOfsuOrbitSubscriberListener fesaSecureListener;
	//@Mock private FesaSecureSubscription fesaSecureSubscriber;
	@Mock private BlmListener blmListener;
	@Mock private BlmSubscription blmSubscriber;
	
	//TODO move to dip
	/*
	@Mock private DipListener dipListener;
	@Mock private DipSubscriber dipSubscriber;
	*/

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
		MockitoAnnotations.initMocks(SubscriberPropertiesComparator.class);
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	@Before
	public void setUp() throws Exception {
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void checkBelongingToJapcSubscriberListenerTest(){
		when(rdaListener.getUrl()).thenReturn("url1");
		when(rdaSubscriber.getUrl()).thenReturn("url2");
		boolean actual = spc.checkBelongingToJapcSubscriberListener(rdaListener, rdaSubscriber);
		Assert.assertEquals(false, actual);
	}
	
	@Test
	public void checkBelongingToJapcSecureSubscriberListenerTest(){
		when(rdaSecureListener.getUrl()).thenReturn("url1");
		when(rdaSecureSubscriber.getUrl()).thenReturn("url2");
		boolean actual = spc.checkBelongingToJapcSecureSubscriberListener(rdaSecureListener, rdaSecureSubscriber);
		Assert.assertEquals(false, actual);
	}
	
//	@Test
//	public void checkBelongingToFesaSecureSubscriberListenerTest(){
//		when(fesaSecureListener.getFilterName()).thenReturn("filterName1");
//		when(fesaSecureSubscriber.getFilterName()).thenReturn("filterName2");
//		boolean actual = spc.checkBelongingToFesaSecureSubscriberListener(fesaSecureListener, fesaSecureSubscriber);
//		Assert.assertEquals(false, actual);
//	}
//	
	@Test
	public void checkBelongingToBlmSubscriberListenerTest(){
		when(blmListener.getUrl()).thenReturn("url1");
		when(blmSubscriber.getUrl()).thenReturn("url2");
		boolean actual = spc.checkBelongingToBlmSubscriberListener(blmListener, blmSubscriber);
		Assert.assertEquals(false, actual);
	}
	
	@Test
	public void checkBelongingToDipSubscriberListenerTest(){
		//TODO move to dip
		/*
		when(dipListener.getUrl()).thenReturn("url1");
		when(dipSubscriber.getUrl()).thenReturn("url2");
		boolean actual = spc.checkBelongingToDipSubscriberListener(dipListener, dipSubscriber);
		Assert.assertEquals(false, actual);
		*/
	}
}
