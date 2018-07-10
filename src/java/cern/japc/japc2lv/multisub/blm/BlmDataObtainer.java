package cern.japc.japc2lv.multisub.blm;

import java.util.Collections;
import java.util.List;
import cern.japc.japc2lv.japcService.JapcService;
import cern.lhc.concentration.blm.transform.MessageValue;
import cern.lhc.concentration.blm.transform.MonitorData;

/**
 * 
 * @author vshaipov
 *
 */
public class BlmDataObtainer
{
	public static double[] getCompleteLoss(MessageValue messageValue, BlmIntegrationTime integrationTime)
	{
		MonitorData[] monitorData = messageValue.getActualMonitorsDcumOrdered();
		double[] lossArray = new double[monitorData.length];
		double loss = Double.MAX_VALUE;
		for (int i = 0; i < lossArray.length; i++) 
		{
			double[] alllosses = monitorData[i].getLosses();
			loss = alllosses[integrationTime.getPosition()];
			lossArray[i] = loss;
		}
		return lossArray;
	}

	public static String[] getExpertNames(MessageValue messageValue)
	{
		MonitorData[] monitorData = messageValue.getActualMonitorsDcumOrdered();
		String[] expertNames = new String[monitorData.length];
		for (int i = 0; i < monitorData.length; i++) 
		{
			expertNames[i] = monitorData[i].getExpertName();
		}
		return expertNames;
	}
	
	public static LossGraph getLossFiltered(MessageValue messageValue, BlmIntegrationTime integrationTime) 
	{
		MonitorData[] monitorData = messageValue.getActualMonitorsDcumOrdered();
		LossGraph lossGraph = new LossGraph(monitorData.length);
		List<String> expertModelNames = JapcService.getBlmExpertModelNames();
		List<String> magnetTypes = JapcService.getBlmExpertModelMagnetTypes();

		double lossValue = 0;
		double thresholdValue = 0;	
				
		for (int i = 0; i < monitorData.length; i++) 
		{
			String expertName = monitorData[i].getExpertName();
			
			int index = Collections.binarySearch(expertModelNames, expertName);
			
			if (index >= 0)
			{
				lossValue = monitorData[i].getLosses()[integrationTime.getPosition()];				
				thresholdValue = monitorData[i].getThresholds()[integrationTime.getPosition()];
				int magnetType = Integer.valueOf(magnetTypes.get(index));
				lossGraph.insertTermalElement(i, lossValue, thresholdValue,	magnetType);
			} 				
		}

		return lossGraph;		
	}

	public static double[] getTreshold(MessageValue messageValue, BlmIntegrationTime integrationTime)
	{
		MonitorData[] monitorData = messageValue.getActualMonitorsDcumOrdered();
		double[] tresholdArray = new double[monitorData.length];
		double treshold = Double.MAX_VALUE;
		for (int i = 0; i < tresholdArray.length; i++)
		{
			treshold = monitorData[i].getThresholds()[integrationTime.getPosition()];
			tresholdArray[i] = treshold;
		}
		return tresholdArray;
	}
}
