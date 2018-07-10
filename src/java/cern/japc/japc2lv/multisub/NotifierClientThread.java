package cern.japc.japc2lv.multisub;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.rade.datacoding.encoderdecoder.DataDecoder;

public class NotifierClientThread extends Thread
{

    private static final Logger LOGGER = LoggerFactory.getLogger(NotifierClientThread.class);
	private static final long NOTIF_DELAY = 1000;
	public static final long WAIT_FOR_DATA = SubscriberTimeoutChecker.SUB_CHEKER_TIMEOUT;

	private ConcurrentLinkedQueue<Subscription> subscribers = null;
	private boolean running = false;
	private Socket socket = null;

	public NotifierClientThread (Socket socket, ConcurrentLinkedQueue<Subscription> subscribers)
	{
		this.socket = socket;
		this.subscribers = subscribers;
	}

	public boolean isRun()
	{
		return running;
	}

	public void setRun(boolean run) 
	{
		this.running = run;
	}

	@Override
    public void run()
	{
	    DataInputStream dis = null;
		try {
			dis = new DataInputStream(socket.getInputStream());
			
			long[] idArray = null;

			long lastDataTime = System.currentTimeMillis();

			this.setRun(true);
			while (isRun())
			{
				if (dis.available() > 0)
				{
					lastDataTime = System.currentTimeMillis();

					idArray = DataDecoder.readLongArr(dis);

					for (int i = 0; i < idArray.length; i++)
					{
						for(Subscription subscriber: subscribers)
						{
							if (subscriber.getSubId() == idArray[i])
							{
								subscriber.setNotificationTime(System.currentTimeMillis());
								break;
							}
						}
					}
				} 
				else if (System.currentTimeMillis()-lastDataTime > WAIT_FOR_DATA)
				{
					break;
				}
				try 
				{
					Thread.sleep(NOTIF_DELAY);
				}
				catch (InterruptedException e)
				{
				    LOGGER.info("NotifierClientThread: "+e.getMessage()+e.getStackTrace());
				}
			}
		}
		catch (IOException e)
		{
		    LOGGER.info("NotifierClientThread : "+e.getMessage()+e.getStackTrace());
		}
		finally
		{
			cleanUpNotifierClient(dis, socket);
		}
	}
	
	/**
	 * Close all connections when the thread finished or it is being close for any Exception thrown
	 * @param dis
	 * @param sk
	 */
    protected void cleanUpNotifierClient(DataInputStream dis, Socket sk)
    {
        LOGGER.info("NotifierClientThread:cleanUpNotifierClient");
        try 
        {
            if (dis != null)
                dis.close();
        } 
        catch (IOException e)
        {
            LOGGER.error("NotifierClientThread: "+e.getMessage() + e.getStackTrace());
        }
        try
        {
            if (sk !=null)
                sk.close();
        } 
        catch (IOException e)
        {
            LOGGER.error("NotifierClientThread: "+e.getMessage() + e.getStackTrace());
        }
    }	
}
