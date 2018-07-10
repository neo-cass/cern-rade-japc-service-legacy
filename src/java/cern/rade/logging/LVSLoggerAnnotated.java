package cern.rade.logging;

import java.lang.reflect.Constructor;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class LVSLoggerAnnotated 
{

	public static Logger logger = LoggerFactory.getLogger(LVSLoggerAnnotated.class);

	@Pointcut("within(cern.japc.japc2lv..*)")
	public void inJapc2lv()
	{
	}

	@Pointcut("execution(* cern.japc.japc2lv.japcService.*.logged*(..))"
			+ " && args(action, ..)" + " && inJapc2lv()")
	public void japc2lvLogging(LVSActionInfo action)
	{
	}

	@Pointcut("within(cern.tgm..*)")
	public void inTgm() 
	{
	}

	@Pointcut("execution(* cern.tgm.*.logged*(..))"
			+ " && args(action, ..) && inTgm()")
	public void tgmLogging(LVSActionInfo action) 
	{
	}

	@Pointcut("within(cern.laser..*)")
	public void inLaser() 
	{
	}

	@Pointcut("execution(* cern.laser.alarm.*.logged*(..))"
			+ " && args(action, ..) && inLaser()")
	public void laserLogging(LVSActionInfo action)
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
	
	
	@Around("japc2lvLogging(action) || tgmLogging(action) || laserLogging(action) || rbacLogging(action)")
	public Object doBasicProfiling(ProceedingJoinPoint pjp, LVSActionInfo action)
			throws Throwable 
	{
	    System.out.println("dupa2");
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
			System.out.println("acion: " + actionName + "client " + clientMachineName);
			return pjpVal;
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
			throw newException;
		}
	}
}
