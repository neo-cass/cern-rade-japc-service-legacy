package cern.japc.japc2lv.apvobtainer;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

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
import cern.japc.japc2lv.japcinformation.JapcInfoDataObtainer;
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

	    System.setProperty(ParameterFactory.SYSPROP_JAPC_CCS_DESCRIPTORS_ENABLED, "true");
		Parameter parameter = getJAPCParameter(url);

		ValueDescriptor valueDescriptor = parameter.getValueDescriptor();

		Type type = null;

		try 
		{
		    type = valueDescriptor.getType();
		}
		catch(Exception e) 
		{
		    type = Type.SIMPLE;
		    throw new ParameterException("NullPointer type = " + e.getMessage());
		}
		String[] names;
		String[] dataTypes;
		
		if (valueDescriptor.getType() == Type.MAP || valueDescriptor.getType() == Type.SIMPLE)
		{
			MapDescriptor mapDescriptor = (MapDescriptor)valueDescriptor;
			names = mapDescriptor.getNames();
			dataTypes = new String[names.length];

			for (int i = 0; i < names.length; i++)
			{
				SimpleDescriptor simpleDescriptor = mapDescriptor.get(names[i]);
				String fieldType;
				fieldType = simpleDescriptor.getValueType().toString();
				if ( simpleDescriptor.getEnumType() != null )
				{
				    fieldType +=  "(" +  simpleDescriptor.getEnumType().getBitSize() + ")";
				}
				dataTypes[i] = fieldType;
			}
		} 

		else
		{
			throw new ParameterException("Unknown descriptor type = " + type.toString());
		}

		return new JapcParameterDescriptor(type, names, dataTypes);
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
		if(selector.toString().length() == 0)
		{
		    System.out.println("no selector");
		}
		return p.getValue(sl);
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
			throw new ParameterException(e);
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
            throw new ParameterException(e);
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
	public void setParameter(MapParameterValue mpv, String url, String selector) throws ParameterException 
	{

	    Parameter p = ParameterFactory.newInstance().newParameter(url);      
	    Selector sl = SelectorFactory.newSelector(selector);
	    
	    System.out.println("Jestem tu: "  + mpv.getString());
	    
	    p.setValue(sl, mpv);

	}
	public void setSimpleParameter(SimpleParameterValue spv, String url, String selector) throws ParameterException 
    {

        Parameter p = ParameterFactory.newInstance().newParameter(url);      
        Selector sl = SelectorFactory.newSelector(selector);
        
        System.out.println("Jestem tu spv: "  + spv.getString());
        
        p.setValue(sl, spv);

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
	public void setSecureParameter(MapParameterValue mpv, String url,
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
			setParameter(mpv, url, selector);
		} 
		catch (ParameterException e)
		{		    
			throw new ParameterException(e);
		} 
		finally
		{
		    MiddleTierRbaTokenHolder.clear();
		}
	}
	
	public void setSSecureParameter(SimpleParameterValue mpv, String url,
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
            System.out.println("Henlo222");
            System.out.println("sp222v? " + mpv.getString());
            setParameter(mpv, url, selector);
        } 
        catch (ParameterException e)
        {           
            throw new ParameterException(e);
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
    public void setSecureParameterByLocation(MapParameterValue mpv, String url,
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
            setParameter(mpv, url, selector);
        }
        catch (ParameterException e)
        {
            throw new ParameterException(e);
        } 
        finally 
        {
            MiddleTierRbaTokenHolder.clear();
        }
    }
}
