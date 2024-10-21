package cern.japc.japc2lv.multisub;


import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * Thread for sending the data to the LabVIEW clients.
 * 
 * @author adediosf
 */
public class Sender implements Runnable
{
	private static final int SOCKET_TIMEOUT = 40000;
	private static final int SERVER_SOCKET_TIMEOUT = 60000;
    private static final Logger LOGGER = LoggerFactory.getLogger(Sender.class);

	private ServerSocket serverSocket;
	private int port = 0;
	
	private ConcurrentLinkedQueue<Subscription> subs;
    private DataToSendWriter dataToSendWriter;

	private boolean running;
	private SenderClientThread clientThread;


	public Sender(ConcurrentLinkedQueue<Subscription> subs, DataToSendWriter dataToSendWriter)
	{
		try 
		{
			this.serverSocket = new ServerSocket();
			serverSocket.setReuseAddress(true);
			serverSocket.setSoTimeout(SERVER_SOCKET_TIMEOUT);
			serverSocket.bind(new InetSocketAddress(0));
			this.port = serverSocket.getLocalPort();
			System.out.print("SENDER CREATED ON PORT : ");
			System.out.println(this.port);
			this.subs = subs;
			this.dataToSendWriter = dataToSendWriter;
		} 
		catch (IOException e) 
		{
		    LOGGER.error("Sender: "+e.getMessage() + e.getStackTrace());
		}
	}

    public boolean isRun()
	{
		return running;
	}

	public void setRun(boolean run)
	{
        if (!run) 
        {
            //to stop also the thread where the request from the REAL labview clients(non java) are sent.
            if (clientThread !=null) 
            {
                clientThread.setRun(false);
            }
        }
        this.running = run;
	}

	public int getPort() 
	{
		return port;
	}


	@Override
    public void run()
	{
		Socket socket = null;
		try 
		{
			this.setRun(true);
			while (isRun())
			{
			    try 
			    {
			        socket = serverSocket.accept();
			        if (clientThread != null)
			        {
			            LOGGER.info("Sender: already a SenderClient, should be closed");
			            clientThread.setRun(false);
			        }

			        socket.setSoTimeout(SOCKET_TIMEOUT);
			        clientThread = new SenderClientThread(socket, subs, dataToSendWriter);
			        clientThread.setName("SenderClientThread");
			        clientThread.start();
			    }
			    catch(SocketTimeoutException e)
			    {
			        
			    }
			}
		} 
		catch (IOException e) 
		{
		    LOGGER.error("Sender: "+e.getMessage() + e.getStackTrace());
		}
		finally 
		{
			cleanUpSender();
		}
	}

	protected void cleanUpSender()
	{
	    LOGGER.info("Sender: Clean Sender when LvClient is removed");
		if (clientThread != null) 
		{
			clientThread.setRun(false);
		}
		try 
		{
			serverSocket.close();
		} 
		catch (IOException e)
		{
		    LOGGER.error("Sender: "+e.getMessage() + e.getStackTrace());
		}
	}
}
