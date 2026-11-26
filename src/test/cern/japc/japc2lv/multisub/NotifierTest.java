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

import cern.japc.japc2lv.multisub.Notifier;

public class NotifierTest
{
	private ConcurrentLinkedQueue<Subscription> subscribers = new ConcurrentLinkedQueue<Subscription>();
	private Notifier notifier = new Notifier(subscribers);

	@BeforeAll
	public static void setUpBeforeClass() throws Exception
	{
	}

	@BeforeEach
	public void setUp() throws Exception
	{
	}

	@Test
	public void runTest() throws InterruptedException
	{
		ClientSocketProcess clientSocketProcess = new ClientSocketProcess(notifier);
		Thread clientSocketThread = new Thread(clientSocketProcess);
		clientSocketThread.start();
		Thread notifierThread = new Thread(notifier);
		notifierThread.start();
		Thread.sleep(5000);
		notifierThread = null;
		clientSocketThread  = null;
	}
	
	private class ClientSocketProcess implements Runnable
	{
		private Notifier notifier;
		
		public ClientSocketProcess(Notifier notifier)
		{
			this.notifier = notifier;
		}

		@Override
		public void run() 
		{
			int port = notifier.getPort();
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
