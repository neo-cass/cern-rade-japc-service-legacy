/**
 * Copyright (c) 2021 European Organisation for Nuclear Research (CERN), All Rights Reserved.
 */

package cern.util.japcrda;

import java.util.List;

import cern.accsoft.ccs.ccda.client.core.CcdaClient;
import cern.accsoft.ccs.ccda.client.device.DeviceClassService;
import cern.accsoft.ccs.ccda.client.device.DeviceService;
import cern.accsoft.ccs.ccda.client.model.device.Device;
import cern.accsoft.ccs.ccda.client.model.device.DeviceClass;
import cern.accsoft.ccs.ccda.client.model.device.DeviceClassInfo;
import cern.japc.core.ParameterException;

public class JapcParameterDescriptorTest {
    public static void main(String[] args) throws ParameterException
    {
//        System.setProperty(ParameterFactory.SYSPROP_JAPC_CCS_DESCRIPTORS_ENABLED, "false");
//        ParameterFactory fac = ParameterFactory.newInstance();
//        Parameter parameter = fac.newParameter("LNE.VVGBH.0434/State");
//        ValueDescriptor valueDescriptor = parameter.getValueDescriptor();
//        Type type = valueDescriptor.getType();
        DeviceService deviceService = CcdaClient.newInstance().getService(DeviceService.class);
        Device device = deviceService.findByName("LNE.VVGBH.0434");
        DeviceClassService deviceClassService = CcdaClient.newInstance().getService(DeviceClassService.class);
        DeviceClass deviceClass = deviceClassService.findByNameAndVersion(device.getDeviceClassInfo().getName(),device.getDeviceClassInfo().getVersion());        
        // You can directly access its device class properties
        deviceClass.getDeviceClassProperties().forEach(deviceClassProperty -> 
        {
                    deviceClassProperty.getName();
                    deviceClassProperty.getVisibility();
                    deviceClassProperty.getDataFields()
                            .forEach(deviceClassPropertyField -> {
                                deviceClassPropertyField.getName();
                                deviceClassPropertyField.getDataType();
                                deviceClassPropertyField.getPrimitiveDataType();
                            });
                });
        System.out.println(deviceClass);

    }
}
