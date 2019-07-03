package cern.rbac;

import javax.security.auth.login.LoginException;

import cern.rbac.common.RbaToken;
import cern.rbac.common.Role;
import cern.rbac.common.TokenFormatException;

public class Token
{
	protected RbaToken rbaToken = null;
	private String login;
	private String password;
	private RbacManager rbacManager;
	private String appName = new String();

	public Token(String appName, String login, String password, long id)
			throws LoginException
	{
		this.appName = appName;
		this.login = login;
		this.password = password;
		
		System.out.println(appName+login+password);
		this.rbacManager = new RbacManager(appName, login, password);
	}

	public Token(String appName, String login, String password)
			throws LoginException
	{
		this.appName = appName;
		this.login = login;
		this.password = password;
		this.rbacManager = new RbacManager(appName, login, password);
	}

	public void login() throws LoginException
	{
	    RbaToken t = null;
        try {
            t = rbacManager.login();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
		rbaToken = t;
		
	}
	
	/**
	 * Create the RBACToken from the byte array
	 * @throws TokenFormatException 
	 * @throws LoginException
	 */
	public void getRbacFromBinaryToken(byte[] token) 
	        throws TokenFormatException
	{
	    RbaToken tk = rbacManager.getTokenFromBinaryToken(token);
	    rbaToken = tk;
	}

	public void logout() throws LoginException
	{
		rbacManager.logout();
	}

	public RbaToken getRbaToken() 
	{
		return rbaToken;
	}

	public String getLogin() 
	{
		return login;
	}

	public String getPassword() 
	{
		return password;
	}

	public String getAppName() 
	{
		return appName;
	}

	@Override
	public String toString() 
	{
		if (rbaToken != null) 
		{
			TokenWrapper wrapper = new TokenWrapper();
			wrapper.fillUserInfo();
			wrapper.fillApplicationInfo();
			wrapper.fillLocationInfo();
			wrapper.fillExtraInfo();
			String out = /*
						 * "[ID] " + id + "\n" + "[SERIAL ID] " +
						 * rbaToken.getSerialId() + "\n" +
						 */
			"[AUTH TIME] " + rbaToken.getAuthTime().getTime() + "\n"
					+ "[END TIME] " + rbaToken.getEndTime().getTime() + "\n"
					+ "[APP NAME] " + wrapper.getAppName() + "\n" + "[IS APP CRITICAL] "
					+ wrapper.getIsAppCritical() + "\n" + "[TIMEOUT] "
					+ wrapper.getTimeout() + "\n" + "[LOCATION NAME] "
					+ wrapper.getLocationName() + "\n" + "[LOCATION ADDRESS] "
					+ wrapper.getLocationAdress() + "\n"
					+ "[IS AUTH REQUIRED] " + wrapper.getIsAuthRequired()
					+ "\n" + "[USER NAME] " + wrapper.getUserName() + "\n"
					+ "[ROLES] " + wrapper.getRoles() + "\n"
					+ "[EXTRA FIELDS] \n" + "[RENEW TILL] "
					+ wrapper.getRenewTill() + "\n" + "[TOKEN TYPE] "
					+ wrapper.getTokenType() + "\n" + "[ROLES HINT] "
					+ wrapper.getRolesHint() + "\n";
			return out;
		} 
		else
		{
			return "the token is null";
		}
	}

	private class TokenWrapper 
	{
		private String userName = new String();
		private String roles = new String();
		private String appName = new String();
		private String isAppCritical = new String();
		private String timeout = new String();
		private String locationName = new String();
		private String locationAdress = new String();
		private String isAuthRequired = new String();
		private String renewTill = new String();
		private String tokenType = new String();
		private String rolesHint = new String();

		private  String[] roleArrToStringArr(Role[] roles)
		{
			String[] rolesStrArr = new String[roles.length];
			for (int i = 0; i < rolesStrArr.length; i++)
			{
				rolesStrArr[i] = roles[i].getName();
			}
			return rolesStrArr;
		}	
				
		
		public String getAppName()
		{
			return appName;
		}


		public void fillUserInfo() 
		{
			if (rbaToken.getUser() != null)
			{
				String[] roleArr = roleArrToStringArr(rbaToken.getUser().getRoles());
				for (int i = 0; i < roleArr.length; i++)
				{
					if (i < roleArr.length - 1)
					{
						setRoles(getRoles().concat(roleArr[i]).concat(", "));
					} 
					else
					{
						setRoles(getRoles().concat(roleArr[i]));
					}
				}
				setUserName(rbaToken.getUser().getName());
			} 
			else
			{
				setRoles("NULL");
				setUserName("NULL");
			}
		}

		public void fillExtraInfo()
		{
			if (rbaToken.getExtra() != null)
			{
				setRenewTill(String.valueOf(rbaToken.getExtra().getRenewTill().getTime()));
				setTokenType(String.valueOf(rbaToken.getExtra().getTokenType()));

				String[] rolesHintArr = roleArrToStringArr(rbaToken.getExtra().getRolesHint());
				for (int i = 0; i < rolesHintArr.length; i++) 
				{
					if (i < rolesHintArr.length - 1)
					{
						setRolesHint(getRolesHint().concat(rolesHintArr[i]).concat(", "));
					} 
					
					else
					{
						setRolesHint((getRolesHint().concat(rolesHintArr[i])));
					}
				}
			} 
			else
			{
				setRenewTill("NULL");
				setTokenType("NULL");
				setRolesHint("NULL");
			}
		}

		public void fillApplicationInfo() 
		{
			if (rbaToken.getApplication() != null) 
			{
				setAppName(rbaToken.getApplication().getName());
				setIsAppCritical(String.valueOf(rbaToken.getApplication().isCritical()));
				setTimeout(String.valueOf(rbaToken.getApplication().getTimeout()));
			} 
			else
			{
				setAppName("NULL");
				setIsAppCritical("NULL");
				setTimeout("NULL");
			}
		}

		public void fillLocationInfo() 
		{
			if (rbaToken.getLocation() != null) 
			{
				setLocationName(rbaToken.getLocation().getName());
				setLocationAdress(locationAdress = rbaToken.getLocation().getAddress().getHostName());
				setIsAuthRequired(String.valueOf(rbaToken.getLocation().isAuthRequired()));
			} 
			else
			{
				setLocationName("NULL");
				setLocationAdress("NULL");
				setIsAuthRequired("NULL");
			}
		}

		public String getUserName()
		{
			return userName;
		}

		public void setUserName(String userName)
		{
			this.userName = userName;
		}

		public String getRoles() 
		{
			return roles;
		}

		public void setRoles(String roles)
		{
			this.roles = roles;
		}

		public void setAppName(String appName)
		{
			this.appName = appName;
		}

		public String getIsAppCritical()
		{
			return isAppCritical;
		}

		public void setIsAppCritical(String isAppCritical)
		{
			this.isAppCritical = isAppCritical;
		}

		public String getTimeout()
		{
			return timeout;
		}

		public void setTimeout(String timeout)
		{
			this.timeout = timeout;
		}

		public String getLocationName()
		{
			return locationName;
		}

		public void setLocationName(String locationName)
		{
			this.locationName = locationName;
		}

		public String getLocationAdress()
		{
			return locationAdress;
		}

		public void setLocationAdress(String locationAdress)
		{
			this.locationAdress = locationAdress;
		}

		public String getIsAuthRequired()
		{
			return isAuthRequired;
		}

		public void setIsAuthRequired(String isAuthRequired)
		{
			this.isAuthRequired = isAuthRequired;
		}

		public String getRenewTill()
		{
			return renewTill;
		}

		public void setRenewTill(String renewTill)
		{
			this.renewTill = renewTill;
		}

		public String getTokenType() 
		{
			return tokenType;
		}

		public void setTokenType(String tokenTyp)
		{
			this.tokenType = tokenTyp;
		}

		public String getRolesHint()
		{
			return rolesHint;
		}

		public void setRolesHint(String rolesHint) 
		{
			this.rolesHint = rolesHint;
		}

	}
}
