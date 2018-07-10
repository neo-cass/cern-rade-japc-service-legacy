package cern.rbac;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Date;
import cern.accsoft.security.rba.AppPrincipal;
import cern.accsoft.security.rba.LocationPrincipal;
import cern.accsoft.security.rba.RBAToken;
import cern.accsoft.security.rba.Role;
import cern.accsoft.security.rba.UserPrincipal;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataContainer;

/**
 * Writes Token data to DataContainer
 *
 * @author atarasen
 */
public class TokenEncoder
{

    private static String[] roleArrToStringArr(Role[] roles)
    {
        String[] rolesStrArr = new String[roles.length];
        for (int i = 0; i < rolesStrArr.length; i++) 
        {
            rolesStrArr[i] = roles[i].getName();
        }
        return rolesStrArr;
    }

    public static DataContainer saveToContainer(Token token)
            throws IOException
    {

        if (token == null) 
        {
            throw new IllegalArgumentException("Rbac Token is null");
        }
        DataContainer container = new DataContainer(ContainerType.CLUSTER);
        RBAToken rbaToken = token.getRbaToken();

        try 
        {
            int serialId = rbaToken.getSerialId();
            container.writeInt(Rbac2LvMethod.SERIAL_ID.getMethodName(), serialId);

            Date authTime = rbaToken.getAuthTime();
            long authLongTime = authTime.getTime();
            container.writeLong(Rbac2LvMethod.AUTH_TIME.getMethodName(), authLongTime);

            Date endTime = rbaToken.getEndTime();
            long endLongTime = endTime.getTime();
            container.writeLong(Rbac2LvMethod.EXPR_TIME.getMethodName(), endLongTime);

            String appName = token.getAppName();
            container.writeString(Rbac2LvMethod.APP_NAME.getMethodName(), appName);

            AppPrincipal application = rbaToken.getApplication();
            container.writeBoolean(Rbac2LvMethod.IS_APP_CRITICAL.getMethodName(), application.isCritical());

            int appTimeout = application.getTimeout();
            container.writeInt(Rbac2LvMethod.APP_TIMEOUT.getMethodName(), appTimeout);

            LocationPrincipal location = rbaToken.getLocation();
            String locationName = location.getName();
            container.writeString(Rbac2LvMethod.LOCATION_NAME.getMethodName(), locationName);

            InetAddress locationAddress = location.getAddress();
            String hostName = locationAddress.getHostName();
            container.writeString(Rbac2LvMethod.LOCATION_ADDRESS.getMethodName(), hostName);

            container.writeBoolean(Rbac2LvMethod.IS_AUTH_REQIRED.getMethodName(), location.isAuthRequired());

            UserPrincipal user = rbaToken.getUser();
            String userName = user.getName();
            container.writeString(Rbac2LvMethod.USER.getMethodName(), userName);

            Role[] userRoles = user.getRoles();
            String[] roles = roleArrToStringArr(userRoles);
            container.writeStringArr(Rbac2LvMethod.ROLES.getMethodName(), roles);
        } 
        catch (IOException e)
        {
            throw new IOException("Token coudn't be converted to bytes for sending to the Client", e);
        }
        return container;
    }

}
