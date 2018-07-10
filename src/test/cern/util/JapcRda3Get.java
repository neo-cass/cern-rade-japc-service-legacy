/**
 * Copyright (c) 2014 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.util;

import cern.cmw.data.Data;
import cern.cmw.rda3.client.core.AccessPoint;
import cern.cmw.rda3.client.service.ClientService;
import cern.cmw.rda3.client.service.ClientServiceBuilder;
import cern.cmw.rda3.common.data.AcquiredData;
import cern.cmw.rda3.common.exception.RdaException;


/** 
 * Small client application to get Data from a CMW Server that using RDA3. 
 * For this implementation both client and server should be running RDA3, but since there is still RDA2 devices
 * it will be necessary to use the cern.cmw.rda3.cern (not client). (Should be library RDA3 0.10.*).
 *  For testing it is needed to run by the following command:
 * ./afs/cern.ch/work/a/adediosf/be-co-eclipse-workspace/cmwserver/all_data_types_server/all_data_types_server
 *  In this case, the server is automatically register in the CCDB as CMW server, that is why it is needed to specify the 
 *  device, the property and also the name of the server(last argument).
 *  Documentation here : https://svnweb.cern.ch/cern/wsvn/acc-co/trunk/cmw/cmw-rda3/src/java/cern/cmw/rda3/demo/client/Get.java
 *  
 * @author adediosf
 */
public class JapcRda3Get
{

    /* for the testbed database which was used in the server (which is registered in the ccdb):
     * It has also to be done by the server side.
     */
    static
    {
        System.setProperty("cmw.directory.list", "cs-ccr-ctb07:5021");
    }
    
    // we want to bind to TESTBED directory service
  //  static {
  //      setProperty("cmw.directory.client.serverList", "cmw-dir-test:5021");
  //  }
  
    public static void main(String[] args)
    {
        try
        {
            ClientService client = ClientServiceBuilder.newInstance().build();    
            
            AccessPoint accessPoint = client.getAccessPoint("ICETest.RDA3.1", "VECTORS", "JarServer2");
           
            AcquiredData data = accessPoint.get(null);
            Data myData = data.getData();
//            System.out.println(myData);
           
        } 
        catch (RdaException ex) 
        {
            ex.printStackTrace();
        }
        System.exit(0);
    }
}
