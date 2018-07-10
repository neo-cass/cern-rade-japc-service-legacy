package cern.util.japcrda;

import cern.japc.AcquiredParameterValue;
import cern.japc.Parameter;
import cern.japc.ParameterException;
import cern.japc.Selector;
import cern.japc.factory.ParameterFactory;
import cern.japc.factory.ParameterValueFactory;

public class RdaGet
{
	public static void main(String[] args) throws ParameterException
	{
           String url = "PR.BPM/Setting";
           String selector = "CPS.USER.ZERO";
	   
            Parameter p = null;
            Selector sl = null;
            p = ParameterFactory.newInstance().newParameter(url);
            sl = ParameterValueFactory.newSelector(selector);
            AcquiredParameterValue apv;
            apv = p.getValue(sl);
           
//            System.out.println(apv);
    }
}
