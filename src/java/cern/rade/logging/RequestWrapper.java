/**
 * Copyright (c) 2018 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.rade.logging;

public class RequestWrapper implements RequestData {

    String remoteHost;
    String servlet;
    String server;
    
    public RequestWrapper(String host, String servletName, String serverName)
    {
        this.server = serverName;
        this.remoteHost = host;
        this.servlet = servletName;
    }
    @Override
    public String getRemoteHost() {
        // TODO Auto-generated method stub
        return this.remoteHost;
    }

    @Override
    public String getServlet() {
        // TODO Auto-generated method stub
        return this.servlet;
    }

    @Override
    public String getServer() {
        // TODO Auto-generated method stub
        return this.server;
    }

}
