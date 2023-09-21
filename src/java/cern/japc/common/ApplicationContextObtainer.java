/**
 * Copyright (c) 2020 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.japc.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jmx.export.UnableToRegisterMBeanException;

import cern.japc.japc2lv.japcService.JapcService;
import cern.japc.japc2lv.japcService.Java2LvCaller;
import cern.japc.japc2lv.multisub.SubscriptionManager;

public class ApplicationContextObtainer {

    // static variable single_instance of type Singleton 
    private static ApplicationContextObtainer single_instance=null; 
    public static final Logger LOGGER = LoggerFactory.getLogger(JapcService.class);
    public ApplicationContext ctx;
    
    // private constructor restricted to this class itself 
    private ApplicationContextObtainer() 
    { 
        System.out.println("########## Calling App Context ###########");
        ctx = new ClassPathXmlApplicationContext("classpath:japc-app.xml");
    } 
  
    // static method to create instance of Singleton class 
    public static ApplicationContextObtainer GetInstance() 
    { 
        // To ensure only one instance is created 
        if (single_instance == null) 
        { 
            single_instance = new ApplicationContextObtainer(); 
        } 
        return single_instance; 
    } 
    
}
