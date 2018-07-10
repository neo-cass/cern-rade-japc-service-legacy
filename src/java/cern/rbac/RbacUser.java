package cern.rbac;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

public class RbacUser {
    
	String login = new String();
	String password = new String();
	//private static ConcurrentLinkedQueue<Token> tokenList = new ConcurrentLinkedQueue<Token>();
	private ConcurrentLinkedQueue<Token> tokenList = new ConcurrentLinkedQueue<Token>();

	public RbacUser(String login, String password,	ConcurrentLinkedQueue<Token> tokenList)
	{
		this.login = login;
		this.password = password;
		this.tokenList = tokenList;
	}


//	public static ConcurrentLinkedQueue<Token> getTokenList() {
//		return tokenList;
//	}

	public ConcurrentLinkedQueue<Token> getTokenList()
	{
		return tokenList;
	}


	/**
	 * Retrieving all users id corresponding to password (if there are several
	 * password of the same login)
	 *
	 * @param password
	 *            The password of user
	 * @return the array of all users id corresponding to password
	 */
	public long[] getAllUserTokenId(String password)
	{
		long serialIdArray[] = new long[tokenList.size()];
		int i = 0;
		for (Iterator<Token> iterator = tokenList.iterator(); iterator.hasNext();)
		{
			Token token =iterator.next();
			serialIdArray[i] = token.getRbaToken().getSerialId();
			i++;
		}
		return serialIdArray;
	}


	/**
	 * Adding new token to password. If the password does exist the token will
	 * be added to the tokenList, if the password doe



	s not exist the new element
	 * of pswdTokenMap will be created.
	 *
	 * @param password
	 *            the password
	 * @param token
	 *            the token
	 */
	public void addToken(Token token) 
	{
			tokenList.add(token);
	}

	/**
	 * Removing the belonging token to password from the pswdTokenMap
	 *
	 * @param password
	 *            the password
	 * @param token
	 *            the token
	 */
	public void removeToken(Token token)
	{
		tokenList.remove(token);
	}

	/**
	 * Removing all of the tokens of the password
	 *
	 * @param password
	 *            the password
	 */
	public void removeAllTokens(String password, String appName) 
	{
		tokenList.clear();
	}

	public String getLogin() 
	{
		return login;
	}

	public String getPassword()
	{
		return password;
	}
}
