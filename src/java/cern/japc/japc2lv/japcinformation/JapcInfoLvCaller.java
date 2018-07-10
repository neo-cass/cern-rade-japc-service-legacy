package cern.japc.japc2lv.japcinformation;

import java.io.IOException;

import cern.accsoft.timing.tgm.TgmException;
import cern.configdb.codir.BadConnectionException;
import cern.configdb.codir.NoSuchDataException;
import cern.rade.datacoding.DataContainer;
import cern.rade.japcnaming.Japc2LvMethod;
import cern.rade.logging.ContainerLoggingWrapper;


/**
 * Executes commands which came from Servlet
 *
 */
public class JapcInfoLvCaller {
	private final JapcInfoDataObtainer japcInfoDataObtainer = new JapcInfoDataObtainer();

	/**
	 * Returns list of cycles for device. Decode init data from containerWrapper. Encode data to outputData.
	 * @param containerWrapper
	 * @param outputData
	 * @throws IOException
	 * @throws TgmException
	 */
	public void readCycleNames(ContainerLoggingWrapper containerWrapper,
			DataContainer outputData)
			throws IOException, TgmException {

		DataContainer dataContainer = containerWrapper.getDataContainer();
		String deviceName = dataContainer.getString(Japc2LvMethod.DEVICE_NAME.getMethodName());
		String[] cycles = japcInfoDataObtainer.readDeviceCycleNames(deviceName);
//
		
//		System.out.println("Cycles:" + cycles.length);
		
		outputData.writeStringArr(Japc2LvMethod.DATA.getMethodName(), cycles);
	}

	/**
	 * Returns list of properties for device. Decode init data from containerWrapper. Encode data to outputData.
	 * @param containerWrapper
	 * @param outputData
	 * @throws IOException
	 * @throws BadConnectionException
	 * @throws NoSuchDataException
	 */
	public void readDevicePopertyNames(ContainerLoggingWrapper containerWrapper,
			DataContainer outputData)
			throws IOException, BadConnectionException, NoSuchDataException {

		DataContainer dataContainer = containerWrapper.getDataContainer();
		String deviceName = dataContainer.getString(Japc2LvMethod.DEVICE_NAME.getMethodName());

		String[] devicePopertyNamesArr = japcInfoDataObtainer
				.readDevicePopertyNames(deviceName);

		outputData.writeStringArr(Japc2LvMethod.DATA.getMethodName(), devicePopertyNamesArr);
	}

	/**
	 * Returns list of machine names. Decode init data from containerWrapper. Encode data to outputData.
	 * @param containerWrapper
	 * @param outputData
	 * @throws IOException
	 */
	public void readMachineNames(ContainerLoggingWrapper containerWrapper,
			DataContainer outputData) throws IOException {
		String[] machineNames = japcInfoDataObtainer.readMachineNames();
		outputData.writeStringArr(Japc2LvMethod.DATA.getMethodName(), machineNames);
	}

	/**
	 * Returns groups for machine. Decode init data from containerWrapper. Encode data to outputData.
	 * @param containerWrapper
	 * @param dataOutput
	 * @throws IOException
	 */
	public void readGroupNames(ContainerLoggingWrapper containerWrapper,
			DataContainer dataOutput) throws IOException {
		DataContainer dataContainer = containerWrapper.getDataContainer();
		String machineName = dataContainer.getString(Japc2LvMethod.MACHINE_NAME.getMethodName());
		String[] groups = japcInfoDataObtainer.readGroupNames(machineName);
		dataOutput.writeStringArr(Japc2LvMethod.DATA.getMethodName(), groups);
	}

	/**
	 * Returns all cycles for group and machine. Decode init data from containerWrapper. Encode data to outputData.
	 * @param containerWrapper
	 * @param dataOutput
	 * @throws IOException
	 */
	public void readAllCycles(ContainerLoggingWrapper containerWrapper,
			DataContainer dataOutput) throws IOException {
		DataContainer dataContainer = containerWrapper.getDataContainer();
		String machineName = dataContainer.getString(Japc2LvMethod.MACHINE_NAME.getMethodName());
		String groupName = dataContainer.getString(Japc2LvMethod.GROUP_NAME.getMethodName());
		String[] cycles = japcInfoDataObtainer.readAllCycles(machineName, groupName);
		dataOutput.writeStringArr(Japc2LvMethod.DATA.getMethodName(), cycles);
	}

	/**
	 * Returns active cycles for group and machine. Decode init data from containerWrapper. Encode data to outputData.
	 * @param containerWrapper
	 * @param dataOutput
	 * @throws Exception
	 */
	public void readActiveCycles(ContainerLoggingWrapper containerWrapper,
			DataContainer dataOutput) throws Exception {
		DataContainer dataContainer = containerWrapper.getDataContainer();
		String machineName = dataContainer.getString(Japc2LvMethod.MACHINE_NAME.getMethodName());
		String groupName = dataContainer.getString(Japc2LvMethod.GROUP_NAME.getMethodName());
		String[] cycles = japcInfoDataObtainer.readActiveCycles(machineName, groupName);
		dataOutput.writeStringArr(Japc2LvMethod.DATA.getMethodName(), cycles);
	}
}
