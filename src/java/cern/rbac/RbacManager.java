package cern.rbac;

import javax.security.auth.login.LoginException;

import cern.rbac.client.authentication.AuthenticationClient;
import cern.rbac.client.authentication.AuthenticationException;
import cern.rbac.client.impl.DefaultCallbackHandler;
import cern.rbac.client.impl.authentication.RbaLoginContext;
import cern.rbac.common.RbaToken;
import cern.rbac.common.TokenFormatException;
import cern.rbac.common.authentication.LoginPolicy;



public class RbacManager 
{
	AuthenticationClient client;
	private String login;
	private String password;
	private String appName;
	
	public RbacManager(String appName, String login, String password)
			throws LoginException
	{
//		callbackHandler = new DefaultCallbackHandler(appName, login, password
//				.toCharArray());
//		// ctx = new RBALoginContext("client",callbackHandler); // at first it
//		// tries to create a token by location
//		
//		//If I change the loginPolicy to DEFAULT, Will it work for location?
//		ctx = new RbaLoginContext(null, LoginPolicy.EXPLICIT, callbackHandler); // creates
//																			// a
//																			// token
//																			// only
//																			// using
																			// login
																			// and
																			// password
		client = AuthenticationClient.create();
		this.appName = appName;
		this.login = login;
		this.password = password;
		

	}

	public RbaToken login() throws LoginException, AuthenticationException
	{
	    RbaToken t;
         t = client.loginExplicit(login, password.toCharArray());


             // System.out.println(t.toString());
             // System.out.println("token logged but... "+ t.toString());
        
		return t;
	}


	public void logout() throws LoginException
	{
		// ctx.logout();
	}
	
	/*
	 * Get the RBAC token from the binary token create with the c++ library in LV.
	 * It is used for the token by location.
	 */
	public RbaToken getTokenFromBinaryToken(byte[] token) throws TokenFormatException
	{
	    //TODO check if it is needed to add for token format binary
	    RbaToken tk = RbaToken.parseAndValidate(java.nio.ByteBuffer.wrap(token));	    
	   
	    return tk;

	}
}
