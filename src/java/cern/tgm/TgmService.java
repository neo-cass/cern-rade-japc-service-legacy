package cern.tgm;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.access.BeanFactoryLocator;
import org.springframework.beans.factory.access.BeanFactoryReference;
import org.springframework.beans.factory.access.SingletonBeanFactoryLocator;

import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.encoderdecoder.DataContainerDecoder;
import cern.rade.datacoding.encoderdecoder.DataContainerEncoder;
import cern.rade.japcnaming.Japc2LvMethod;
import cern.rade.logging.ContainerLoggingWrapper;
import cern.servicetools.ExceptionSender;
import cern.configdb.codir.BadConnectionException;
import cern.configdb.codir.BadQueryException;
import cern.configdb.codir.NoSuchDataException;
import cern.japc.core.ParameterException;

public class TgmService extends HttpServlet {
	private static final long serialVersionUID = 3197579448555183091L;
	private TgmLvCaller tgmLvCaller;
    public static final Logger LOGGER = LoggerFactory.getLogger(TgmService.class);


	@Override
	public void init() throws ServletException {
		BeanFactoryLocator bfl = SingletonBeanFactoryLocator
				.getInstance("cern/all-spring.xml");
		BeanFactoryReference bfr = bfl.useBeanFactory("cern.myapp");
		BeanFactory beanFactory = bfr.getFactory();

		tgmLvCaller = (TgmLvCaller) beanFactory.getBean("tgmCallerBean");
	}

	@Override
	protected void doPost(HttpServletRequest request,	HttpServletResponse response) 
	        throws ServletException, IOException 
	{
		InputStream is = null;
		OutputStream os = null;
		DataInputStream dis = null;
		DataOutputStream dos = null;
		
		
//		System.out.println("here!!!!");
		try
		{
			String statusChecker = request.getParameter("servletStatus");
			os = response.getOutputStream();
			is = request.getInputStream();
			if (statusChecker == null || !statusChecker.equals("get status")) 
			{
				dis = new DataInputStream(is);
				
				DataContainer dataInput = DataContainerDecoder.decodeAsArray(dis);
				String methodNameStr=dataInput.getString(Japc2LvMethod.METHOD_NAME.getMethodName());
				Tgm2LvMethods methodName = Tgm2LvMethods.getEnum(methodNameStr); 	
				DataContainer dataOutput = new DataContainer(ContainerType.ARRAY); 
				
				ContainerLoggingWrapper containerWrapper = new ContainerLoggingWrapper(dataInput, request.getRemoteAddr());
				if (methodName == null)
                {
                    throw new ServletException(methodNameStr
                            + " method wasn't defined in "
                            + TgmService.class.getSimpleName() + " class");
                } 
				else
				{
				    switch(methodName)				
    				{   
        				case GET_TRIGGER_NAMES:
        				{
        					tgmLvCaller.loggedGetTriggerNames(containerWrapper, dataOutput);
        					dos = new DataOutputStream(os);
        					DataContainerEncoder.encodeAsArray(dataOutput, dos);
        					break;
        				} 
        				case GET_TGM_OBJECT:
        				{
        					tgmLvCaller.loggedGetTgmObj(containerWrapper, dataOutput);
        					dos = new DataOutputStream(os);
        					DataContainerEncoder.encodeAsArray(dataOutput, dos);
        					break;
        				} 
        				default: 
        				{
        					throw new ServletException(methodNameStr
        							+ " method wasn't defined for "
        							+ this.getClass().getSimpleName());
        				}
    				}
				}
			} 
			else
			{
				os.write("OK dblvserv".getBytes());
			}
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (NoSuchDataException e)
		{
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (BadConnectionException e)
		{
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (BadQueryException e)
		{
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);
		}
		catch (ServletException e) 
		{
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (ParameterException e)
		{
			e.printStackTrace();
			ExceptionSender.sendErrorMessage(os, e);
		} catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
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
            if (dis != null)
            {
                try 
                {
                    dis.close();
                }
                catch (IOException e) 
                {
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
