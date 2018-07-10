package cern.laser.alarm;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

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
import cern.japc.ParameterException;
import cern.laserlw.base.message.AlarmCacheStatus;
import cern.laserlw.source.AlarmSource;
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
	private static SourceManager sourceMan;

	public static ConcurrentLinkedQueue<AlarmWrapper> getAlarmWrapperList()
	{
		return alarmWrapperList;
	}

	@Override
	public void init() throws ServletException
	{
		BeanFactoryLocator bfl = SingletonBeanFactoryLocator.getInstance("cern/all-spring.xml");
		BeanFactoryReference bfr = bfl.useBeanFactory("cern.myapp");
		BeanFactory beanFactory = bfr.getFactory();
		alarmCaller = (AlarmCaller) beanFactory.getBean("alarmCallerBean");
		sourceMan = new SourceManager();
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
			        DataContainer container = containerWrapper.getDataContainer();
			        String alarmSource = container.getString(Alarm2LvMethods.ALARM_SOURCE.getMethodName());
			        String problemKey = container.getString(Alarm2LvMethods.PROBLEM_KEY.getMethodName());
			        
			        if(alarmSource != null)
			        {    
			            sourceMan.initSource(alarmSource);
			      
			            AlarmSource source = sourceMan.getSourceByName(alarmSource);
			            
			            if(source != null)
			            {
			                AlarmWrapper alarmWrapper = sourceMan.getAlarmWrapper();
			                AlarmCacheStatus alarm = alarmWrapper.init(source, problemKey);

        			        switch(methodName)
            				{
                				    case ACTIVATE_ALARM: 
                    				{
                    					alarmCaller.loggedActivateAlarm(source, alarm);
                    					break;
                    				} 
                				    case TERMINATE_ALARM:
                    				{
                    					alarmCaller.loggedTerminateAlarm(source, alarm);
                    					alarmWrapper.removeAlarm(alarm);
                    					break;
                    				}
                				    case TERMINATE_ALL:
                    				{
                    				    List<AlarmCacheStatus> alarmList = alarmWrapper.getAlarmList();
                    					alarmCaller.loggedTerminateAll(source, alarmList);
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
