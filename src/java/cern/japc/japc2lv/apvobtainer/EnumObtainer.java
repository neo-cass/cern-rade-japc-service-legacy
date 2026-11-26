package cern.japc.japc2lv.apvobtainer;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import cern.japc.value.ValueDescriptor;
import cern.japc.value.EnumItem;
import cern.japc.value.EnumType;
import cern.japc.value.SimpleDescriptor;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.factory.ParameterFactory;

/**
 * Obtains data from Enum
 */
public class EnumObtainer 
{

    /**
     * Returns Enum item index
     * @param url
     * @param enumItemValue
     * @return
     * @throws ParameterException
     */
	public EnumItem getEnumItem(String url, String enumItemValue)
			throws ParameterException
	{
		Parameter p = ParameterFactory.newInstance().newParameter(url);
		SimpleDescriptor enumValueDescriptor = (SimpleDescriptor) p.getValueDescriptor();
		EnumType enumType = enumValueDescriptor.getEnumType();
		return enumType.valueOf(enumItemValue);
	}

	/**
	 * Returns enum items
	 * @param url
	 * @return
	 * @throws ParameterException
	 */
	public List<String> getAllEnumItems(String url)
			throws ParameterException 
	{
		Parameter p = ParameterFactory.newInstance().newParameter(url);
		ValueDescriptor valueDescr = p.getValueDescriptor();
		// inject
		ArrayList<String> enumItems = new ArrayList<String>();
		if (valueDescr instanceof SimpleDescriptor && ((SimpleDescriptor) valueDescr).getEnumType() != null)
		{
			SimpleDescriptor evd = (SimpleDescriptor) valueDescr;
			for (int i = 0; i < evd.getEnumType().values().size(); i++) 
			{
				Set<EnumItem> items = evd.getEnumType().values();
				for (EnumItem item : items) 
				{
					enumItems.add(item.toString());
				}
			}
		}
		if (enumItems.isEmpty())
		{
			return null;
		} 
		else 
		{
			return enumItems;
		}
	}

}
