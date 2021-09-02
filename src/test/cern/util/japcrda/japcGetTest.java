/**
 * Copyright (c) 2021 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.util.japcrda;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.Selector;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;

public class japcGetTest {

    public static void main(String[] args) throws ParameterException
    {
        
           String url = "LNE.VVGBH.0434/State";
           System.out.println("##### Getting data ################");
           Parameter p = ParameterFactory.newInstance().newParameter(url);
           Selector sl = SelectorFactory.newSelector("");
           AcquiredParameterValue apv = p.getValue(sl);      
           System.out.println(apv);
    }
    
}
