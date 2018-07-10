package cern.util.japcrda;

import java.util.HashSet;
import java.util.Set;

import javax.security.auth.login.LoginException;

import cern.accsoft.security.rba.RBAToken;
import cern.accsoft.security.rba.login.DefaultCallbackHandler;
import cern.accsoft.security.rba.login.LoginPolicy;
import cern.accsoft.security.rba.login.RBALoginContext;
import cern.fesa.japc.ofsulhc.bean.OfsulhcOpticsBean;
import cern.fesa.japc.ofsulhc.bean.OfsulhcOrbitBean;
import cern.fesa.japc.ofsulhc.dm.impl.OfsulhcDmImpl;
import cern.fesa.japc.ofsulhc.enums.Averaging;
import cern.japc.Array2D;
import cern.japc.EnumItem;
import cern.japc.EnumType;
import cern.japc.EnumTypeBitSize;
import cern.japc.ParameterException;
import cern.japc.ParameterValue;
import cern.japc.SimpleParameterValue;
import cern.japc.factory.ParameterValueFactory;


import cern.japc.spi.value.EnumItemData;
import cern.japc.spi.value.EnumerationRegistry;
import cern.rba.util.holder.MiddleTierRBATokenHolder;

public class RdaFilterGet
{
	public static void main(String[] args) throws ParameterException 
	{
		String deviceName = "LHC.OFSU";
		String selector = "ALL";
		String filterName = "averaging";
		String filterStrValue = "AVG_10S";
		
		DefaultCallbackHandler callbackHandler = new DefaultCallbackHandler(
				"LHCDASHBOARD", "pma", "Topol1n0".toCharArray());
		RBALoginContext ctx;
		
		try
		{
			ctx = new RBALoginContext(LoginPolicy.EXPLICIT, callbackHandler);
			ctx.login();
			RBAToken token = ctx.getRBASubject().getAppToken();
			MiddleTierRBATokenHolder.set(token);			
			//obtaining the bean
			OfsulhcDmImpl dm = new OfsulhcDmImpl(deviceName);
			
			OfsulhcOpticsBean opticsBean = dm.getOptics(ParameterValueFactory.newSelector("ALL"));
			long acqStamp = opticsBean.getAcqStamp();
//			System.out.println(acqStamp);
			
			Averaging itemValue = Averaging.valueOf(filterStrValue);
			Set<EnumItemData> enumItems = new HashSet<EnumItemData>();
	        enumItems.add(new EnumItemData(itemValue.getFesaValue(), itemValue.name()));
	        EnumTypeBitSize bitRepresentation = EnumTypeBitSize.INT;
	        EnumType enumType = EnumerationRegistry.registerEnumType("ENUM_TYPE", bitRepresentation, enumItems);
	        EnumItem item = enumType.valueOf(itemValue.getFesaValue());

			ParameterValue parameterValue = ParameterValueFactory.newParameterValue(new String[]{filterName}, 
					new SimpleParameterValue[]{ParameterValueFactory.newParameterValue(item)});
			
			OfsulhcOrbitBean bean = dm.getOrbit(ParameterValueFactory.newSelector(selector, parameterValue));
			Array2D defValue = bean.getDeflections();
//			System.out.println(defValue);
		} 
		catch (LoginException e1) 
		{
			e1.printStackTrace();
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		finally 
		{
			MiddleTierRBATokenHolder.clear();
		}
	}
}
