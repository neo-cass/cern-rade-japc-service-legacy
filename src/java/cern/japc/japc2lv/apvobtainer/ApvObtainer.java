package cern.japc.japc2lv.apvobtainer;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

import cern.accsoft.ccs.ccda.client.core.CcdaClient;
import cern.accsoft.ccs.ccda.client.device.DeviceClassService;
import cern.accsoft.ccs.ccda.client.device.DeviceService;
import cern.accsoft.ccs.ccda.client.model.device.Device;
import cern.accsoft.ccs.ccda.client.model.device.DeviceClass;
import cern.japc.core.AcquiredParameterValue;
import cern.japc.value.MapParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.Selector;
import cern.japc.value.SimpleDescriptor;
import cern.japc.value.SimpleParameterValue;
import cern.japc.value.ValueDescriptor;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;
import cern.japc.value.MapDescriptor;
import cern.japc.value.Type;
import cern.rbac.RbacService;
import cern.rbac.RbacUser;
import cern.rbac.RbacUserManager;
import cern.rbac.Token;
import cern.rbac.common.RbaToken;
import cern.rbac.util.holder.MiddleTierRbaTokenHolder;


/**
 * Get and set information from AcquiredParameter
 *
 * @author ${user}
 * @version $Revision$, $Date$, $Author$
 */
public class ApvObtainer
{

	/**
	 * Extracts parameter type, field names and data types for given URL.
	 * It is used for gettting the Japc parameter description in (ParamDescription.vi).
	 * @param url
	 * @return parameter type, field names and data types as JapcParameterDescriptor
	 * @throws ParameterException 
	 * @throws Exception 
	 */
	public JapcParameterDescriptor getParameterDescriptor (String url) throws ParameterException 
	{
       List<String> names = new ArrayList<String>();
       List<String> dataTypes= new ArrayList<String>();
       Type type = Type.SIMPLE;
	    try
	    {
            DeviceService deviceService = CcdaClient.newInstance().getService(DeviceService.class);
            Device device = deviceService.findByName(url);
            DeviceClassService deviceClassService = CcdaClient.newInstance().getService(DeviceClassService.class);
            DeviceClass deviceClass = deviceClassService.findByNameAndVersion(device.getDeviceClassInfo().getName(),device.getDeviceClassInfo().getVersion());        
            // You can directly access its device class properties
            deviceClass.getDeviceClassProperties().forEach(deviceClassProperty -> 
            {
                        String property = deviceClassProperty.getName();
                        deviceClassProperty.getDataFields()
                                .forEach(deviceClassPropertyField -> 
                                {
                                    names.add(property + "#" + deviceClassPropertyField.getName());
                                    dataTypes.add(deviceClassPropertyField.getDataType() +":"+ deviceClassPropertyField.getPrimitiveDataType());
                                });
                        
                    });
	    }
		catch(Exception e) 
		{
		    throw new ParameterException(url, "NullPointer type = " + e.getMessage());
		}

	    String[] nameArray = new String[ names.size() ];
	    names.toArray( nameArray );
	    String[] dataTypesArray = new String[ dataTypes.size() ];
	    dataTypes.toArray( dataTypesArray );
		return new JapcParameterDescriptor(type, nameArray, dataTypesArray);
	}


	/**
	 * Gets JAPC Parameter for URL for the ParamDescription.vi
	 * @param url
	 * @return
	 * @throws ParameterException
	 */
	private Parameter getJAPCParameter(String url)
	        throws ParameterException
	{
		ParameterFactory fac = ParameterFactory.newInstance();
        return fac.newParameter(url);
	}


	/**
	 * Gets AcquiredParameterValue for URL and Selector
	 * @param url
	 * @param selector
	 * @return
	 * @throws ParameterException
	 */
	public AcquiredParameterValue getJparameter(String url, String selector) throws ParameterException
	{
		Parameter p = ParameterFactory.newInstance().newParameter(url);
		Selector sl = SelectorFactory.newSelector(selector);
		AcquiredParameterValue apv = p.getValue(sl);
		return apv;
	}

	/**
	 * Gets AcquiredParameterValue for RBAC-protected URL and Selector.
	 * Login, password and requiredTokenId are used to setup RBAC token.
	 * @param url
	 * @param selector
	 * @param login
	 * @param password
	 * @param requiredTokenId
	 * @return
	 * @throws ParameterException
	 */
	public AcquiredParameterValue getJparameter(String url, String selector,
			                                    String login, String password, int requiredTokenId)
			                                    throws ParameterException
	{
		Token token = RbacUserManager.getRequredToken(login, password,
				requiredTokenId, RbacService.getRbacUserList());
		if (token == null) 
		{
			throw new IllegalArgumentException("Required token wasn't obtained");
		}
		MiddleTierRbaTokenHolder.set(token.getRbaToken());
		try
		{
			return getJparameter(url, selector);
		}
		catch (ParameterException e) 
		{
			throw new ParameterException(url, e);
		}
		finally 
		{
		    MiddleTierRbaTokenHolder.clear();
		}
	}
	
	/**
	 * Get the parameter using rbac protection, when the token was created by location
	 * @param url url of the device
	 * @param selector selector for the device
	 * @param login user name
	 * @param locationName location name where the token was created
	 * @param tokenId serialID from the token
	 * @return
	 * @throws ParameterException
	 */
    public AcquiredParameterValue getJparameterByLocation(String url, String selector,
            String login, String locationName, int tokenId)
            throws ParameterException 
    {
        Token token = RbacUserManager.getRequiredToken(login, locationName,
                tokenId, RbacService.getRbacUserList());
        if (token == null)
        {
            throw new IllegalArgumentException("Required token wasn't obtained");
        }
        MiddleTierRbaTokenHolder.set(token.getRbaToken());
        try
        {
            return getJparameter(url, selector);
        }
        catch (ParameterException e)
        {
            throw new ParameterException(url, e);
        } 
        finally 
        {
            MiddleTierRbaTokenHolder.clear();
        }
    }

	/**
	 * Sets AcquiredParameterValue to url and selector
	 * @param apv
	 * @param url
	 * @param selector
	 * @throws ParameterException
	 */
	public void setParameter(SimpleParameterValue spv, MapParameterValue mpv, String url, String selector) throws ParameterException 
	{

	    Parameter p = ParameterFactory.newInstance().newParameter(url);      
	    Selector sl = SelectorFactory.newSelector(selector);
	    
	    if(p.getValueDescriptor().getType() == Type.SIMPLE)
	    {
	        p.setValue(sl, spv);
	    }
	    else
	    {
	        p.setValue(sl, mpv); 
	    }

	}

	/**
	 * Sets AcquiredParameterValue to RBAC-protected URL and Selector.
	 *
	 * @param apv
	 * @param url
	 * @param selector
	 * @param login
	 * @param password
	 * @param requiredTokenId
	 * @throws ParameterException
	 */
	public void setSecureParameter(SimpleParameterValue spv, MapParameterValue mpv, String url,
			String selector, String login, String password, int requiredTokenId)
			throws ParameterException 
	{
		ConcurrentLinkedQueue<RbacUser> rbacUserList = RbacService
				.getRbacUserList();
		Token token = RbacUserManager.getRequredToken(login, password,
				requiredTokenId, rbacUserList);
		
		RbaToken rbaToken = token.getRbaToken();	

	
		MiddleTierRbaTokenHolder.set(rbaToken);
		try
		{
			setParameter(spv, mpv, url, selector);
		} 
		catch (ParameterException e)
		{		    
			throw new ParameterException(url, e);
		} 
		finally
		{
		    MiddleTierRbaTokenHolder.clear();
		}
	}
	

    
	 /**
     * Sets AcquiredParameterValue to RBAC-protected URL and Selector.
     * Used when the token is created by location because it uses the location name to retrieve the 
     * specific token from the list.
     * 
     * @param apv
     * @param url 
     * @param selector 
     * @param login user name
     * @param location location name where the token is created
     * @param requiredTokenId serialID of the token
     * @throws ParameterException
     */
    public void setSecureParameterByLocation(SimpleParameterValue spv, MapParameterValue mpv, String url,
            String selector, String login, String location, int tokenId)
            throws ParameterException 
    {
        ConcurrentLinkedQueue<RbacUser> rbacUserList = RbacService
                .getRbacUserList();
        Token token = RbacUserManager.getRequiredToken(login, location, tokenId, rbacUserList);
        RbaToken rbaToken = token.getRbaToken();
        //Use the rbac token
        MiddleTierRbaTokenHolder.set(rbaToken);
        try 
        {
            setParameter(spv, mpv, url, selector);
        }
        catch (ParameterException e)
        {
            throw new ParameterException(url, e);
        } 
        finally 
        {
            MiddleTierRbaTokenHolder.clear();
        }
    }
}
