/**
 * Copyright (c) 2018 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.rade.logging;

public interface RequestData {

    public String getRemoteHost();
    public String getServlet();
    public String getServer();
}
