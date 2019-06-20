package cern.japc.japc2lv.multisub.blm;

import java.sql.Timestamp;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.factory.MapParameterValueFactory;
import cern.japc.core.factory.SimpleParameterValueFactory;
import cern.japc.value.MapParameterValue;
import cern.japc.value.ParameterValue;
import cern.japc.value.SimpleParameterValue;
import cern.japc.core.spi.AcquiredParameterValueImpl;
import cern.lhc.concentration.blm.transform.MessageValue;

public class BlmApvFactory
{
	private static AcquiredParameterValue buildBlmApv(String url, BlmIntegrationTime integrationTime,
			MessageValue messageValue) 
	{
		SimpleParameterValue[] sps = new SimpleParameterValue[2];
		String[] fieldNames = new String[2];
		SimpleParameterValue spv = null;
		if (url.equals(BlmUrl.LOSS_URL.getBlmUrl()))
		{
			double[] lossData = BlmDataObtainer.getCompleteLoss(messageValue, integrationTime);
			spv = SimpleParameterValueFactory.newSimpleParameterValue(lossData);
			fieldNames[0] = BlmField.LOSS_FIELD_NAME.getBlmfieldName();
		} 
		else if (url.equals(BlmUrl.THRESHOLD_URL.getBlmUrl()))
		{
			double[] tresholdData = BlmDataObtainer.getTreshold(messageValue, integrationTime);
			spv = SimpleParameterValueFactory.newSimpleParameterValue(tresholdData);
			fieldNames[0] = BlmField.THRESHOLD_FIELD_NAME.getBlmfieldName();
		}
		else if (url.equals(BlmUrl.EXPERT_NAMES_URL.getBlmUrl()))
		{
			String[] expertNames = BlmDataObtainer.getExpertNames(messageValue);
			spv = SimpleParameterValueFactory.newSimpleParameterValue(expertNames);
			fieldNames[0] = BlmField.EXPERT_NAMES_FIELD_NAME.getBlmfieldName();
		}
		else
		{
			throw new IllegalArgumentException("Url " + url + " is unsupported");
		}
		long blmLongTimestamp = messageValue.getTimestamp();
		Timestamp blmTimestamp = new Timestamp(blmLongTimestamp);
		String blmStrTimestamp = blmTimestamp.toString();
		SimpleParameterValue spvBlmTimestamp = SimpleParameterValueFactory.newSimpleParameterValue(blmStrTimestamp);
		sps[0] = spv;
		sps[1] = spvBlmTimestamp;
		fieldNames[1] = BlmField.BLM_TIMESTAMP_FIELD_NAME.getBlmfieldName();
		ParameterValue pv = MapParameterValueFactory.newMapParameterValue(fieldNames,	sps);
		AcquiredParameterValueImpl apv = new AcquiredParameterValueImpl(BlmUrl.BLM_URL.getBlmUrl(), pv);
		return apv;
	}

	/** 
	 * For the case of BLM.LOSS_FILTERED (for the Losses plot fot the dashboard)
	 * @param lossGraph
	 * @param blmTimestamp
	 * @return
	 */
	private static AcquiredParameterValue buildTermalLossGraph(LossGraph lossGraph, long blmTimestamp) 
	{
		SimpleParameterValue[] sps = new SimpleParameterValue[5];

		SimpleParameterValue coldMagnetsParamValue = SimpleParameterValueFactory.newSimpleParameterValue(lossGraph.getColdMagnets());
		sps[0] = coldMagnetsParamValue;

		SimpleParameterValue warmMagnetsParamValue = SimpleParameterValueFactory.newSimpleParameterValue(lossGraph.getWarmMagnets());
		sps[1] = warmMagnetsParamValue;

		SimpleParameterValue yellowParamValue = SimpleParameterValueFactory.newSimpleParameterValue(lossGraph.getYellow());
		sps[2] = yellowParamValue;

		SimpleParameterValue redParamValue = SimpleParameterValueFactory.newSimpleParameterValue(lossGraph.getRed());
		sps[3] = redParamValue;

		Timestamp timestmp = new Timestamp(blmTimestamp);
		String blmStrTimestamp = timestmp.toString();
		SimpleParameterValue blmTimestampParamValue = SimpleParameterValueFactory.newSimpleParameterValue(blmStrTimestamp);
		sps[4] = blmTimestampParamValue;

		String[] fieldsNames = { LossGraph.COLD_MAGNETS_PART_NAME,
				LossGraph.WARM_MAGNETS_PART_NAME, LossGraph.YELLOW_PART_NAME,
				LossGraph.RED_PART_NAME, BlmField.BLM_TIMESTAMP_FIELD_NAME.getBlmfieldName()};
		
		ParameterValue pv = MapParameterValueFactory.newMapParameterValue(fieldsNames, sps);
		AcquiredParameterValueImpl apv = new AcquiredParameterValueImpl(BlmUrl.BLM_URL.getBlmUrl(), pv);
		return apv;
	}

	private static AcquiredParameterValue buildBlmApv(double[] lossArray,double[] tresholdArray, String[] fieldsNames, long blmTimestamp)
	{

		SimpleParameterValue[] sps = new SimpleParameterValue[3];

		SimpleParameterValue lossParamValue = SimpleParameterValueFactory.newSimpleParameterValue(lossArray);
		sps[0] = lossParamValue;
		SimpleParameterValue tresholdParamValue = SimpleParameterValueFactory.newSimpleParameterValue(tresholdArray);
		sps[1] = tresholdParamValue;

		Timestamp blmTimest = new Timestamp(blmTimestamp);
		String blmStrTimestamp = blmTimest.toString();
		SimpleParameterValue blmTimestampParamValue = SimpleParameterValueFactory.newSimpleParameterValue(blmStrTimestamp);
		sps[2] = blmTimestampParamValue;

		ParameterValue pv = MapParameterValueFactory.newMapParameterValue(fieldsNames, sps);
		AcquiredParameterValueImpl apv = new AcquiredParameterValueImpl(BlmUrl.BLM_URL.getBlmUrl(), pv);
		return apv;
	}

	public static AcquiredParameterValue build(String url, BlmIntegrationTime blmIntegrationTime,
			MessageValue messageValue)
	{
		long blmTimestamp = messageValue.getTimestamp();
		if (BlmUrl.BLM_URL.getBlmUrl().equals(url))
		{
			double[] lossArray = BlmDataObtainer.getCompleteLoss(messageValue, blmIntegrationTime);
			double[] tresholdArray = BlmDataObtainer.getTreshold(messageValue, blmIntegrationTime);
			String[] fieldNames = new String[] 
			        {
					BlmField.LOSS_FIELD_NAME.getBlmfieldName(),
					BlmField.THRESHOLD_FIELD_NAME.getBlmfieldName(),
					BlmField.BLM_TIMESTAMP_FIELD_NAME.getBlmfieldName()
					};
			return buildBlmApv(lossArray, tresholdArray, fieldNames, blmTimestamp);
			
		} 
		else if (BlmUrl.LOSS_FILTERD_URL.getBlmUrl().equals(url)) 
		{
			LossGraph lossGraph = BlmDataObtainer.getLossFiltered(messageValue, blmIntegrationTime);
			return buildTermalLossGraph(lossGraph, blmTimestamp);
		} 
		else if (BlmUrl.LOSS_URL.getBlmUrl().equals(url)
				|| BlmUrl.THRESHOLD_URL.getBlmUrl().equals(url)
				|| BlmUrl.EXPERT_NAMES_URL.getBlmUrl().equals(url))
		{
			return buildBlmApv(url, blmIntegrationTime, messageValue);
		} 
		else
		{
			throw new IllegalArgumentException("URL wasn't defined for blm2lv");
		}
	}
}
