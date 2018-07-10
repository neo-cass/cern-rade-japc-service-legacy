package cern.tgm;

import cern.configdb.codir.BadConnectionException;
import cern.configdb.codir.BadQueryException;
import cern.configdb.codir.ControlDevice;
import cern.configdb.codir.NoSuchDataException;

public class DirserviceInfo
{

	/**
	 * Getting device names corresponding to the input class name
	 * 
	 * @param className
	 *            a class name is used for getting all corresponding device
	 *            names
	 * @return the device names
	 * @throws NoSuchDataException
	 * @throws BadConnectionException
	 * @throws BadQueryException
	 */
	public static String[] getDeviceNames(String className, String deviceName)
			throws NoSuchDataException, BadConnectionException,	BadQueryException 
	{
		String querry = "classname like '" + className
				+ "' and devicename like '" + deviceName + "'";
		String order = "devicename";
		String[] deviceNames = null;
		try
		{
			deviceNames = ControlDevice.getDeviceNames(querry, order);
		} 
		catch (NoSuchDataException e)
		{
			throw new NoSuchDataException("the array of Device Name coudn't be obtained");
		}
		catch (BadConnectionException e) 
		{
			throw new BadConnectionException("the array of Device Name coudn't be obtained");
		}
		catch (BadQueryException e) 
		{
			throw new BadQueryException("the array of Device Name coudn't be obtained");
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
		try
		{
			ControlDevice controlDevice = ControlDevice.getControlDevice(deviceName);
			return controlDevice.getTimingSystem();
		} 
		catch (BadConnectionException e)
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
    			catch (NoSuchDataException e) 
    			{
    				e.printStackTrace();
    			}
    			catch (BadConnectionException e)
    			{
    				e.printStackTrace();
    			} 
    			catch (BadQueryException e) 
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
