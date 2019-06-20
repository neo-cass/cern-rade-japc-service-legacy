//package cern.util.japcrda;
//
//import java.util.HashSet;
//import java.util.Set;
//
//import javax.security.auth.login.LoginException;
//import cern.accsoft.security.rba.RBAToken;
//import cern.accsoft.security.rba.login.DefaultCallbackHandler;
//import cern.accsoft.security.rba.login.LoginPolicy;
//import cern.accsoft.security.rba.login.RBALoginContext;
//import cern.fesa.japc.ofsulhc.bean.OfsulhcOrbitBean;
//import cern.fesa.japc.ofsulhc.dm.impl.OfsulhcDmImpl;
//import cern.fesa.japc.ofsulhc.enums.Averaging;
//import cern.japc.core.AcquiredParameterValue;
//import cern.japc.core.ObjectParameterValue;
//import cern.japc.value.EnumItem;
//import cern.japc.value.EnumType;
//import cern.japc.value.EnumTypeBitSize;
//import cern.japc.core.ParameterException;
//import cern.japc.value.ParameterValue;
//import cern.japc.core.ParameterValueListener;
//import cern.japc.core.Selector;
//import cern.japc.core.SubscriptionHandle;
//import cern.japc.value.SimpleParameterValue;
//import cern.japc.core.factory.SelectorFactory;
//import cern.japc.value.spi.value.EnumItemData;
//import cern.japc.value.spi.value.EnumerationRegistry;
//import cern.rba.util.holder.MiddleTierRBATokenHolder;
//
//public class RdaFilterSub implements ParameterValueListener
//{
//	public static void main(String[] args)
//	{
//		String deviceName = "LHC.OFSU";
//		String selector = "ALL";
//		String filterName = "averaging";
//		String filterStrValue = "AVG_10S";
//		
//		DefaultCallbackHandler callbackHandler = new DefaultCallbackHandler(
//				"LHCDASHBOARD", "pma", "Topol1n0".toCharArray());
//		RBALoginContext ctx;
//
//		try 
//		{
//			ctx = new RBALoginContext(LoginPolicy.EXPLICIT, callbackHandler);
//			ctx.login();
//			RBAToken token = ctx.getRBASubject().getAppToken();
//			MiddleTierRBATokenHolder.set(token);
//			
//			OfsulhcDmImpl dm = new OfsulhcDmImpl(deviceName);
//			RdaFilterSub rdaFilterSub = new RdaFilterSub();
//			
//			Averaging itemValue = Averaging.valueOf(filterStrValue);
//			Set<cern.japc.value.spi.value.EnumItemData> enumItems = new HashSet<EnumItemData>();
//	        enumItems.add(new EnumItemData(itemValue.getFesaValue(), itemValue.name()));
//	        EnumTypeBitSize bitRepresentation = EnumTypeBitSize.INT;
//	        EnumType enumType = EnumerationRegistry.registerEnumType("ENUM_TYPE", bitRepresentation, enumItems);
//	        EnumItem item = enumType.valueOf(itemValue.getFesaValue());
//	
//			ParameterValue parameterValue = ParameterValueFactory.newParameterValue(new String[]{filterName}, 
//					new SimpleParameterValue[]{ParameterValueFactory.newParameterValue(item)});
//			
//			Selector sl = SelectorFactory.newSelector(selector, parameterValue);
//			SubscriptionHandle sh = dm.createSubscription(OfsulhcDmImpl.ORBIT_PROPERTY_NAME, sl, rdaFilterSub);
//			sh.startMonitoring();
//		} 
//		catch (LoginException e1) 
//		{
//			e1.printStackTrace();
//		}
//		catch (Exception e) 
//		{
//			e.printStackTrace();
//		}
//		finally 
//		{
//			MiddleTierRBATokenHolder.clear();
//		}
//	}
//
//	@Override
//	public void exceptionOccured(String arg0, String arg1,
//			ParameterException arg2) {
//		// TODO Auto-generated method stub
//		
//	}
//
//	@Override
//	public void valueReceived(String arg0, AcquiredParameterValue value) {
//		ObjectParameterValue opv = (ObjectParameterValue) value.getValue();
//		OfsulhcOrbitBean bean = (OfsulhcOrbitBean) opv.getValue();
//		double energy = bean.getEnergy();
//		//System.out.println(value);
////		System.out.println(energy);
//		
////		OfsulhcOrbitBean bean = dm.getOrbit(ParameterValueFactory.newSelector(selector, parameterValue));
////		Array2D defValue = bean.getDeflections();
//	}
//}
