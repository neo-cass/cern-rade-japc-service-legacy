package cern.japc.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.japc.core.spi.jmx.MBeanRegistry;

/**
 * Sets the JMX application name of JAPC from the "app.id" context parameter of web.xml and unregisters the JAPC MBeans
 * when the application is stopped. Local replacement of the listener of japc-servlet (EOL for LS3), same behaviour.
 */
public class JapcServletContextListener implements ServletContextListener {

    private static final Logger LOG = LoggerFactory.getLogger(JapcServletContextListener.class);
    private static final String APP_ID_PARAM = "app.id";

    @Override
    public void contextInitialized(ServletContextEvent event) {
        ServletContext context = event.getServletContext();
        String appId = context.getInitParameter(APP_ID_PARAM);
        MBeanRegistry.get().setJmxAppName(appId);
        LOG.info("Application {} is initialized", appId);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        MBeanRegistry.get().unregisterAll(LOG);
        ServletContext context = event.getServletContext();
        String appId = context.getInitParameter(APP_ID_PARAM);
        LOG.info("Application {} is shut down", appId);
        // flush the async log queues (Log4j disables its JVM shutdown hook inside a servlet container)
        org.apache.logging.log4j.LogManager.shutdown();
    }
}
