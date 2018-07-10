package cern.rbac;

import javax.security.auth.login.LoginException;


import cern.accsoft.security.rba.RBAToken;
import cern.accsoft.security.rba.TokenFormat;
import cern.accsoft.security.rba.TokenFormatException;
import cern.accsoft.security.rba.login.DefaultCallbackHandler;
import cern.accsoft.security.rba.login.LoginPolicy;
import cern.accsoft.security.rba.login.RBALoginContext;

public class RbacManager 
{
	private DefaultCallbackHandler callbackHandler;
	private RBALoginContext ctx;


	public RbacManager(String appName, String login, String password)
			throws LoginException
	{
		callbackHandler = new DefaultCallbackHandler(appName, login, password
				.toCharArray());
		// ctx = new RBALoginContext("client",callbackHandler); // at first it
		// tries to create a token by location
		
		//If I change the loginPolicy to DEFAULT, Will it work for location?
		ctx = new RBALoginContext(LoginPolicy.EXPLICIT, callbackHandler); // creates
																			// a
																			// token
																			// only
																			// using
																			// login
																			// and
																			// password
	}

	public RBAToken login() throws LoginException
	{
		ctx.login();
		RBAToken t = ctx.getRBASubject().getAppToken();
		return t;
	}


	public void logout() throws LoginException
	{
		ctx.logout();
	}
	
	/*
	 * Get the RBAC token from the binary token create with the c++ library in LV.
	 * It is used for the token by location.
	 */
	public RBAToken getTokenFromBinaryToken(byte[] token) throws TokenFormatException
	{
	    //TODO check if it is needed to add for token format binary
	    RBAToken tk = new RBAToken(TokenFormat.TEXT, token);
	    
	   
	    return tk;

	}
}
