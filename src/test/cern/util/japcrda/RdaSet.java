package cern.util.japcrda;

import cern.japc.AcquiredParameterValue;
import cern.japc.Parameter;
import cern.japc.ParameterException;
import cern.japc.Selector;
import cern.japc.factory.ParameterFactory;
import cern.japc.factory.ParameterValueFactory;

public class RdaSet
{
    public static void main(String[] args) throws ParameterException 
    {
        String url = "PR.DVT24/CCV";
        String selector = "CPS.USER.ZERO";
      
        Parameter p = null;
        Selector sl = null;
        p = ParameterFactory.newInstance().newParameter(url);
        sl = ParameterValueFactory.newSelector(selector);
        AcquiredParameterValue apv;
        p.setValue(sl, ParameterValueFactory.newParameterValue(2.55));
        apv = p.getValue(sl);
       
//        System.out.println(apv);
    }
}
