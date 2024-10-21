package cern.japc.japc2lv.multisub;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Notifier implements Runnable
{
    private static final Logger LOGGER = LoggerFactory.getLogger(Notifier.class);

    private static final int SOCKET_TIMEOUT = 40000;
    private static final int SERVER_SOCKET_TIMEOUT = 60000;
	private ServerSocket serverSocket = null;
	private int port = 0;
	private ConcurrentLinkedQueue<Subscription> subscribers = null;
	private boolean running = false;
	private NotifierClientThread clientThread;

	public Notifier(ConcurrentLinkedQueue<Subscription> subscribers)
	{
		this.subscribers = subscribers;
		try 
		{
			this.serverSocket = new ServerSocket();
			serverSocket.setReuseAddress(true);
			serverSocket.setSoTimeout(SERVER_SOCKET_TIMEOUT);
			serverSocket.bind(new InetSocketAddress(0));
			this.port = serverSocket.getLocalPort();
		} 
		catch (IOException e) 
		{
		    LOGGER.error("Notifier: "+e.getMessage() + e.getStackTrace());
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
		try 
		{
			this.setRun(true);
			while (isRun())
			{
			    try
			    {
    				Socket socket = serverSocket.accept();
    				socket.setSoTimeout(SOCKET_TIMEOUT); 
    				if (clientThread != null) 
    				{
    					LOGGER.info("Notifier: already a NotifierClient, should be closed");
    					clientThread.setRun(false);
    				}
    
    				clientThread = new NotifierClientThread(socket, subscribers);
    				clientThread.setName("NotifierClientThread");
    				clientThread.start();
			    }
			    catch(SocketTimeoutException e)
			    {
			        
			    }
			}
		}
		catch (IOException e)
		{
		    LOGGER.error("Notifier "+e.getMessage() + e.getStackTrace());
		}
		finally
		{
	         cleanUpNotifier();
		}		
	}

    protected void cleanUpNotifier()
    {
        LOGGER.info("Notifier: Clean Sender when LvClient is removed");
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
