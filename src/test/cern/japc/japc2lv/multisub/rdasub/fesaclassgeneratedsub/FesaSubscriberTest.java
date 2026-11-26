//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import java.util.Iterator;
//import java.util.Observable;
//import java.util.concurrent.ConcurrentLinkedQueue;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
////import org.mockito.Mock;
//import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
//
////import cern.fesa.japc.ofsulhc.bean.OfsulhcOrbitBean;
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.core.ObjectParameterValue;
//import cern.japc.japc2lv.mode.Mode;
//import cern.japc.japc2lv.multisub.SubscriptionPrototype;
//import cern.rade.datacoding.DataCluster;
//import cern.rade.datacoding.DataContainer;
//
//import static org.mockito.Mockito.*;
//
//@RunWith(MockitoJUnitRunner.class)
//public class FesaSubscriberTest{
//	protected String url = "subscriber abstract url";
//    private String connectionId = "125";
//	protected int subId = 123;
//	protected long notificationTime = System.currentTimeMillis();
//	protected String clientMachineName = "subscriber abstract client machine name";
//	protected String applicationName = "subscriber abstract app name";
//	protected String userName = "subscriber abstract user name";
//	protected ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
//	protected String subInitTime = "abstract sub init time";
//	protected String filterName = "fesa subscriber filter name";
//	protected String filterStrValue = "fesa subscriber filter value in type of String";
//	protected String fieldName = "fesa subscriber filed name";
//	protected String propertyName = "fesa subscriber property name";
//	protected String deviceName = "fesa subscriber device name";
//	protected Mode mode = Mode.UNKNOWN;
//	@Mock protected ObjectParameterValue opvMocked;
//	//@Mock protected OfsulhcOrbitBean ofsulhcOrbitBean;
//	@Mock protected AcquiredParameterValue apvMocked;
//
//	private FesaSubscription fesaSubscriber;
//	
//	@BeforeEach
//	public void setUp() throws Exception {
//		url = FesaUrl.TEST.getUrl();
//		fesaSubscriber = makeSubscriber();
//	}
//
//	@AfterEach
//	public void tearDown() throws Exception {
//		fesaSubscriber = null;
//	}
//	
//	public FesaSubscription makeSubscriber() {
//		DataContainer dataTypeCluster = null;
//		DataCluster dataTypeSimple = null;
//		String dataInfo = "all";
//		
//		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, "", Mode.RDA_SUB_PUSH , clientMachineName, subId, applicationName,
//				userName, subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, true,connectionId);
//		
//		return new FesaSubscription(subPrototype, dataToSend, "Some filter", "Some filter value");		
//	}
//
//	@Test
//	public void updateTest() {
///*		Observable o = new Observable();
//		when(apvMocked.getValue()).thenReturn(opvMocked);
//		when(opvMocked.getValue()).thenReturn(ofsulhcOrbitBean);
//		fesaSubscriber.update(o, apvMocked);
//		url = url + "/" + OfsulhcOrbitBean.getFillNumber_name();
//		FesaSubscription subscriber = makeSubscriber();
//		subscriber.update(o, apvMocked);
//		ConcurrentLinkedQueue<AcquiredParameterValue> actualDataToSend = subscriber
//				.getDataToSend();
//		Iterator<AcquiredParameterValue> expIter = dataToSend.iterator();
//		Iterator<AcquiredParameterValue> actualIterator = actualDataToSend
//				.iterator();
//
//		while (expIter.hasNext()) {
//			AcquiredParameterValue expectedApv = expIter.next();
//			AcquiredParameterValue actualApv = actualIterator.next();
//			Assertions.assertEquals(expectedApv, actualApv);
//		}*/
//	}
//
//	// TODO improve update method and its test
//	@Test
//	public void updateIllegalArgumentExceptionTest() {
//		Observable o = new Observable();
//		fesaSubscriber.update(o, o);
//	}
//	
//	@Test
//	public void getSetFilterNameTest(){
//		fesaSubscriber.setFilterName(filterName);
//		String actualFilterName = fesaSubscriber.getFilterName();
//		Assertions.assertNotNull(actualFilterName);
//		Assertions.assertEquals(actualFilterName, actualFilterName);
//	}
//	
//	@Test
//	public void getSetFilterStrValueTest(){
//		fesaSubscriber.setFilterStrValue(filterStrValue);
//		String actualFilterStrValue = fesaSubscriber.getFilterStrValue();
//		Assertions.assertEquals(filterStrValue, actualFilterStrValue);
//	}
//	
//	@Test
//	public void getSetFieldNameTest(){
//		fesaSubscriber.setFieldName(fieldName);
//		String actualFieldName = fesaSubscriber.getFieldName();
//		Assertions.assertNotNull(actualFieldName);
//		Assertions.assertEquals(fieldName, actualFieldName);
//	}
//
//	@Test
//	public void getSetPropertyNameTest(){
//		fesaSubscriber.setPropertyName(propertyName);
//		String actualPropertyName = fesaSubscriber.getPropertyName();
//		Assertions.assertNotNull(actualPropertyName);
//		Assertions.assertEquals(propertyName, actualPropertyName);
//	}
//
//	@Test
//	public void getSetDeviceNameTest(){
//		fesaSubscriber.setDeviceName(deviceName);
//		String actualDeviceName = fesaSubscriber.getDeviceName();
//		Assertions.assertNotNull(actualDeviceName);
//		Assertions.assertEquals(deviceName, actualDeviceName);
//	}
//	
//	@Test
//	public void getSetModeTest(){
//		fesaSubscriber.setMode(mode);
//		Mode actualMode = fesaSubscriber.getMode();
//		Assertions.assertNotNull(actualMode);
//		Assertions.assertEquals(mode, actualMode);
//	}
//}
