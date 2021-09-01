package cern.util.japcrda;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.Selector;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;

public class RdaGet
{
	public static void main(String[] args) throws ParameterException
	{
           String url = "LNE.VVGBH.0434/State#value";
           String selector = "";
           System.out.println("running get");
            Parameter p = null;
            Selector sl = null;
            p = ParameterFactory.newInstance().newParameter(url);
            sl = SelectorFactory.newSelector(selector);
            AcquiredParameterValue apv;
            apv = p.getValue(sl);
           
            System.out.println(apv);
    }
}
