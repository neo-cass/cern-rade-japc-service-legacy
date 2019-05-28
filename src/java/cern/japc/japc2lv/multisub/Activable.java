package cern.japc.japc2lv.multisub;

import cern.japc.core.ParameterException;

public interface Activable
{
	void activate() throws ParameterException, DipException;
	void diactivate() throws DipException;
}
