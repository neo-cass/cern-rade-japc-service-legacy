///**
// * Copyright (c) 2014 European Organisation for Nuclear Research (CERN), All Rights Reserved.
// */
//
//package cern.util;
//
//import cern.cmw.data.Data;
//import cern.cmw.rda3.client.core.AccessPoint;
//import cern.cmw.rda3.client.service.ClientService;
//import cern.cmw.rda3.common.data.AcquiredData;
//import cern.cmw.rda3.common.exception.NameServiceException;
//import cern.cmw.rda3.common.exception.RdaException;
//
///**
// * Test application for using RDA3 but for rda2 servers. Meanwhile, there are RDA2&RDA3 servers it is needed to use 
// * the library "cmw-rda3-cern".
//
// */
//public class CmwRda2Get {
//
//    /* For testbed:
//    static {
//        System.setProperty("cmw.directory.list", "cs-ccr-ctb07:5021");
//    }
//    */
//    public static void main(String args[])
//    {
//        ClientService client;
//        
//        client = Rda3Factory.createClientService();
//        try {
//            AccessPoint accessPoint = client.getAccessPoint("BXFISC_0010", "EaPiquet");
//            
//            AcquiredData data = accessPoint.get();
//            Data myData = data.getData();
////            System.out.println(myData);
//            
//        } catch (NameServiceException e) {
//            e.printStackTrace();
//        } catch (RdaException e) {
//            e.printStackTrace();
//        }
//        System.exit(0);
//        
//    }
//}
