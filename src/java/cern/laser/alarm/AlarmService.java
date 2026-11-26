package cern.laser.alarm;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentLinkedQueue;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jmx.export.UnableToRegisterMBeanException;

import cern.japc.common.ApplicationContextObtainer;
import cern.japc.core.ParameterException;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.encoderdecoder.DataContainerDecoder;
import cern.rade.japcnaming.Japc2LvMethod;
import cern.rade.logging.ContainerLoggingWrapper;
import cern.servicetools.ExceptionSender;

/**
 * Servlet for Alarm palette
 * @author vshaipov
 *
 */
public class AlarmService extends HttpServlet
{
	private static final long serialVersionUID = -5007130595448792982L;
	private static final Logger LOGGER = LoggerFactory.getLogger(AlarmService.class);
	private static ConcurrentLinkedQueue<AlarmWrapper> alarmWrapperList = new ConcurrentLinkedQueue<AlarmWrapper>();
	private static AlarmCaller alarmCaller;

	public static ConcurrentLinkedQueue<AlarmWrapper> getAlarmWrapperList()
	{
		return alarmWrapperList;
	}

	@Override
	public void init() throws ServletException
	{
	    try {
                ApplicationContextObtainer  aco = ApplicationContextObtainer.GetInstance();
                ApplicationContext ctx = aco.ctx;
//        	    ApplicationContext ctx = new ClassPathXmlApplicationContext("cern/japc-app.xml");
        		alarmCaller = (AlarmCaller) ctx.getBean("alarmCallerBean");
            } 
	    catch (UnableToRegisterMBeanException e) 
            {
                LOGGER.error(e.getMessage());
            }
	}

/**
 * Processes HTTPPost request form LabVIEW. Executes commands from LabVIEW
 */
	@Override
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException
	{
		DataInputStream dis = null;
		OutputStream os = null;
		InputStream is = null;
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
				Alarm2LvMethods methodName = Alarm2LvMethods
						.getEnum(methodNameStr);
				ContainerLoggingWrapper containerWrapper = new ContainerLoggingWrapper(dataInput, request.getRemoteAddr());
				if (methodName == null) 
                {
                    throw new ServletException(methodNameStr
                            + " method wasn't defined in "
                            + AlarmService.class.getSimpleName() + " class");
                }
				else 
				{
    				switch(methodName)
    				{
    				    case ACTIVATE_ALARM: 
        				{
        					alarmCaller.loggedActivateAlarm(containerWrapper);
        					break;
        				} 
    				    case TERMINATE_ALARM:
        				{
        					alarmCaller.loggedTerminateAlarm(containerWrapper);
        					break;
        				}
    				    case TERMINATE_ALL:
        				{
        					alarmCaller.loggedTerminateAll(containerWrapper);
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
		    LOGGER.error(e.getMessage());
			ExceptionSender.sendErrorMessage(os, e);
		}
		catch (ServletException e) 
		{
		    LOGGER.error(e.getMessage());
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (ParameterException e)
		{
		    LOGGER.error(e.getMessage());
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
        }
        
	}
}
