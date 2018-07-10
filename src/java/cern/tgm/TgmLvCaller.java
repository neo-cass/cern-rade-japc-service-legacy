package cern.tgm;

import java.io.IOException;
import cern.rade.datacoding.DataContainer;
import cern.rade.japcnaming.Japc2LvMethod;
import cern.rade.logging.ContainerLoggingWrapper;
import cern.tgm.DirserviceInfo;
import cern.configdb.codir.BadConnectionException;
import cern.configdb.codir.BadQueryException;
import cern.configdb.codir.NoSuchDataException;
import cern.japc.ext.tgm.TgmUtil;

public class TgmLvCaller{
	/**
	 * Returns list of device for given device mask
	 * @param containerWrapper
	 * @param dataOutput
	 * @throws IOException
	 * @throws NoSuchDataException
	 * @throws BadConnectionException
	 * @throws BadQueryException
	 */
	public void loggedGetTriggerNames(ContainerLoggingWrapper containerWrapper,
			DataContainer dataOutput) throws IOException, NoSuchDataException, BadConnectionException, BadQueryException {
		DataContainer dataContainer = containerWrapper.getDataContainer();
		
		String deviceMask = dataContainer.getString(Tgm2LvMethods.DEVICE_MASK.getMethodName()); 
		
		String[] deviceArr = DirserviceInfo.getDeviceNames(
				"TriggerSignal", deviceMask);
		dataOutput.writeStringArr(Japc2LvMethod.DATA.getMethodName(), deviceArr);	
	}

	/**
	 * Returns TgmObj for given device name
	 * @param containerWrapper
	 * @param dataOutput
	 * @throws IOException
	 */
	public void loggedGetTgmObj(ContainerLoggingWrapper containerWrapper,
			DataContainer dataOutput) throws IOException {
		DataContainer dataContainer = containerWrapper.getDataContainer();
		String deviceName = dataContainer.getString(Tgm2LvMethods.DEVICE_NAME.getMethodName());
		
		
		TgmObj tgmObj = new TgmObj(TgmUtil.getTgmMachineName(deviceName));
		tgmObj.encodeTgmObj(dataOutput);		
	}

}
