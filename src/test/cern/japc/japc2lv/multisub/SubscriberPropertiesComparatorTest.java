package cern.japc.japc2lv.multisub;

import static org.mockito.Mockito.when;
import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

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
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class SubscriberPropertiesComparatorTest{
	private SubscriberPropertiesComparator spc = new SubscriberPropertiesComparator(); 
	@Mock private RdaListener rdaListener;
	@Mock private RdaSubscription rdaSubscriber;
	@Mock private RdaSecureListener rdaSecureListener;
	@Mock private RdaSecureSubscription rdaSecureSubscriber;
	//@Mock private LhcOfsuOrbitSubscriberListener fesaSecureListener;
	//@Mock private FesaSecureSubscription fesaSecureSubscriber;

	
	//TODO move to dip
	/*
	@Mock private DipListener dipListener;
	@Mock private DipSubscriber dipSubscriber;
	*/

	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		MockitoAnnotations.openMocks(SubscriberPropertiesComparator.class);
	}

	@AfterAll
	public static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	public void setUp() throws Exception {
	}

	@AfterEach
	public void tearDown() throws Exception {
	}

	@Test
	public void checkBelongingToJapcSubscriberListenerTest(){
		when(rdaListener.getUrl()).thenReturn("url1");
		when(rdaSubscriber.getUrl()).thenReturn("url2");
		boolean actual = spc.checkBelongingToJapcSubscriberListener(rdaListener, rdaSubscriber);
		Assertions.assertEquals(false, actual);
	}
	
	@Test
	public void checkBelongingToJapcSecureSubscriberListenerTest(){
		when(rdaSecureListener.getUrl()).thenReturn("url1");
		when(rdaSecureSubscriber.getUrl()).thenReturn("url2");
		boolean actual = spc.checkBelongingToJapcSecureSubscriberListener(rdaSecureListener, rdaSecureSubscriber);
		Assertions.assertEquals(false, actual);
	}
	
//	@Test
//	public void checkBelongingToFesaSecureSubscriberListenerTest(){
//		when(fesaSecureListener.getFilterName()).thenReturn("filterName1");
//		when(fesaSecureSubscriber.getFilterName()).thenReturn("filterName2");
//		boolean actual = spc.checkBelongingToFesaSecureSubscriberListener(fesaSecureListener, fesaSecureSubscriber);
//		Assertions.assertEquals(false, actual);
//	}
//	

	
	@Test
	public void checkBelongingToDipSubscriberListenerTest(){
		//TODO move to dip
		/*
		when(dipListener.getUrl()).thenReturn("url1");
		when(dipSubscriber.getUrl()).thenReturn("url2");
		boolean actual = spc.checkBelongingToDipSubscriberListener(dipListener, dipSubscriber);
		Assertions.assertEquals(false, actual);
		*/
	}
}
