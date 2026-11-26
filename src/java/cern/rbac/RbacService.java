package cern.rbac;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentLinkedQueue;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.ServletException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jmx.export.UnableToRegisterMBeanException;

import cern.japc.common.ApplicationContextObtainer;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.encoderdecoder.DataContainerDecoder;
import cern.rade.datacoding.encoderdecoder.DataContainerEncoder;
import cern.rade.logging.ContainerLoggingWrapper;
import cern.rbac.ExpiredTokenChekingThread;
import cern.rbac.RbacCaller;
import cern.rbac.RbacUser;
import cern.servicetools.ExceptionSender;

/**
 * @version 1.0.1
 * @author vshaipov
 * 
 */
public class RbacService extends HttpServlet
{
	private static final long serialVersionUID = -7536814925445497302L;
	private Logger LOGGER = LoggerFactory.getLogger(RbacService.class);
	private static ConcurrentLinkedQueue<RbacUser> rbacUserList = new ConcurrentLinkedQueue<RbacUser>();
	private RbacCaller rbacCaller;

	public static ConcurrentLinkedQueue<RbacUser> getRbacUserList() 
	{
		return rbacUserList;
	}

	@Override
	public void init() 
	        throws ServletException
	{
		// spring config
	    try {
                ApplicationContextObtainer  aco = ApplicationContextObtainer.GetInstance();
                ApplicationContext ctx = aco.ctx;
//        	    ApplicationContext ctx = new ClassPathXmlApplicationContext("cern/japc-app.xml");
        		rbacCaller = (RbacCaller) ctx.getBean("rbacCallerBean");
        
        		LOGGER.info("[RBAC SERVICE] Starting expired token checker");
        		ExpiredTokenChekingThread tokenChekingThread = new ExpiredTokenChekingThread();
        		tokenChekingThread.setName("Expired token checker");
        		tokenChekingThread.start();
        		LOGGER.info("[RBAC SERVICE] Started expired token checker");
            } catch (UnableToRegisterMBeanException e) 
            {
                LOGGER.error(e.getMessage());
            }
	}

	@Override
	public void service(ServletRequest request, ServletResponse response)
			throws ServletException
	{
		OutputStream os = null;
		InputStream is = null;
		DataInputStream dis = null;
		DataOutputStream dos = null;
		try
		{
			String statusChecker = request.getParameter("servletStatus");
			os = response.getOutputStream();
			is = request.getInputStream();
			if (statusChecker == null || !statusChecker.equals("get status"))
			{			
				dis = new DataInputStream(is);
				
				DataContainer dataInput = DataContainerDecoder.decodeAsArray(dis);
				String methodNameStr=dataInput.getString(Rbac2LvMethod.METHOD_NAME.getMethodName());
				Rbac2LvMethod methodName = Rbac2LvMethod.getEnum(methodNameStr); 	
				
				DataContainer dataOutput = new DataContainer(ContainerType.ARRAY);  
				
                ContainerLoggingWrapper containerWrapper = new ContainerLoggingWrapper(dataInput, request.getRemoteAddr());
                   
				switch(methodName)
				{
				    case CREATE_NEW_TOKEN:
    				{
    					rbacCaller.loggedCreateNewToken(containerWrapper, dataOutput, rbacUserList);
    					dos = new DataOutputStream(os);
    					DataContainerEncoder.encodeAsArray(dataOutput, dos);
    					break;    					
    				} 
				    case REMOVE_ALL_TOKENS:
    				{
    					rbacCaller.loggedRemoveAllTokens(containerWrapper,  rbacUserList);
    					break;
    				}
    				case REMOVE_TOKEN_BY_ID:
    				{
    					rbacCaller.loggedRemoveThisToken(containerWrapper,  rbacUserList);
    					break;
    				}
    				case ADD_TOKEN_BY_LOCATION:
    				{
    				    rbacCaller.loggedAddTokenByLocation(containerWrapper, dataOutput, rbacUserList);
                        dos = new DataOutputStream(os);
                        DataContainerEncoder.encodeAsArray(dataOutput, dos);
                        break;
    				}
    				case REMOVE_TOKEN_BY_LOCATION:
    				{
    				    rbacCaller.loggedRemoveTokenByLocation(containerWrapper,rbacUserList);
    				    break;
    				}
    				default: 
    				{
    					throw new ServletException(methodName
    							+ " method wasn't defined for "
    							+ this.getClass().getSimpleName());
    				}				
				}				
			}
			else 
			{
				os.write("OK dblvserv".getBytes());
			}
	/*	} catch (LoginException e) {
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);*/
		} 
		catch (IOException e)
		{
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (Throwable e)
		{
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);
		} 
		finally 
		{
		    if(is != null) 
		    {
                try 
                {
                    is.close();
                } 
                catch (IOException e)
                {
                    LOGGER.error(e.getMessage());
                }
            }
            if (dis != null) {
                try {
                    dis.close();
                } catch (IOException e) {
                    LOGGER.error(e.getMessage());
                }
            }
            if(os != null)
            {
                try
                {
                    os.close();
                } 
                catch (IOException e)
                {
                    LOGGER.error(e.getMessage());
                }
            }
            if (dos != null)
            {
                try
                {
                    dos.close();
                } 
                catch (IOException e)
                {
                    LOGGER.error(e.getMessage());
                }
            }
        }
        
	}
}
