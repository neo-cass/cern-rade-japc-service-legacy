package cern.rbac;

import java.sql.Timestamp;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.rbac.RbacService;

/**
 * 
 * Thread to remove all the tokens that has been expired. It checks every 30 minutes.
 *
 * @author adediosf
 */
public class ExpiredTokenChekingThread extends Thread 
{
    
	private static ConcurrentLinkedQueue<RbacUser> userList = null;
	private static long CHECKER_SLEEP = 1000* 60 * 30; // 30 min
	private static Logger logger = LoggerFactory.getLogger(ExpiredTokenChekingThread.class);

	@Override
    public void run() 
	{
		while (true)
		{
			try
			{
				userList = RbacService.getRbacUserList();
				if (userList != null && userList.size() != 0)
				{
					deleteExpiredTokens(userList);
				}
				sleep(CHECKER_SLEEP);
			}
			catch (InterruptedException e)
			{
				e.printStackTrace();
			}
		}
	}

	/**
	 * Deleting the expired tokens of RbacUser
	 * 
	 * @param userList
	 *            a list of the RbacUser
	 */
	private void deleteExpiredTokens(ConcurrentLinkedQueue<RbacUser> userLst) 
	{
		for (RbacUser rbacUser : userLst)
		{
			ConcurrentLinkedQueue<Token> concurrentLinkedQueue = rbacUser.getTokenList();
			for (Token token : concurrentLinkedQueue)
			{
				logger.debug("current time    "
						+ new Timestamp(System.currentTimeMillis()) + " "
						+ System.currentTimeMillis());

				logger.debug("token timestamp "
						+ new Timestamp(token.getRbaToken().getExpirationTime()
								.toEpochMilli()) + "   "
						+ token.getRbaToken().getExpirationTime().toEpochMilli() + "\n");
				if (token.getRbaToken().getExpirationTime().toEpochMilli() < System.currentTimeMillis()) 
				{
					concurrentLinkedQueue.remove(token);
					logger.info("Token has been deleted");
				}
			}
		}
	}
}
