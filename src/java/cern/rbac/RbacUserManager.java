package cern.rbac;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.accsoft.security.rba.RBAToken;

/**
 * Controller for the RbacUser. It remove or add a new RbacUser into the list which
 * it is contained by RbacService,
 * TODO Auto-generated comment for <code>RbacUserManager</code>
 *
 * @author adediosf
 */
public class RbacUserManager 
{
	private static Logger logger = LoggerFactory.getLogger(RbacUserManager.class);

	public static void removeAllTokens(String login, String password,String appName, 
	        ConcurrentLinkedQueue<RbacUser> rbacUserList)
	{
		for (RbacUser rbacUser : rbacUserList)
		{
			if (rbacUser.getLogin().equals(login)) 
			{
				rbacUser.removeAllTokens(password, appName);
				return;
			}
		}
	}

	public static void deleteToken(String appName, String login,String password, long tokenSerialId,
			ConcurrentLinkedQueue<RbacUser> rbacUserList) 
	{
		Iterator<RbacUser> iterator = rbacUserList.iterator();
		while (iterator.hasNext()) 
		{
			RbacUser rbacUser = iterator.next();
			if (rbacUser.getLogin().equals(login))
			{
				ConcurrentLinkedQueue<Token> tokenList = rbacUser
						.getTokenList();
				for (Token token : tokenList)
				{
					if (token.getPassword().equals(password)&& token.getRbaToken().getSerialId() == tokenSerialId)
					{
						tokenList.remove(token);
						return;
					}
				}
			}
			else 
			{
				logger
						.debug("\n rbacUser.getLogin() = null or token.getLogin() = null");
			}
		}
	}

	public static void addTokenToRbacUserList(Token token,	ConcurrentLinkedQueue<RbacUser> rbacUserList) 
	{
		Iterator<RbacUser> iterator = rbacUserList.iterator();
		while (iterator.hasNext())
		{
			RbacUser rbacUser = iterator.next();
			if (rbacUser != null && token != null)
			{
				if (rbacUser.getLogin().equals(token.getLogin())) 
				{
					//The password was deleted because now the users can be added by user and password
				    // but also by location when there is not password.
				    rbacUser.addToken(token);
					return;
				}
			}
		}
		ConcurrentLinkedQueue<Token> tokenList = new ConcurrentLinkedQueue<Token>();
		tokenList.add(token);
		// // Setting of token id. The clients can easy manage of Tokens using
		// // its.
		// // This is not so important because the tokens is deleted using its
		// // serial id
		// token.setId(0);
		RbacUser rbacUser = new RbacUser(token.getLogin(), token.getPassword(),	tokenList);
		rbacUserList.add(rbacUser);
	}


	/**
	 * Retrieving of the RbaToken with required ID 
	 * 
	 * @param wrapper
	 *            The wrapper object stores useful info to work with clients
	 * @return Token with required ID
	 */
	public static Token getRequredToken(String login, String password,
			int requiredTokenId, ConcurrentLinkedQueue<RbacUser> rbacUserList)
	{
		for (RbacUser rbacUser : rbacUserList) 
		{
			String rbacLogin = rbacUser.getLogin();
			//The password was deleted because now it's also possible to add a rbacUser without password
			//but location name instead.
			if ((rbacLogin.equals(login)) )
			{
				ConcurrentLinkedQueue<Token> tokenList = rbacUser
						.getTokenList();
				if (tokenList != null)
				{
					for (Token token : tokenList)
					{
						RBAToken rbaToken = token.getRbaToken();
						int serialId = rbaToken.getSerialId();
						if (serialId == requiredTokenId)
						{
							return token;
						}
					}
				} 
				else
				{
					logger.info("The password does not correspond to login or token list is empty");
					return null;
				}
			}
		}
		return null;
	}

    /**
     * Removes the token create by location with the c++ library for rbac.
     * For removing the token is it needed to provide the user, the location name and the serial ID of the token 
     * to identify the token to remove.
     * @param userName
     * @param locationName
     * @param tokenID
     * @param rbacUserList
     */
    public static void deleteTokenByLocation(String userName, String locationName, int tokenID,
            ConcurrentLinkedQueue<RbacUser> rbacUserList)
    {
        Iterator<RbacUser> iterator = rbacUserList.iterator();
        while (iterator.hasNext()) 
        {
            RbacUser rbacUser = iterator.next();
            if (rbacUser.getLogin().equals(userName))
            {
                ConcurrentLinkedQueue<Token> tokenList = rbacUser.getTokenList();
                for (Token token : tokenList)
                {
                    if (token.getRbaToken().getLocation().getName().equals(locationName)
                            && token.getRbaToken().getSerialId() == tokenID) 
                    {
                        tokenList.remove(token);
                        return;
                    }
                }
            } 
            else
            {
                logger.debug("\n DeleteTokenByLocation has a null username");
            }
        }        
    }
    
    /**
     * Retrieving of the RbaToken from the user list which match in locationname and tokenId
     * 
     * @param wrapper
     *            The wrapper object stores useful info to work with clients
     * @return Token with required ID
     */
    public static Token getRequiredToken(String login, String locationName,
            int requiredTokenId, ConcurrentLinkedQueue<RbacUser> rbacUserList) 
    {
        for (RbacUser rbacUser : rbacUserList) 
        {
            String rbacLogin = rbacUser.getLogin();
            if ((rbacLogin.equals(login))) 
            {
                ConcurrentLinkedQueue<Token> tokenList = rbacUser.getTokenList();
                if (tokenList != null)
                {
                    for (Token token : tokenList) 
                    {
                        RBAToken rbaToken = token.getRbaToken();
                        int serialId = rbaToken.getSerialId();
                        if (serialId == requiredTokenId && rbaToken.getLocation().getName().equals(locationName))
                        {
                            return token;
                        }
                    }
                } 
                else 
                {
                    logger.info("The token list is empty");
                    return null;
                }
            }
        }
        return null;
    }

}
