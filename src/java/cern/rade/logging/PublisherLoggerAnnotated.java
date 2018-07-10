/**
 * Copyright (c) 2015 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.rade.logging;

import java.lang.reflect.Constructor;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Aspect
public class PublisherLoggerAnnotated 
{

    private static Logger LOGGER = LoggerFactory.getLogger(PublisherLoggerAnnotated.class);
    
    @Pointcut("execution(* cern.japc.java2lv.publisher.servlet.*(ContainerLoggingWrapper, ..))" 
               + " && args(action, ..)" )
    public void publisherLogging(LVSActionInfo action)
    {
        
    }
    
    @Around("publisherLogging(action)")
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
            Object retVal = pjp.proceed();
            LOGGER.info("[" + dateFormated + "]" + "\t" + "[OK]" + "\t" + "["
                    + actionName + "]" + "\t" + "[" + actionMessage + "]"
                    + "\t" + "[" + clientMachineName + "]" + "\t" + "["
                    + userName + "]" + "\t" + "[" + appName + "]");
            return retVal;
        }
        catch(Throwable e)
        {
            LOGGER.info("[" + dateFormated + "]" + "\t" + "[ERR]" + "\t" + "["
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
