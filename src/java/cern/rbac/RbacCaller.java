package cern.rbac;

import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;

import javax.security.auth.login.LoginException;


import cern.rade.datacoding.DataContainer;
import cern.rade.logging.ContainerLoggingWrapper;
import cern.rbac.client.authentication.AuthenticationException;
import cern.rbac.client.request.ServerRequestException;

public class RbacCaller
{

/*	public void loggedGetRequiRedToken(RbacServiceBean rbacServiceBean,
			ConcurrentLinkedQueue<RbacUser> rbacUserList, OutputStream os)
			throws IOException {
		Token token = RbacUserManager.getRequredToken(rbacServiceBean
				.getUserName(), rbacServiceBean.getPassword(), rbacServiceBean
				.getTokenSerialId(), rbacUserList);
		if (token != null) {
			byte[] byteTokenArr = token.tokenToByteArray();
			os.write(byteTokenArr);
		}
	}

	public void loggedGetAllUserTokenSerialID(RbacServiceBean rbacServiceBean,
			ConcurrentLinkedQueue<RbacUser> rbacUserList, OutputStream os)
			throws IOException {
		byte[] tokenIdByteArray = RbacUserManager.getAllUserTokenSerialID(
				rbacServiceBean.getUserName(), rbacServiceBean.getPassword(),
				rbacUserList);
		os.write(tokenIdByteArray);
	}*/

	public void loggedCreateNewToken(ContainerLoggingWrapper containerWrapper,DataContainer dataOutput,
			ConcurrentLinkedQueue<RbacUser> rbacUserList)
			        throws IOException, LoginException, AuthenticationException
	{
				
	    DataContainer dataInput = containerWrapper.getDataContainer();
	    
		String applicationName = dataInput.getString(Rbac2LvMethod.APP_NAME.getMethodName());
		String userName = dataInput.getString(Rbac2LvMethod.USER.getMethodName());
		String password = dataInput.getString(Rbac2LvMethod.PASSWORD.getMethodName());
		
		
		        Token token = new Token(applicationName, userName, password);
		        
		    token.login();
		    RbacUserManager.addTokenToRbacUserList(token, rbacUserList);
		        
		    DataContainer tokenContainer = TokenEncoder.saveToContainer(token);
		    dataOutput.writeCluster(Rbac2LvMethod.TOKEN.getMethodName(), tokenContainer);   


		}

		
		
	public void loggedRemoveAllTokens(ContainerLoggingWrapper containerWrapper,
	        ConcurrentLinkedQueue<RbacUser> rbacUserList)
	                throws IOException 
	{

        DataContainer dataInput = containerWrapper.getDataContainer();

		String applicationName = dataInput.getString(Rbac2LvMethod.APP_NAME.getMethodName());
		String userName = dataInput.getString(Rbac2LvMethod.USER.getMethodName());
		String password = dataInput.getString(Rbac2LvMethod.PASSWORD.getMethodName());
				
		RbacUserManager.removeAllTokens(userName,password, applicationName, rbacUserList);
		
	}

	public void loggedRemoveThisToken(ContainerLoggingWrapper containerWrapper,
			ConcurrentLinkedQueue<RbacUser> rbacUserList)
			        throws IOException
	{

	    DataContainer dataInput = containerWrapper.getDataContainer();

	    String applicationName = dataInput.getString(Rbac2LvMethod.APP_NAME.getMethodName());
		String userName = dataInput.getString(Rbac2LvMethod.USER.getMethodName());
		String password = dataInput.getString(Rbac2LvMethod.PASSWORD.getMethodName());
	
		int tokenID = dataInput.getInt(Rbac2LvMethod.TOKEN_ID.getMethodName());
		
		RbacUserManager.deleteToken(applicationName, userName, password,tokenID, rbacUserList);		
	}

    /**
     * This method is called when it is needed to remove the token from the RbacUser list when the token 
     * is created with the rbac method in c++ by location
     * @param dataInput
     * @param rbacUserList
     * @throws IOException 
     */
    public void loggedRemoveTokenByLocation(ContainerLoggingWrapper containerWrapper, ConcurrentLinkedQueue<RbacUser> rbacUserList) 
            throws IOException 
    {

        DataContainer dataInput = containerWrapper.getDataContainer();

        String userName = dataInput.getString(Rbac2LvMethod.USER.getMethodName());
        String locationName = dataInput.getString(Rbac2LvMethod.LOCATION_NAME.getMethodName());
        int tokenID = dataInput.getInt(Rbac2LvMethod.TOKEN_ID.getMethodName());
        
        RbacUserManager.deleteTokenByLocation(userName,locationName,tokenID, rbacUserList);
        
        
    }
    
    public void loggedAddTokenByLocation(ContainerLoggingWrapper containerWrapper,
            DataContainer dataOutput, ConcurrentLinkedQueue<RbacUser> rbacUserList) 
                    throws IOException, LoginException
    {
 
        DataContainer dataInput = containerWrapper.getDataContainer();
                
        String userName = dataInput.getString(Rbac2LvMethod.USER.getMethodName());
        byte[] binaryToken = dataInput.getByteArr(Rbac2LvMethod.BINARY_TOKEN.getMethodName());
        
        Token token = new Token("", userName, "");
        //Create the token from the binary token
        token.getRbacFromBinaryToken(binaryToken);

        RbacUserManager.addTokenToRbacUserList(token, rbacUserList);
        
        DataContainer tokenContainer = TokenEncoder.saveToContainer(token);
        dataOutput.writeCluster(Rbac2LvMethod.TOKEN.getMethodName(), tokenContainer);       
    }   

}
