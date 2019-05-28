package cern.japc.japc2lv.multisub;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import cern.japc.core.ParameterException;

/**
 * Class to connect to the Labview clients(non java clients) to send the data.
 * 
 * @author adediosf
 */
public class SenderClientThread extends Thread
{
	private static final long SENDER_DELAY = 400;

	private static final float SUBSCRIBERS_NUMBER = 100;
	public static final float SENDER_BUFFER = 200;
	private static final Logger LOGGER = LoggerFactory.getLogger(SenderClientThread.class);

	private final Socket socket;
	private ConcurrentLinkedQueue<Subscription> subs;
	private  boolean running;
	@Autowired
	private final DataToSendWriter dataToSendWriter;

	public SenderClientThread(Socket socket,ConcurrentLinkedQueue<Subscription> subs,DataToSendWriter dataToSendWriter)
	{
		this.socket = socket;
		this.subs = subs;
		this.dataToSendWriter = dataToSendWriter;
	}
	
    public boolean isRun()
    {
        return running;
    }

    public void setRun(boolean run) 
    {
        this.running = run;
    }
	

	public void sendDataBufferd(BufferedOutputStream bos, ByteArrayOutputStream baos)
	        throws IOException, ParameterException
	{
		dataToSendWriter.writeBuffered(subs, bos, baos);
	}

	public void sendData(BufferedOutputStream bos) 
	        throws IOException,ParameterException
	{
		try
		{
			dataToSendWriter.write(subs, bos);
		} 
		catch (IOException e) 
		{
			throw new IOException(e);
		}
	}

	@Override
    public void run() 
	{
		BufferedOutputStream bos = null;
		ByteArrayOutputStream baos = null;
		try 
		{
			bos = new BufferedOutputStream(socket.getOutputStream());
			baos = new ByteArrayOutputStream();
			this.setRun(true);
			while (isRun()) 
			{
				if (subs.size() < SUBSCRIBERS_NUMBER) 
				{
					sendData(bos);					
				}
				else if (subs.size() >= SUBSCRIBERS_NUMBER)
				{
					sendDataBufferd(bos, baos);
				}
				Thread.sleep(SENDER_DELAY);
			}
		} 
		catch (IOException e)
		{
		    LOGGER.info("SenderClientThread: "+e.getMessage() + e.getStackTrace());
		} 
		catch (InterruptedException e) 
		{
			LOGGER.info("SenderClientThread: "+e.getMessage() + e.getStackTrace());
		} 
		catch (ParameterException e) 
		{
		    LOGGER.error("SenderClientThread: "+e.getMessage() + e.getStackTrace());
		}
		finally 
		{
			cleanUpSenderClient(bos, baos, socket);
		}
	}
	
	/**
     * Close all connections when the thread finished or it is being close for any Exception thrown
     * @param dis
     * @param sk
     */
	protected void cleanUpSenderClient(BufferedOutputStream bos, ByteArrayOutputStream baos, Socket sk)
	{
        LOGGER.info("SenderClientThread:cleanUpNotifierClient");
		try 
		{
		    if (bos != null)
		        bos.close();
		} 
		catch (IOException e)
		{
		    LOGGER.error("SenderClientThread: "+e.getMessage() + e.getStackTrace());
		}
		try
		{
		    if (baos != null)
		        baos.close();
		} 
		catch (IOException e)
		{
		    LOGGER.error("SenderClientThread: "+e.getMessage() + e.getStackTrace());
		}
		try
		{
		    if (sk !=null)
		        sk.close();
		} 
		catch (IOException e)
		{
		    LOGGER.error("SenderClientThread: "+e.getMessage() + e.getStackTrace());
		}
	}

}
