package cern.japc.japc2lv.multisub.rdasub;

import cern.japc.AcquiredParameterValue;
import cern.japc.ParameterValue;
import cern.japc.Selector;
import cern.japc.SimpleParameterValue;
import cern.japc.ValueHeader;
import cern.japc.factory.ParameterValueFactory;
import cern.japc.spi.AcquiredParameterValueImpl;
import cern.japc.spi.ValueHeaderImpl;
/**
 * 
 * @author vshaipov
 *
 * @param <T>
 */
public class ApvBuilder<T> {
	/**
	 * Building a primitive AcquiredParameterValue consisting of one field
	 * @param value a value to be introduced to an AcquiredParameterValue 
	 * @param fieldName a name of field introduced
	 * @param url url of the device keeping a value to be introduced to an AcquiredParameterValue
	 * @return a primitive AcquiredParameterValue consisting of one field
	 */
	public AcquiredParameterValue buildApv(T value, String fieldName, String url, String selector, long acqStamp, long cycleStamp) {
		SimpleParameterValue[] sps = new SimpleParameterValue[1];
		String[] fieldNames = new String[1];
		SimpleParameterValue spv = ParameterValueFactory
				.newParameterValue(value);
		fieldNames[0] = fieldName;
		sps[0] = spv;
		ParameterValue pv = ParameterValueFactory.newParameterValue(fieldNames,
				sps);
		AcquiredParameterValueImpl apv = new AcquiredParameterValueImpl(url, pv);
		Selector sl = ParameterValueFactory.newSelector(selector); 
		ValueHeader vh = new ValueHeaderImpl(acqStamp, cycleStamp, sl);
		apv.setHeader(vh);
		return apv;
	}
}
