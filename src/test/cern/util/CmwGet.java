/**
 * Copyright (c) 2014 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.util;


import cern.cmw.data.Data;
import cern.cmw.rda3.client.core.AccessPoint;
import cern.cmw.rda3.client.core.ClientService;
import cern.cmw.rda3.client.core.ClientServiceBuilder;
import cern.cmw.rda3.common.data.AcquiredData;
import cern.cmw.rda3.common.exception.RdaException;

/** 
 * Small client application to get Data from a CMW Server that needs to be run by the following command:
 * ./afs/cern.ch/work/a/adediosf/be-co-eclipse-workspace/cmwserver/all_data_types_server/all_data_types_server
 *  In this case, the server is automatically register in the CCDB as CMW server, that is why it is needed to specify the 
 *  device, the property and also the name of the server(last argument).
 * @author adediosf
 */
public class CmwGet {

    static {
        System.setProperty("cmw.directory.list", "cs-ccr-ctb07:5021");
    }
 
    /**
     * @param args
     */
    public static  void main(String args[])
    {
        ClientService client;
        try {
         //   client = ClientServiceLocator.getClientService();
            client = ClientService.create();
            AccessPoint accesspoint = client.getAccessPoint("ICETest.RDA3.1", "VECTORS", "ICETestRDA3Server");
            AcquiredData data = accesspoint.get(null);
            Data myData = data.data();
        
//            System.out.println(myData);
            
//            System.out.println("--------------------- SCALARS -----------------------------------");
            accesspoint = client.getAccessPoint("ICETest.RDA3.1", "SCALARS", "ICETestRDA3Server");
            data = accesspoint.get(null);
            myData = data.data();
        
//            System.out.println(myData);
        
        } catch (RdaException e) {
            e.printStackTrace();
        }
        
        System.exit(0);
    }
}
