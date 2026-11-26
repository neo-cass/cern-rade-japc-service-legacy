package cern.japc.japc2lv.multisub;

import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.Selector;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;
import cern.japc.japc2lv.mode.Mode;
import cern.japc.japc2lv.multisub.rdasub.RdaSubscription;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataCluster;
import cern.rade.datacoding.DataContainer;

public class DataToSendWriterTest {
	private DataToSendWriter dataToSendWriter;
	private String url = "Japc2Lv_T2-abcopm02/Mixed#Bool";
	private String selector = "selector";
	private Mode mode = Mode.UNKNOWN;
	private int subId = 1;
	private String clientMachineName = "clientMachneName";
	private String applicationName = "appName";
	private String userName = "userName";
	private String subInitTime = "subInitTime";
    private String connectionId = "125";

	protected SubscriptionPrototype createPrototype() throws IOException{
		DataContainer dataTypeCluster = new DataContainer(ContainerType.CLUSTER);
		dataTypeCluster.writeBoolean("value", true);
		DataCluster dataTypeSimple = null;
		String dataInfo = "all";
		SubscriptionPrototype subPrototype = new SubscriptionPrototype(url, selector, mode , clientMachineName, subId, applicationName, 
				userName, subInitTime , dataTypeCluster , dataTypeSimple, dataInfo, false,connectionId);
		return subPrototype;
	}	
	
	private RdaSubscription makeSubscription() throws IOException{
		ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = new ConcurrentLinkedQueue<AcquiredParameterValue>();
		RdaSubscription rdaSub = new RdaSubscription(createPrototype(), dataToSend);
		return rdaSub;
	}
	
	@BeforeEach
	public void setUp() throws Exception {
		dataToSendWriter = new DataToSendWriter();
	}

	@AfterEach
	public void tearDown() throws Exception {
		dataToSendWriter = null;
	}

	@Test
	public void writeByteArrayTest() {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		BufferedOutputStream bos = new BufferedOutputStream(baos);
		byte[] data = { 1, 2, 3 };
		try {
			dataToSendWriter.writeByteArray(bos, data);
			byte[] byteArray = baos.toByteArray();

			ByteArrayInputStream bais = new ByteArrayInputStream(byteArray);
			byte[] medvedBytes = "MEDVED".getBytes();
			byte[] actualMedVedBytes = new byte[medvedBytes.length];
			bais.read(actualMedVedBytes);
			for (int i = 0; i < actualMedVedBytes.length; i++) {
				Assertions.assertEquals(medvedBytes[i], actualMedVedBytes[i]);
			}

			Long length = new Long(data.length);
			String head = ("00000000" + length.toString()).substring(length
					.toString().length());
			byte[] headBytes = head.getBytes();
			byte[] actualHeadBytes = new byte[headBytes.length];
			bais.read(actualHeadBytes);
			for (int i = 0; i < actualMedVedBytes.length; i++) {
				Assertions.assertEquals(headBytes[i], actualHeadBytes[i]);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void write() {
		Parameter p;
		try {
			p = ParameterFactory.newInstance().newParameter(url);
			Selector sl = SelectorFactory.newSelector("");
			AcquiredParameterValue apv = p.getValue(sl);
			ConcurrentLinkedQueue<Subscription> subs = new ConcurrentLinkedQueue<Subscription>();
			ConcurrentLinkedQueue<AcquiredParameterValue> apvs = new ConcurrentLinkedQueue<AcquiredParameterValue>();
			apvs.add(apv);
			RdaSubscription rdaSubscriber = makeSubscription();
			
			subs.add(rdaSubscriber);
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			BufferedOutputStream bos = new BufferedOutputStream(baos);

			dataToSendWriter.write(subs, bos);
			Subscription firstElement = subs.peek();
			ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = firstElement
					.getDataToSend();
			int size = dataToSend.size();
			Assertions.assertEquals(0, size);
		} catch (ParameterException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void writeBuffered() {
		Parameter p;
		try {
			p = ParameterFactory.newInstance().newParameter(url);
			Selector sl = SelectorFactory.newSelector("");
			AcquiredParameterValue apv = p.getValue(sl);

			ConcurrentLinkedQueue<Subscription> subs = new ConcurrentLinkedQueue<Subscription>();
			ConcurrentLinkedQueue<AcquiredParameterValue> apvs = new ConcurrentLinkedQueue<AcquiredParameterValue>();
			for (int i = 0; i < SenderClientThread.SENDER_BUFFER; i++) {
				apvs.add(apv);
			}

			RdaSubscription rdaSubscriber = makeSubscription();
			subs.add(rdaSubscriber);
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			BufferedOutputStream bos = new BufferedOutputStream(baos);

			dataToSendWriter.writeBuffered(subs, bos, baos);
			Subscription firstElement = subs.peek();
			ConcurrentLinkedQueue<AcquiredParameterValue> dataToSend = firstElement
					.getDataToSend();
			int size = dataToSend.size();
			Assertions.assertEquals(0, size);
		} catch (ParameterException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
