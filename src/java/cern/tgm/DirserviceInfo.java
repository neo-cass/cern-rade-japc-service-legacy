package cern.tgm;

import java.util.List;
import java.util.stream.Collectors;

import cern.accsoft.ccs.ccda.client.core.CcdaClient;
import cern.accsoft.ccs.ccda.client.core.exception.CcdaClientException;
import cern.accsoft.ccs.ccda.client.core.search.SearchBuilder;
import cern.accsoft.ccs.ccda.client.device.DeviceService;
import cern.accsoft.ccs.ccda.client.model.device.Device;


public class DirserviceInfo
{

	/**
	 * Getting device names corresponding to the input class name
	 * 
	 * @param className
	 *            a class name is used for getting all corresponding device
	 *            names
	 * @return the device names
	 * @throws Exception
	 */
	public static String[] getDeviceNames(String className, String deviceName) throws Exception
	{
		String querry = "classname like '" + className
				+ "' and devicename like '" + deviceName + "'";
		String order = "devicename";
		String[] deviceNames = null;
		List<String> deviceNamesList = null;
		DeviceService deviceService =  CcdaClient.newInstance().getService(DeviceService.class);
		try
		{
		    List<Device> devices = deviceService.search(querry);
		    deviceNamesList = devices.stream().map(Device::getName).distinct().filter(value -> value != null).sorted().collect(Collectors.toList());
		    
		    for(int i = 0; i < deviceNamesList.size(); i++) {
		        deviceNames[i] = deviceNamesList.get(i).toString();
		    }
		    
		    //deviceNames = ControlDevice.getDeviceNames(querry, order);
		} 
		catch (CcdaClientException e)
		{
			throw new Exception(e.toString());
		}
		return deviceNames;
	}

	/**
	 * Getting the Timing System name using the name of the device
	 * 
	 * @param deviceName
	 *            the name of device
	 * @return the name of Timing System corresponding to the device
	 */
	public String getTimingSystem(String deviceName)
	{
	    DeviceService deviceService =  CcdaClient.newInstance().getService(DeviceService.class);

		try
		{
		    Device controlDevice = deviceService.findByName(deviceName);
			// ControlDevice controlDevice = ControlDevice.getControlDevice(deviceName);
		    return controlDevice.getTimingDomain();
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}

	public static void main(String[] args)
	{
	       
		 DirserviceInfo info = new DirserviceInfo();

		int value = 1;
		switch (value)
		{
    		case 1:
    			String[] names;
    			try
    			{
    				names = info.getDeviceNames("%TriggerSignal%", "%");
//    				for (int i = 0; i < names.length; i++) 
//    				{
//    					System.out.println(names[i]);
//    				}
    			} 
    			catch (Exception e) 
    			{
    				e.printStackTrace();
    			}
    			break;
    		case 2:
    			String timingSystem = info.getTimingSystem("SX.SCY-TS");
    		//	System.out.println(timingSystem);
    			break;
    		default:
    			break;
		}
	}
}
