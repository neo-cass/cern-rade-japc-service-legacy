package cern.japc.japc2lv.japcService;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.log4j.PropertyConfigurator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.BeanFactory;
import cern.japc.core.ParameterException;
import cern.japc.japc2lv.multisub.SubscriberTimeoutChecker;
import cern.japc.japc2lv.multisub.SubscriptionManager;
import cern.japc.japc2lv.multisub.blm.BlmExpertModelManager;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.encoderdecoder.DataContainerDecoder;
import cern.rade.datacoding.encoderdecoder.DataContainerEncoder;
import cern.rade.japcnaming.Japc2LvMethod;
import cern.rade.logging.ContainerLoggingWrapper;
import cern.servicetools.ExceptionSender;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;





public class JapcService extends HttpServlet 
{
    private static final long serialVersionUID = -2507045266500777040L;
    public static final Logger LOGGER = LoggerFactory.getLogger(JapcService.class);
    public static final String SUBSCRIBER_CHECKER_THREAD_NAME = "Subscription Checker Thread";

    private BlmExpertModelManager blmExpertModelManager;
    private SubscriberTimeoutChecker subscriberChecker;
    private Java2LvCaller java2LvCaller;
    private static List<String> blmExpertModelNames = new ArrayList<String>();
    private static List<String> blmExpertModelMagnetTypes = new ArrayList<String>();

    /**
     * List with names of the devices taken from the StandartExpertModel
     * @return list
     */
    public static List<String> getBlmExpertModelNames() 
    {
        return blmExpertModelNames;
    }

    /**
     * List of magnet types from the devices taken from StandartExpertModel
     * @return
     */
    public static List<String> getBlmExpertModelMagnetTypes()
    {
        return blmExpertModelMagnetTypes;
    }

    /**
     * Creates a JapcManager which works directly with JAPC, DIP and BLM API's
     *
     * @param java2LvCaller makes a call to JAPC, DIP, BLM based methods and prepare all inputs for direct invocation of
     *            the API's respectively in the Servlet class
     * @return JapcManager manager of JAPC, DIP and BLM API's
     */
    protected SubscriptionManager initSubcriptionManager(Java2LvCaller java2LvCaller) 
    {
        return java2LvCaller.getSubscriptionManager();
    }

    /**
     * Starts a subscriberCheckerThread for monitoring of sub status whether it's expired or still active. If a
     * subscription is expired the process will remove it from monitoring and release the memory
     *
     * @param subcriptionManager manager of JAPC, DIP and BLM API's
     */
    protected void startSubscriberCheckerThred(SubscriptionManager subcriptionManager) 
    {
        subscriberChecker = new SubscriberTimeoutChecker(subcriptionManager);
        Thread subscriberCheckerThread = new Thread(subscriberChecker);
        subscriberCheckerThread.setName(SUBSCRIBER_CHECKER_THREAD_NAME);
        subscriberCheckerThread.start();
        LOGGER.info("SubscriptionCheckerThread has been started");
    }

    /**
     * Generates a BLM model for distinguishing a type of magnets: cold, warm or collimator. Starts Quartz scheduller to
     * generate BLM model every hour
     *
     * @param servletContext context of current Servlet
     */
    protected void generateBlmModel(ServletContext servletContext) 
    {
        String standardExpertModel = blmExpertModelManager.getStandardExpertModel();

        String standardExpertModelRealPath = servletContext.getRealPath(standardExpertModel);
        String expertModelGenerated = blmExpertModelManager.getExpertModelGenerated();
        String expertModelGeneratedRealPath = servletContext.getRealPath(expertModelGenerated);

        blmExpertModelManager.setStandardExpertModelRealPath(standardExpertModelRealPath);
        blmExpertModelManager.setExpertModelGeneratedRealPath(expertModelGeneratedRealPath);

        blmExpertModelManager.loadBLMExpertData(blmExpertModelNames, blmExpertModelMagnetTypes);
        blmExpertModelManager.createBLMExpertModelFile();
    }

    /**
     * Creates a JapcManager which works directly with JAPC, DIP and BLM API's. Starts a subscriberCheckerThread for
     * monitoring of sub status whether it's expired or still active. Generates a BLM model for distinguishing a type of
     * magnets: cold, warm or collimator.
     *
     * @param config
     */
    @Override
    public void init(ServletConfig config)
            throws ServletException 
    {
        //Please check for the future if this annotation will be used or not!
       System.setProperty("japc.dirservice.desc.provider.enabled", "true");   

        // loading Log4j properties
        ServletContext servletContext = config.getServletContext();
        String webAppPath = servletContext.getRealPath("/");
        PropertyConfigurator.configure(webAppPath + "WEB-INF/log4j.properties");
        LOGGER.info("Japcservice initialization");

        // Loading Spring configuration
        ApplicationContext ctx = new ClassPathXmlApplicationContext("cern/japc-app.xml");

        // BeanFactoryLocator bfl = SingletonBeanFactoryLocator.getInstance("cern/all-spring.xml");
        LOGGER.info("All spring");

        // BeanFactoryReference bfr = bfl.useBeanFactory("cern.myapp");
        LOGGER.info("cern my app");


        LOGGER.info("bean done");
        java2LvCaller = (Java2LvCaller) ctx.getBean("java2LvCallerBean");
        SubscriptionManager subcriptionManager = initSubcriptionManager(java2LvCaller);
        startSubscriberCheckerThred(subcriptionManager);

        blmExpertModelManager = (BlmExpertModelManager) ctx.getBean("blmManagerBean");

        // Reading BLM data from file
        if (blmExpertModelManager.isNeedGenerateBML())
        {
            generateBlmModel(servletContext);
        } 
        
        
  
      
        super.init(config);
    }

    /**
     * Creates answer "OK dblvserv" to ServletChecker if there is "servletStatus" parameter.
     * Manages java2LvCaller to execute JAPC methods: INIT_SUB, INIT_SECURE_SUB, etc.
     * @param request
     * @param response
     */
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        InputStream is = null;
        DataInputStream dis = null;
        OutputStream os = null;
        DataOutputStream dos = null;
        String paramName = "";      
        
        
     
        try
        {                       
            String statusChecker = request.getParameter("servletStatus");
            os = response.getOutputStream();
            is = request.getInputStream();
            
            if (statusChecker == null || !statusChecker.equals("get status"))
            {
                dis = new DataInputStream(is);
                dos = new DataOutputStream(os);

                //Decoding information from LabVIEW
                DataContainer dataInput = DataContainerDecoder.decodeAsArray(dis);
                
                System.out.println(dataInput.toString());
               
                //Method name contains the operation to execute
                String methodNameStr = dataInput.getString(Japc2LvMethod.METHOD_NAME.getMethodName());
                
                System.out.println(methodNameStr);
                Japc2LvMethod methodName = Japc2LvMethod.getEnum(methodNameStr);
                DataContainer dataOutput = new DataContainer(ContainerType.ARRAY);
                //DataContainer should be wrapped to make Logging system work
                ContainerLoggingWrapper containerWrapper = new ContainerLoggingWrapper(dataInput,
                        request.getRemoteAddr());               
                
                System.out.println(methodName);
                if (methodName == null)
                {
                    throw new ServletException(methodNameStr + " method wasn't defined in "
                            + Japc2LvMethod.class.getSimpleName() + " class");
                } 
                else
                {
                    switch(methodName)
                    {
                        case OBTAIN_LVCLIENT:
                        {        
                            java2LvCaller.loggedObtainLvClient(containerWrapper, dataOutput);
                            //Encoding outputData to outputStream
                            DataContainerEncoder.encodeAsArray(dataOutput, dos);
                            break;
                        }
                        case INIT_SUB:
                        case INIT_SECURE_SUB:
                        case INIT_SECURE_FILTERING_SUB:
                        case INIT_ARRAY_CALL_SUBSCRIPTION:
                        case INIT_ARRAY_CALL_SECURE_SUBSCRIPTION:
                        case INIT_SECURE_SUB_BY_LOCATION:
                        case INIT_SECURE_FILTERING_SUB_BY_LOCATION:
                        {        
                            paramName = dataInput.getString(Japc2LvMethod.URL.getMethodName()) + " + " + dataInput.getString(Japc2LvMethod.SELECTOR.getMethodName());
                            java2LvCaller.loggedInitSubscription(containerWrapper);
                            break;        
                        }
                        case STOP_SUBSCRIPTION:
                        {
                            java2LvCaller.loggedStopSubscription(containerWrapper);
                            break;
                        }
                        case GET_PARAMETER:
                        case GET_SECURE_PARAMETER:
                        case GET_SECURE_BY_LOCATION_PARAMETER:
                        {        
                            System.out.println("IN GET:");
                            paramName = dataInput.getString(Japc2LvMethod.URL.getMethodName()) + " + "
                                    + dataInput.getString(Japc2LvMethod.SELECTOR.getMethodName());
                            System.out.println(paramName);
                            System.out.println(containerWrapper.toString());
                            java2LvCaller.loggedGetJParameter(containerWrapper, dataOutput);
                            System.out.println("After loggedGetJParameter");
                            //Encoding outputData to outputStream
                            System.out.println(dataOutput.toString());
                            DataContainerEncoder.encodeAsArray(dataOutput, dos);
                            break;
                        } 
                        case SET_PARAMETER:
                        case SET_SECURE_PARAMETER:
                        case SET_SECURE_BY_LOCATION_PARAMETER:
                        {
                                             
                            paramName = dataInput.getString(Japc2LvMethod.URL.getMethodName()) + " + "
                                    + dataInput.getString(Japc2LvMethod.SELECTOR.getMethodName());
                            
                            java2LvCaller.loggedSetJparameter(containerWrapper);
                            
                      //      dummyFunction();
                            break;
                        } 
                        case GET_DESCRIPTION:
                        {
                            paramName = dataInput.getString(Japc2LvMethod.URL.getMethodName());
                            java2LvCaller.loggedGetParameterDescription(containerWrapper, dataOutput);
                            //Encoding outputData to outputStream
                            DataContainerEncoder.encodeAsArray(dataOutput, dos);
                            break;
                        } 
                        default:
                        {
                            throw new ServletException(methodName + " method wasn't defined for "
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
        catch (ParameterException e) 
        {
            LOGGER.error(e.getMessage());
            ExceptionSender.sendErrorMessage(os, e, paramName);
        }
        catch (ServletException e) 
        {
            LOGGER.error(e.getMessage());
            ExceptionSender.sendErrorMessage(os, e);
        }
        catch (IOException e) 
        {
            LOGGER.error(e.getMessage());
            ExceptionSender.sendErrorMessage(os, e);
        }
        catch (IllegalArgumentException e)
        {
            LOGGER.error(e.getMessage());
            ExceptionSender.sendErrorMessage(os, e);
        }
        catch (Throwable e) 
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
            if (dos != null) 
            {
                try
                {
                    dos.close();
                }
                catch (IOException e)
                {
                    LOGGER.error(e.getMessage());
                }
            }
        }
    }

   
}
