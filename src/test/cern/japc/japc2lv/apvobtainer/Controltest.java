/**
 * Copyright (c) 2017 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.japc.japc2lv.apvobtainer;



import javax.security.auth.login.LoginException;


import cern.japc.value.MapParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.Selector;
import cern.japc.value.SimpleParameterValue;

import cern.japc.core.factory.MapParameterValueFactory;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;
import cern.japc.core.spi.AcquiredParameterValueImpl;
import cern.rbac.Token;
import cern.rbac.client.authentication.AuthenticationException;
import cern.rbac.util.holder.MiddleTierRbaTokenHolder;


/**
 * Copyright (c) 2017 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

public class Controltest {



    private String user;
    private String password;
    private String urlVariable;
    


    /**
     * @param user
     * @param password
     * @param urlVariable
     * @param type
     * @param cmType 
     */
    public Controltest(String user, String password, String urlVariable) {




        setUser(user);
        setPassword(password);
        setUrlVariable(urlVariable);
      

       

    }

    public static void main(String[] args) {

        
     
            String user = "pma";
            String password = "Pa4pomoan.";
            String appName = "MTA-RADE";
 //           String urlVariable = "RPLB.SM18.RCL1.G/SUB_51"; // it works
       //   String urlVariable = "RPHB.163.FRESCA.3/REF.TABLE.FUNCTION"; //does not work
         //   String urlVariable = "RFM.866.01.FIP3/REF.TABLE.FUNCTION";
            
            String urlVariable = "AllDataTypes/VECTORS";
         //   AllDataTypes/VECTORS
            String plsCondition = "";


////            
            Controltest control = new Controltest(user,password,urlVariable);
            
  //          control.getTgmGroups();
   //         control.getTgmGroups();
           
                control.setParameterTest(urlVariable);
           
//            
   //         try {
//                try {
                   // control.getParameter(urlVariable,user,password,appName);
                    
//                    double[] xArray = new double[] { 0, 1, 2, 3, 4, 5 };
//                    double[] yArray = new double[] { 1.2, 2.2, 0, 0, -10, 0 };
//                    
//                    Parameter parameter = ParameterFactory.newInstance().newParameter(urlVariable);
//                    Selector selector = SelectorFactory.newSelector(plsCondition);
//                    
//                  // SimpleParameterValue o = ParameterValueFactory.newDiscreteFunctionValue(xArray, yArray);
//                    DiscreteFunction discreteFunction = DiscreteFunctions.buildDiscreteFunctionList(xArray, yArray).getFunction(0);
//                    SimpleParameterValue o = SimpleParameterValueFactory.newValue(parameter);
//
//                    o.setDiscreteFunction("DISCRETE_FUNCTION", discreteFunction);
//
//                    
//                    System.out.println(o.getNames()[0] + o.getDiscreteFunction());
//                    
//                    
//                    
//                    // Create the DiscreteFunctionList (containing one function) using the above X and Y double array values.
//                    DiscreteFunctionList discreteFunctionList = DiscreteFunctions.buildDiscreteFunctionList(xArray, yArray);
//                     
//                    // Add the DiscreteFunctionList to a MapParameterValue
//                    MapParameterValue mapParameterValue = MapParameterValueFactory.newValue(parameter);
//                    mapParameterValue.setDiscreteFunction("DISCRETE_FUNCTION", discreteFunctionList.getFunction(0));
//                    
//                    
//                    
//                    
//                    parameter.setValue(selector, o); 
//                    System.out.println( parameter.getValue(selector));
//                    
//                    //parameter.setValue(selector, mapParameterValue);    
//                //    SimpleParameterValue spv = SimpleParameterValueFactory.newValue(mapParameterValue);
//                   
//                    parameter.setValue(selector, mapParameterValuespv);
//                   // control.setParameter(urlVariable,user,password,appName,o);
//                   //control.getParameter(urlVariable,user,password,appName);
//                   System.out.println( parameter.getValue(selector));
//                   System.out.println( "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");

  //                 fgc();
                   
                   
        
//                } catch (LoginException e) {
//                    // TODO Auto-generated catch block
//                    e.printStackTrace();
//                }
  //          } catch (ParameterException e) {
                // TODO Auto-generated catch block
    //            e.printStackTrace();
      //      }
            


    }
    
    
//    public static void fgc() {
//        try {
//            // initialises INCA system variables
//             
//            // This parameter is not operational so it won't break anything
//            String parameterName = "AllDataTypes/SCALARS";
//
//            String plsCondition = "";
//             
//            // Create the JAPC Parameter
//            Parameter parameter = ParameterFactory.newInstance().newParameter(parameterName);
//            // Create the JAPC Selector
//            Selector selector = SelectorFactory.newSelector(plsCondition);
//             
//            // dummy values for testing purpose only
//            double[] xValues = new double[] { 0, 1, 2, 3, 4, 5 };
//            double[] yValues = new double[] { 0, 101, 0, 0, -10, 0 };
//            // Create the DiscreteFunctionList (containing one function) using the above X and Y double array values.
//            DiscreteFunctionList discreteFunctionList = DiscreteFunctions.buildDiscreteFunctionList(xValues, yValues);
//             
//            // Add the DiscreteFunctionList to a MapParameterValue
//            MapParameterValue mapParameterValue = MapParameterValueFactory.newMapParameterValue();
//            SimpleParameterValue simpleParameterValue = SimpleParameterValueFactory.newValue(parameter);
//            
//       
//
//            mapParameterValue.setDiscreteFunction("DISCRETE_FUNCTION", discreteFunctionList.getFunction(0));
//            simpleParameterValue.setDiscreteFunction("DISCRETE_FUNCTION", discreteFunctionList.getFunction(0));
//
//             
//            // SET value to the hardware
//            parameter.setValue(selector, mapParameterValue);
//        //    parameter.setValue(selector, simpleParameterValue);
//
//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }
//        System.exit(0);
//    }

    
    
    
    
    
//
//    public static void  getTgmGroups(){
//        String deviceName = "PX.SSPECTRUM";
//        System.setProperty("japc.dirservice.desc.provider.enabled", "true");        
//
//        DeviceDescriptor deviceDescriptor = ParameterFactory.newInstance()
//                .getDeviceDescriptor(deviceName);
//        
//        
//        System.out.println(deviceDescriptor);
//        String tgmName = deviceDescriptor.getTgmName();
//        
//        System.out.println("PX.SSPECTRUM: " + tgmName);
//        
//
//        
//        try {
//            String[] i = TgmUtil.getTgmGroups(tgmName);
//            
//            for (String p : i) {
//                System.out.println(p);
//
//            }
//        } catch (Exception e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//        
//        System.out.println(tgmName);
//        String[] groups = TgmUtil.getTgmGroups(tgmName);
//    
//
//     //   System.out.println(i);
//        
//        
//
//    }


    public void getParameter(String url, String userName, String password, String appName) throws ParameterException, AuthenticationException, LoginException {
//        System.out.println("AcquiredParamerValue+ ApvObtainer +");


        Token token = new Token(appName, userName, password);
        token.login();  

        
//        System.out.println(token.getRbaToken().isEmpty());

        
        
        MiddleTierRbaTokenHolder.set(token.getRbaToken());



        Parameter p = ParameterFactory.newInstance().newParameter(url);    
    //    System.out.println(p.getParameterDescriptor());

//        System.out.println(p.getPropertyName());
        
//        System.out.println("!!!!!!!!!!!!!!!!!!!!!!");

      



        // here ERROR!!!!
        Object i = p.getValue(null);

//        System.out.println("AcquiredParamerValue+ ApvObtainer -" + i);
        MiddleTierRbaTokenHolder.clear();

    }

    
    
    public void setParameterTest(String url) {
        
        try {
            Parameter p = ParameterFactory.newInstance().newParameter(url);
            MapParameterValue mpv= MapParameterValueFactory.newMapParameterValue();
            
            String[] tempString = new String[2];
            tempString[0] = "1aa";
            tempString[1] = "2bb122222";
     //       tempString[2] = "3c";
            
            
//           System.out.println(p.getDeviceName());
//           System.out.println(p.getName());
//           System.out.println(p.getParameterDescriptor());
            
            mpv.setStrings("STRING", tempString);
            Selector sl = SelectorFactory.newSelector("");  
            p.setValue(sl, mpv);
            
        } catch (ParameterException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }   
        
    }
    


    public void setParameter(String url, String userName, String password, String appName, SimpleParameterValue o) throws ParameterException, AuthenticationException, LoginException {
//        System.out.println("AcquiredParamerValue+ ApvObtainer +");


        Token token = new Token(appName, userName, password);
        token.login();    
        MiddleTierRbaTokenHolder.set(token.getRbaToken());


//        System.out.println("url " + url);
        Parameter p = ParameterFactory.newInstance().newParameter(url);    
//        System.out.println(p.getParameterDescriptor());
//        System.out.println(p.getPropertyName());

        


        Selector sl = SelectorFactory.newSelector("");     
        AcquiredParameterValueImpl apv = new AcquiredParameterValueImpl(url, new cern.japc.core.spi.ValueHeaderImpl(System.nanoTime(), sl), o);
        
        
        


        apv.getValue();
//        System.out.println("AcquiredParamerValue+ ++++" + apv.getValue() + " // ");
//        System.out.println("ProperyName:" + p.getPropertyName());


        // here ERROR!!!!
        p.setValue(sl, apv.getValue());

//        System.out.println("AcquiredParamerValue+ ApvObtainer -");
        MiddleTierRbaTokenHolder.clear();

    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUrlVariable() {
        return urlVariable;
    }

    public void setUrlVariable(String urlVariable) {
        this.urlVariable = urlVariable;
    }

 

}









