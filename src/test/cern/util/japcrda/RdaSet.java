package cern.util.japcrda;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.Selector;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;
import cern.japc.core.factory.SimpleParameterValueFactory;

public class RdaSet
{
    public static void main(String[] args) throws ParameterException 
    {
        String url = "PR.DVT24/CCV";
        String selector = "CPS.USER.ZERO";
      
        Parameter p = null;
        Selector sl = null;
        p = ParameterFactory.newInstance().newParameter(url);
        sl = SelectorFactory.newSelector(selector);
        AcquiredParameterValue apv;
        p.setValue(sl, SimpleParameterValueFactory.newSimpleParameterValue(2.55));
        apv = p.getValue(sl);
       
//        System.out.println(apv);
    }
}
