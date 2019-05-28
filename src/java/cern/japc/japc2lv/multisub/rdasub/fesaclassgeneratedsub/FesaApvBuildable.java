package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;

import cern.japc.core.AcquiredParameterValue;

public interface FesaApvBuildable 
{
	AcquiredParameterValue buildApv(AcquiredParameterValue apv,
			String propertyName, String fieldName, String url, String selector);
}
