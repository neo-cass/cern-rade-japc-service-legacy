package cern.rade.logging;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.rmi.RemoteException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.remoting.RemoteAccessException;
import org.springframework.remoting.RemoteProxyFailureException;
import org.springframework.util.ReflectionUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class LsaLoggerAnnotated 
{
	public static Logger logger = LoggerFactory.getLogger(LsaLoggerAnnotated.class);

	@Pointcut("within(cern.lsa..*)")
	public void inLsa2lv()
	{
	}

	@Pointcut("execution(* cern.lsa.*.logged*(..))"
			+ " && args(action, ..)" + " && inLsa2lv()")
	public void lsa2lvLogging(LVSActionInfo action) 
	{
	}	

    @Pointcut("within(cern.rbac..*)")
    public void inRbac() 
    {  
    }
    
    @Pointcut("execution(* cern.rbac.*.logged*(..))"
            + " && args(action, ..) && inRbac()")
    public void rbacLogging(LVSActionInfo action)
    {
    }
    
	@Around("lsa2lvLogging(action) || rbacLogging(action)")
	public Object doBasicProfiling(ProceedingJoinPoint pjp, LVSActionInfo action)
			throws Throwable 
	{
		Date myDate = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		String dateFormated = sdf.format(myDate);
		String actionName = action.getActionName();
		String actionMessage = action.getActionMessage();
		String clientMachineName = action.getClientMachineName();
		String userName = action.getUserName();
		String appName = action.getApplicationName();
		try 
		{
			Object pjpVal = pjp.proceed();
			logger.info("[" + dateFormated + "]" + "\t" + "[OK]" + "\t" + "["
					+ actionName + "]" + "\t" + "[" + actionMessage + "]"
					+ "\t" + "[" + clientMachineName + "]" + "\t" + "["
					+ userName + "]" + "\t" + "[" + appName + "]");
			return pjpVal;
		} 
		catch(RemoteAccessException ex)
		{
		    throw new RemoteAccessException("Problem accesing to the RMI service. The problem could be RBAC access");
		}
		catch(NoSuchMethodException ex)
		{
		    throw new RemoteProxyFailureException("No matching RMI stub method found ", ex);		    
		}
		catch (Throwable e)
		{
			logger.info("[" + dateFormated + "]" + "\t" + "[ERR]" + "\t" + "["
					+ actionName + "]" + "\t" + "[" + actionMessage + "]"
					+ "\t" + "[" + e.getMessage() + "]" + "\t" + "["
					+ clientMachineName + "]" + "\t" + "[" + userName + "]"
					+ "\t" + "[" + appName + "]");
			Class<? extends Throwable> clazz = e.getClass();
			Constructor<? extends Throwable> constructor = clazz.getConstructor(String.class);
			String exceptionMessage = e.getMessage();
			Throwable newException = constructor.newInstance(exceptionMessage);
			throw e;
		}
	}
}
