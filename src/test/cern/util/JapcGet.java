/**
 * Copyright (c) 2013 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.util;

import static java.lang.System.setProperty;
import cern.japc.AcquiredParameterValue;
import cern.japc.Parameter;
import cern.japc.ParameterException;
import cern.japc.Selector;
import cern.japc.factory.ParameterFactory;
import cern.japc.factory.ParameterValueFactory;

/**
 * Util for testing JAPC-GET operation.
 *
 * @author adediosf 
 */
public class JapcGet {
    
    /* 
     * https://wikis.cern.ch/display/MW/RDA+Configuration
     * To set the list of directory servers, for testing.
     */
    
    static
    {
       // System.setProperty("cmw.directory.list", "cs-ccr-ctb07:5021");
      //  setProperty("cmw.directory.client.serverList", "cmw-dir-test:5021");
    }
    
    public static void main(String[] args)
    {
        
        String url= "ICETest.RDA3.Jar/Acquisition#myDouble";
        String selector = "ALL";
        Parameter p;
        AcquiredParameterValue ap;
        
        try 
        {
            
            p = ParameterFactory.newInstance().newParameter(url);        
            Selector sl = ParameterValueFactory.newSelector(selector);
            ap = p.getValue(sl);
//            System.out.println(ap);
            
            
        } 
        catch (ParameterException e) 
        {
            e.printStackTrace();
        } 
        
    }    
}
