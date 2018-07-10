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
public class IncaLoggerAnnotaited {
	public static Logger logger = LoggerFactory.getLogger(IncaLoggerAnnotaited.class);

	@Pointcut("within(cern.inca..*)")
	public void inInca2lv() {
	}

	@Pointcut("execution(* cern.inca.*.logged*(..))"
			+ " && args(action, ..)" + " && inInca2lv()")
	public void inca2lvLogging(LVSActionInfo action) {
	}
	
	@Around("inca2lvLogging(action)")
	public Object doBasicProfiling(ProceedingJoinPoint pjp, LVSActionInfo action)
			throws Throwable {
		Date myDate = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		String dateFormated = sdf.format(myDate);
		String actionName = action.getActionName();
		String actionMessage = action.getActionMessage();
		String clientMachineName = action.getClientMachineName();
		String userName = action.getUserName();
		String appName = action.getApplicationName();
		try {
			Object pjpVal = pjp.proceed();
			logger.info("[" + dateFormated + "]" + "\t" + "[OK]" + "\t" + "["
					+ actionName + "]" + "\t" + "[" + actionMessage + "]"
					+ "\t" + "[" + clientMachineName + "]" + "\t" + "["
					+ userName + "]" + "\t" + "[" + appName + "]");
			return pjpVal;
		} catch (Throwable e) {
			logger.info("[" + dateFormated + "]" + "\t" + "[ERR]" + "\t" + "["
					+ actionName + "]" + "\t" + "[" + actionMessage + "]"
					+ "\t" + "[" + e.getMessage() + "]" + "\t" + "["
					+ clientMachineName + "]" + "\t" + "[" + userName + "]"
					+ "\t" + "[" + appName + "]");
			Class<? extends Throwable> clazz = e.getClass();
			Constructor<? extends Throwable> constructor = clazz
					.getConstructor(String.class);
			String exceptionMessage = e.getMessage();
			Throwable newException = constructor.newInstance(exceptionMessage);
			throw newException;
		}
	}
}
