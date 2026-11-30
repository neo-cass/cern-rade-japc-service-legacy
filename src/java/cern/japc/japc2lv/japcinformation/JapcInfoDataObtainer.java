package cern.japc.japc2lv.japcinformation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.accsoft.ccs.ccda.client.core.CcdaClient;
import cern.accsoft.ccs.ccda.client.device.DeviceClassService;
import cern.accsoft.ccs.ccda.client.device.DeviceService;
import cern.accsoft.ccs.ccda.client.model.device.Device;
import cern.accsoft.ccs.ccda.client.model.device.DeviceClass;
import cern.accsoft.ccs.ccda.client.model.device.DeviceClassInfo;
import cern.accsoft.ccs.ccda.client.model.device.DeviceClassProperty;
import cern.accsoft.ccs.ccda.client.model.device.PropertyField;
import cern.timing.client.TimingException;
import cern.japc.core.DeviceDescriptor;
import cern.tgm.TgmUtil;
import cern.japc.core.factory.ParameterFactory;

/**
 * Extracts data from TgmUtil
 * 
 * @author ${user} 
 * @version $Revision$, $Date$, $Author$
 */
public class JapcInfoDataObtainer
{

    private final static Logger LOGGER = LoggerFactory.getLogger(JapcInfoDataObtainer.class);
    
    /**
     * Gets list of device's properties
     * @param deviceName
     * @return
     * @throws BadConnectionException
     * @throws NoSuchDataException
     */
	public String[] readDevicePopertyNames(String deviceName)
			throws Exception
	{

	    DeviceService deviceService = CcdaClient.newInstance().getService(DeviceService.class);
	    Device dv = deviceService.findByName(deviceName);
	    String device_class_name = dv.getDeviceClassInfo().getName();
	    String device_version = dv.getDeviceClassInfo().getVersion();
	    DeviceClassService deviceClassService = CcdaClient.newInstance().getService(DeviceClassService.class);
	    DeviceClass deviceClass = deviceClassService.findByNameAndVersion(device_class_name,device_version);
	    
	    List<DeviceClassProperty> propcs;
	    propcs = deviceClass.getDeviceClassProperties();
	    // You can directly access its device class properties

	    String [] names = new String[propcs.size()];
	   
	    for (int k = 0; k < propcs.size(); k++)
	    {
	        names[k] = propcs.get(k).getName();
	        if (names[k] == null) { 
	            names[k] = "null";
	        }
	    }

		return names;
	}
	
    public List <String[]>readDeviceFieldsAndTypes(String deviceName, String property)
            throws Exception
    {
        // maybe
        
        DeviceService deviceService = CcdaClient.newInstance().getService(DeviceService.class);
        Device dv = deviceService.findByName(deviceName);
        String device_class_name = dv.getDeviceClassInfo().getName();
        String device_version = dv.getDeviceClassInfo().getVersion();
        DeviceClassService deviceClassService = CcdaClient.newInstance().getService(DeviceClassService.class);
        DeviceClass deviceClass = deviceClassService.findByNameAndVersion(device_class_name,device_version);
        String[] names = null;
        String[] datatypes = null;
        

        List<DeviceClassProperty> propcs;
        propcs = deviceClass.getDeviceClassProperties();
        
        for(int k = 0; k < propcs.size(); k++)
        {
            if(propcs.get(k).getName().equals(property))
            {
                
                List<PropertyField> fields = allFields(propcs.get(k));
                names = new String[fields.size()];
                datatypes = new String[fields.size()];
                
                for (int m = 0; m < fields.size(); m++) {
                    names[m] = fields.get(m).getName();
                    datatypes[m] = fields.get(m).getPrimitiveDataType().toString();
                }
                
                
            }
        }
        return Arrays.asList(names, datatypes);

     }

    /**
     * All fields of a property, as the removed CCDA getPropertyFields() returned them: the data fields plus the
     * contextual fields (e.g. updateFlags, cycleName) that LabVIEW clients expect.
     */
    static List<PropertyField> allFields(DeviceClassProperty property)
    {
        List<PropertyField> fields = new ArrayList<PropertyField>(property.getDataFields());
        fields.addAll(property.getContextualFields());
        return fields;
    }
	/**
	 * Gets active cycles
	 * @param deviceName
	 * @return
	 * @throws TimingException
	 */
	public String[] readDeviceCycleNames(String deviceName)
			throws TimingException
	{
	    
        //System.setProperty("japc.ccs.descriptors.enabled", "true");        

		DeviceDescriptor deviceDescriptor = ParameterFactory.newInstance()
				.getDeviceDescriptor(deviceName);
		String tgmName = deviceDescriptor.getTimingDomain();
		String[] groups = TgmUtil.getTgmGroups(tgmName);
		
	

		ArrayList<String> cyclesList = new ArrayList<String>();
		for (int i = 0; i < groups.length; i++) {
			String[] acivesCycles;
			try {
			    
				acivesCycles = TgmUtil.getActiveCycles(tgmName, groups[i]);
//	            System.out.println("Group!" + acivesCycles);



				for (int j = 0; j < acivesCycles.length; j++)
				{
					String cycle = tgmName + "." + groups[i] + "."
					+ acivesCycles[j];
					cyclesList.add(cycle);
				}
			} 
			catch (Exception e)
			{
			    LOGGER.error(e.getMessage());
				throw new TimingException("The cycles coudn't be obtained "
						+ e.getMessage());
			}
		}
		String[] cycles = new String[cyclesList.size()];
		cyclesList.toArray(cycles);
		return cycles;
	}

	public String[] readMachineNames()
	{
		return TgmUtil.getTgmMachineNames();
	}

	public String[] readGroupNames(String machineName)
	{
		return TgmUtil.getTgmGroups(machineName);
	}

	public String[] readAllCycles(String machineName, String groupName)
	{
		return TgmUtil.getLinesforMachineGroup(machineName, groupName);
	}

	public String[] readActiveCycles(String machineName, String groupName) 
	        throws Exception
	{
		return TgmUtil.getActiveCycles(machineName, groupName);
	}

}
