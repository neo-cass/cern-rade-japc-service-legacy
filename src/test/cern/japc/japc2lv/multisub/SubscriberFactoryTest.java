package cern.japc.japc2lv.multisub;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.io.IOException;

import org.junit.Before;
import org.junit.Test;

import cern.japc.core.ParameterException;
import cern.japc.japc2lv.multisub.blm.BlmIntegrationTime;
import cern.japc.japc2lv.multisub.blm.BlmSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaSecureSubscription;
import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSecureSubscription;
//import cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub.FesaSubscription;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataContainer;
import cern.rade.japcnaming.Japc2LvMethod;

public class SubscriberFactoryTest {
	private SubscriberFactory factory = new SubscriberFactory();
	private DataContainer dataInput;
	
	private String url = "FESA.LLL.OOOO/someField";
	private String connectionId = "125";
	private String selector = BlmIntegrationTime.MS_10.toString();
	private int subId = 123;
	private String clientMachineName = "subscriber abstract client machine name";
	private String applicationName = "subscriber abstract app name";
	private String userName = "subscriber abstract user name";
	private String subInitTime = "abstract sub init time";
	private String mode = "RDA_SUB_PULL";
	private String dataInfo = "all";
	private boolean isOldVersion = true;
	private String password = "gsdfksg";
	private int tokenId = 635;
	private String filterName = "some filter";
	private String filterValue = "some value";
	
	@Before
	public void setUp() throws IOException{
		dataInput = new DataContainer(ContainerType.ARRAY);			
		dataInput.writeString(Japc2LvMethod.URL.getMethodName(), url);
		dataInput.writeString(Japc2LvMethod.SELECTOR.getMethodName(), selector);		
		dataInput.writeString(Japc2LvMethod.MODE.getMethodName(), mode);		
		dataInput.writeString(Japc2LvMethod.CLIENT_MACHINE.getMethodName(), clientMachineName); 			
		dataInput.writeInt(Japc2LvMethod.SUB_ID.getMethodName(), subId);
		dataInput.writeString(Japc2LvMethod.APPLICATION_NAME.getMethodName(), applicationName);
		dataInput.writeString(Japc2LvMethod.USER.getMethodName(), userName);
		dataInput.writeString(Japc2LvMethod.SUB_INIT_TIME.getMethodName(), subInitTime);		
		dataInput.writeString(Japc2LvMethod.DATA_INFO.getMethodName(), dataInfo);
		dataInput.writeBoolean(Japc2LvMethod.IS_OLD_VERSION.getMethodName(), isOldVersion);
	}

	@Test
	public void testCreateRdaSubscriber() throws IOException, ParameterException {
		RdaSubscription sub = factory.createRdaSubscriber(dataInput);
		assertEquals(sub.getUrl(), url);
		assertEquals(sub.getSelector(), selector);
		//assertEquals(sub.getMode(), Mode.getModeByName(mode));
		assertEquals(sub.getClientMachineName(), clientMachineName);
		assertEquals(sub.getSubId(), subId);
		assertEquals(sub.getApplicationName(), applicationName);
		assertEquals(sub.getUserName(), userName);
		assertEquals(sub.getSubInitTime(), subInitTime);
		assertEquals(sub.getDataInfo(), dataInfo);
		assertEquals(sub.isOldVersion(), isOldVersion);		
	}

	@Test
	public void testCreateRdaSecureSubscription() throws IOException, ParameterException {
		dataInput.writeString(Japc2LvMethod.PASSWORD.getMethodName(), password);		
		dataInput.writeInt(Japc2LvMethod.TOKEN_ID.getMethodName(), tokenId);
		RdaSecureSubscription sub = factory.createRdaSecureSubscription(dataInput, connectionId);
		assertEquals(sub.getPassword(), password);
		assertEquals(sub.getRequiredTokenId(), tokenId);		
	}

//	@Test
//	public void testCreateJapcFesaSecureSubscriber() throws IOException, ParameterException {
//		dataInput.writeString(Japc2LvMethod.PASSWORD.getMethodName(), password);		
//		dataInput.writeInt(Japc2LvMethod.TOKEN_ID.getMethodName(), tokenId);		
//		dataInput.writeString(Japc2LvMethod.FILTER_NAME.getMethodName(), filterName);
//		dataInput.writeString(Japc2LvMethod.FILTER_VALUE.getMethodName(), filterValue);
//		//FesaSecureSubscription sub = factory.createJapcFesaSecureSubscriber(dataInput,connectionId);
//		assertEquals(sub.getFilterName(), filterName);		
//		assertEquals(sub.getFilterStrValue(), filterValue);
//		assertEquals(sub.getPassword(), password);
//		assertEquals(sub.getRequiredTokenId(), tokenId);
//	}
//
//	@Test
//	public void testCreateJapcFesaSubscriber() throws IOException, ParameterException {
//		dataInput.writeString(Japc2LvMethod.FILTER_NAME.getMethodName(), filterName);
//		dataInput.writeString(Japc2LvMethod.FILTER_VALUE.getMethodName(), filterValue);
//		FesaSubscription sub = factory.createJapcFesaSubscriber(dataInput);
//		assertEquals(sub.getFilterName(), filterName);
//		assertEquals(sub.getFilterStrValue(), filterValue);
//	}

	@Test
	public void testCreateBlmSubscriber() throws IOException, ParameterException {
		BlmSubscription sub = factory.createBlmSubscriber(dataInput);
		assertNotNull(sub);
	}

}
