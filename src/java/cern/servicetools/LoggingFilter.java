package cern.servicetools;

import java.io.IOException;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.appender.FileAppender;
import org.apache.logging.log4j.core.layout.PatternLayout;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingFilter implements Filter 
{

	private String logFileName = "";
	private static Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

	
	private String getCurrentTime()
	{
		String DATE_FORMAT_NOW = "yyyy-MM-dd HH:mm:ss";
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT_NOW);
		return sdf.format(cal.getTime());
	}

	private String getServletName(String uri)
	{
		return uri;
	}
	
	private String getServletAction(String servletName)
	{
		return "";
	}

	private void writeLog (String remoteAddress, String servletName, String action)
	{		   
		logger.info(getCurrentTime() + "\t" + remoteAddress + "\t" + servletName + "\t"
						+ action);
	}

	@Override
	public void destroy() {
        writeLog("server", "LoggingFilter", "destroy");		        
	}

	/*This method examines the request headers, customize the request object or response object(if it wishes to modify
	 * headers or data      
	 */
	@Override
	public void doFilter(ServletRequest request, ServletResponse response,FilterChain chain) 
	        throws IOException, ServletException
	{		
		if (request instanceof HttpServletRequest)
		{
			
			HttpServletRequest httpRequest = (HttpServletRequest)request;
			
			String servletName = getServletName(httpRequest.getServletPath());
									
			writeLog(request.getRemoteAddr(), servletName, getServletAction(servletName));			
		}
		//calls doFilter chain object
		chain.doFilter(request, response);
    }

	@Override
	public void init(FilterConfig config) throws ServletException
	{
		logFileName = config.getInitParameter("loggerFile");

		try 
		{
			FileAppender fileappender = FileAppender.newBuilder()
					.setName("LoggingFilterFile")
					.withFileName(logFileName)
					.setLayout(PatternLayout.newBuilder().withPattern("%m%n").build())
					.build();
			fileappender.start();
			((org.apache.logging.log4j.core.Logger) LogManager.getLogger(LoggingFilter.class)).addAppender(fileappender);
		}
		catch (RuntimeException e) 
		{
			e.printStackTrace();
		}
		
		writeLog("server", "LoggingFilter", "init");
	}

}
