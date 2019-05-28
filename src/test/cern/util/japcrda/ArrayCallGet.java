package cern.util.japcrda;

import java.util.HashMap;
import java.util.Map;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterCharacteristics;
import cern.japc.core.ParameterException;
import cern.japc.core.Selector;
import cern.japc.core.spi.arraycall.ParameterArrayCallerManager;
import cern.japc.core.factory.ParameterCharacteristicsFactory;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;

public class ArrayCallGet {
	public static void main(String[] args) {
		ParameterFactory fact = ParameterFactory.newInstance();
		//create an ArrayCallerId
		String arCallId = ParameterArrayCallerManager.get().generateArrayCallerId();
		//create special parameter characteristics containing the ArrayCallerId
		Map<String, Object> addInfo = new HashMap<String, Object>();
		addInfo.put(ParameterCharacteristics.PARAMETER_CHARACTERISTIC_ARRAY_CALL_ID, arCallId);
		ParameterCharacteristics parChar = ParameterCharacteristicsFactory.getParameterCharacteristics(false, addInfo);
		//create parameters
		try {
			Parameter tp1 = fact.newParameter("BXFISC_0101/Acquisition", parChar);
			Parameter tp2 = fact.newParameter("BXFISC_0102/Acquisition", parChar);
		//	Parameter tp3 = fact.newParameter("Japc2Lv_T2-abcopm02/Mixed#C", parChar);
			
			Selector selector = SelectorFactory.newSelector("ALL");
			AcquiredParameterValue apv1 = tp1.getValue(selector);    //actual array get is done here
//			System.out.println(apv1);
			AcquiredParameterValue apv2 = tp2.getValue(selector);    //returns the value fetched before
//			System.out.println(apv2);
		//	AcquiredParameterValue apv3 = tp3.getValue(selector);    //returns the value fetched before
		//	System.out.println(apv3);
			
			
			//repeat the get for any of the parameters
			tp2.getValue(selector);    //actual array get is done here again
			
		} catch (ParameterException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
