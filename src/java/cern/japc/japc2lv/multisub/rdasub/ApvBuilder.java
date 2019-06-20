package cern.japc.japc2lv.multisub.rdasub;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.value.ParameterValue;
import cern.japc.core.Selector;
import cern.japc.value.SimpleParameterValue;
import cern.japc.core.ValueHeader;
import cern.japc.core.factory.MapParameterValueFactory;
import cern.japc.core.factory.SelectorFactory;
import cern.japc.core.factory.SimpleParameterValueFactory;
import cern.japc.core.spi.AcquiredParameterValueImpl;
import cern.japc.core.spi.ValueHeaderImpl;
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
		SimpleParameterValue spv = SimpleParameterValueFactory
				.newSimpleParameterValue(value);
		fieldNames[0] = fieldName;
		sps[0] = spv;
		ParameterValue pv = MapParameterValueFactory.newMapParameterValue(fieldNames,
				sps);
		AcquiredParameterValueImpl apv = new AcquiredParameterValueImpl(url, pv);
		Selector sl = SelectorFactory.newSelector(selector); 
		ValueHeader vh = new ValueHeaderImpl(acqStamp, cycleStamp, sl);
		apv.setHeader(vh);
		return apv;
	}
}
