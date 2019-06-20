package cern.japc.japc2lv.japcinformation;

import java.util.ArrayList;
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
import cern.accsoft.timing.tgm.TgmException;
import cern.japc.core.DeviceDescriptor;
import cern.japc.ext.tgm.TgmUtil;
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
	    // maybe
	    DeviceClassService deviceClassService = CcdaClient.newInstance().getService(DeviceClassService.class);
	    DeviceClass deviceClass = deviceClassService.findByNameAndVersion(deviceName,"0");
	    
	    List<DeviceClassProperty> propcs;
	    propcs = deviceClass.getDeviceClassProperties();
	    // You can directly access its device class properties

	    String [] names = new String[propcs.size()];
	    
	    for (int k = 0; k < propcs.size(); k++)
	    {
	        names[k] = propcs.get(k).toString();
	    }

		String[] devisePropertyNamesArr = new String[names.length];
		for (int i = 0; i < devisePropertyNamesArr.length; i++) 
		{
			devisePropertyNamesArr[i] = names[i].split(" ")[0];
			if (devisePropertyNamesArr[i] == null)
			{
				devisePropertyNamesArr[i] = "null";
			}
		}
		return devisePropertyNamesArr;
	}

	/**
	 * Gets active cycles
	 * @param deviceName
	 * @return
	 * @throws TgmException
	 */
	public String[] readDeviceCycleNames(String deviceName)
			throws TgmException
	{
	    
        System.setProperty("japc.dirservice.desc.provider.enabled", "true");        

		DeviceDescriptor deviceDescriptor = ParameterFactory.newInstance()
				.getDeviceDescriptor(deviceName);
		String tgmName = deviceDescriptor.getTgmName();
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
				throw new TgmException("The cycles coudn't be obtained "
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
