/**
 * Copyright (c) 2018 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.rade.logging;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Aspect
public class ListeningMonitor {

    public static Logger logger = LoggerFactory.getLogger(ListeningMonitor.class);

    @Pointcut("within(cern....*")
    public void Listener()
    {}
    
//    @Pointcut("execution(* cern.RequestListener*(..))" + " && args(rqdata, ..) && Listener()")
 //   public void RequestLogging(RequestData rqdata)
 //   {}
    
   // @Around("RequestLogging(rqdata)")
   // public Object doBasicProfiling(ProceedingJoinPoint pjp, ListeningMonitorInfo info)
   // {}
}