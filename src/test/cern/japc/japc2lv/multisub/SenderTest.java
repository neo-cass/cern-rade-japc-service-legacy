package cern.japc.japc2lv.multisub;


import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.japc2lv.multisub.DataToSendWriter;
import cern.japc.japc2lv.multisub.Sender;
import cern.rade.japc2lvcoding.AcquiredParameterParcer;
import cern.rade.japc2lvcoding.ParameterValuesExtractor;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)

@MockitoSettings(strictness = Strictness.LENIENT)
public class SenderTest
{
    //for injecting the dependencies
    @Mock 
    private AcquiredParameterParcer acqParameterParcer;
    @Mock 
    private ParameterValuesExtractor parameterValuesExtractor;
    @InjectMocks
	private DataToSendWriter dataToSendWriter = new DataToSendWriter();
	private ConcurrentLinkedQueue<Subscription> subs = new ConcurrentLinkedQueue<Subscription>();
	private Sender sender = new Sender(subs, dataToSendWriter);
	@Mock private Subscription subscriberAbstract;

	@BeforeAll
	public static void setUpBeforeClass() throws Exception 
	{
		MockitoAnnotations.openMocks(Sender.class);
	}

	@BeforeEach
	public void setUp() throws Exception
	{
		ConcurrentLinkedQueue<AcquiredParameterValue> apvs = new ConcurrentLinkedQueue<AcquiredParameterValue>();
		doReturn(apvs).when(subscriberAbstract).getDataToSend();
	}

	@Test
	public void runTest()
	{
		ClientSocketProcess clientSocketProcess = new ClientSocketProcess(sender);
		Thread clientSocketThread = new Thread(clientSocketProcess);
		clientSocketThread.start();
		Thread notifierThread = new Thread(sender);
		notifierThread.start();
		try
		{
			Thread.sleep(5000);
			notifierThread = null;
			clientSocketThread  = null;			
			for (int i = 0; i < 500; i++)
			{
				subs.add(subscriberAbstract);			
			}
			clientSocketThread = new Thread(clientSocketProcess);
			clientSocketThread.start();
			notifierThread = new Thread(sender);
			notifierThread.start();
			Thread.sleep(5000);
			notifierThread = null;
			clientSocketThread  = null;
		} 
		catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	
	private class ClientSocketProcess implements Runnable
	{
		private Sender sender;
		
		public ClientSocketProcess(Sender sender)
		{
			this.sender = sender;
		}

		@Override
		public void run() 
		{
			int port = sender.getPort();
			SocketAddress socketAddress = new InetSocketAddress("localhost", port);
			try
			{
				Socket socket = new Socket();
				socket.setSoTimeout(10000);
				socket.connect(socketAddress);
				OutputStream os = socket.getOutputStream();
				Writer writer = new OutputStreamWriter(os);
				writer.write("hello world");
			} 
			catch (UnknownHostException e) 
			{
				e.printStackTrace();
				System.exit(1);
			}
			catch (IOException e)
			{
				e.printStackTrace();
				System.exit(1);
			}
		}
	}
	
}
