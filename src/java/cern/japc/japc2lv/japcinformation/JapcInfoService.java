package cern.japc.japc2lv.japcinformation;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.accsoft.timing.tgm.TgmException;
import cern.configdb.codir.BadConnectionException;
import cern.configdb.codir.NoSuchDataException;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataContainer;
import cern.rade.datacoding.encoderdecoder.DataContainerDecoder;
import cern.rade.datacoding.encoderdecoder.DataContainerEncoder;
import cern.rade.japcnaming.Japc2LvMethod;
import cern.rade.logging.ContainerLoggingWrapper;
import cern.servicetools.ExceptionSender;

/**
 * Servlet for JAPC Info commands.
 * This is related with the vis in TGM palette.
 *
 * @author ${user}
 * @version $Revision$, $Date$, $Author$
 */
public class JapcInfoService extends HttpServlet 
{
	private static final long serialVersionUID = 7272686536822757794L;
	private final JapcInfoLvCaller japcInfoLvCaller = new JapcInfoLvCaller();
	private static final Logger LOGGER = LoggerFactory.getLogger(JapcInfoService.class);

	/**
	 * Executes LabVIEW commands and returns results
	 */
	@Override
    public void service(HttpServletRequest request, HttpServletResponse response)
	{
		InputStream is = null;
		OutputStream os = null;
		DataInputStream dis = null;
		DataOutputStream dos = null;
		
		
//		System.out.println("here- japcInfo");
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
				Japc2LvMethod methodName = Japc2LvMethod.getEnum(methodNameStr);
				DataContainer dataOutput = new DataContainer(ContainerType.ARRAY);

				ContainerLoggingWrapper containerWrapper = new ContainerLoggingWrapper(dataInput, request.getRemoteAddr());
				
				
//				System.out.println("JAPC INFO: " + methodName);
//                System.out.println("JAPC INFO: " + methodName);

                
				switch(methodName)
				{
				
				    case GET_DEVICE_PROPERTIES:
    				{
    					japcInfoLvCaller.readDevicePopertyNames(containerWrapper, dataOutput);
    					dos = new DataOutputStream(os);
    					DataContainerEncoder.encodeAsArray(dataOutput, dos);
    					break;
    				}
				    case GET_DEVICE_ACTIVE_CYCLES:
    				{
    					japcInfoLvCaller.readCycleNames(containerWrapper, dataOutput);
//    					System.out.println("deviceGet it");
    					dos = new DataOutputStream(os);
    					DataContainerEncoder.encodeAsArray(dataOutput, dos);
    					break;
    				}
				    case GET_MACHINE_NAMES:
    				{
    					japcInfoLvCaller.readMachineNames(containerWrapper, dataOutput);
    					dos = new DataOutputStream(os);
    					DataContainerEncoder.encodeAsArray(dataOutput, dos);
    					break;
    				}
				    case GET_GROUPS:
    				{
    					japcInfoLvCaller.readGroupNames(containerWrapper, dataOutput);
    					dos = new DataOutputStream(os);
    					DataContainerEncoder.encodeAsArray(dataOutput, dos);
    					break;
    				}
				    case GET_ALL_CYCLES:
    				{
    					japcInfoLvCaller.readAllCycles(containerWrapper, dataOutput);
    					dos = new DataOutputStream(os);
    					DataContainerEncoder.encodeAsArray(dataOutput, dos);
    					break;
    				}
				    case GET_ACTIVE_CYCLES:
    				{
    					japcInfoLvCaller.readActiveCycles(containerWrapper, dataOutput);
    					dos = new DataOutputStream(os);
    					DataContainerEncoder.encodeAsArray(dataOutput, dos);
    					break;
    				}
    				default:
    				{
    					throw new ServletException(methodName
    							+ " method wasn't defined for "
    							+ this.getClass().getSimpleName());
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
		catch (BadConnectionException e)
		{
		    LOGGER.error(e.getMessage());
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (NoSuchDataException e)
		{
		    LOGGER.error(e.getMessage());
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (TgmException e) 
		{
		    LOGGER.error(e.getMessage());
			ExceptionSender.sendErrorMessage(os, e);
		}
		catch (ServletException e)
		{
		    LOGGER.error(e.getMessage());
			ExceptionSender.sendErrorMessage(os, e);
		} 
		catch (Exception e)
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
