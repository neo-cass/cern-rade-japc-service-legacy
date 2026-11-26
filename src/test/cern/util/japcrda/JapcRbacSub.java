package cern.util.japcrda;

import cern.japc.core.AcquiredParameterValue;
import cern.japc.core.Parameter;
import cern.japc.core.ParameterException;
import cern.japc.core.ParameterValueListener;
import cern.japc.core.Selector;
import cern.japc.core.SubscriptionConfigurator;
import cern.japc.core.SubscriptionHandle;
import cern.japc.core.factory.ParameterFactory;
import cern.japc.core.factory.SelectorFactory;
import cern.rbac.client.authentication.AuthenticationClient;
import cern.rbac.client.authentication.AuthenticationException;
import cern.rbac.client.impl.authentication.RbaLoginContext;
import cern.rbac.common.RbaToken;
import cern.rbac.util.holder.MiddleTierRbaTokenHolder;

public class JapcRbacSub implements ParameterValueListener
{

	public static void main(String[] args) 
	{
	    // String url = "LHC.BCTDC.B6R4.B1/ExperimentAcquisition";
	    
	    String url = "RPHB.163.FRESCA1/SUB_51";
	    
//		String url = "LHC.OFSU/Tune#acqStamp";

		String selector = "";

		RbaLoginContext ctx;
		try 
		{
		    AuthenticationClient client = AuthenticationClient.create();
		    RbaToken token = client.loginExplicit("pma", "Posmorana2019.".toCharArray());
		    
		    
			MiddleTierRbaTokenHolder.set(token);
			SubscriptionHandle sh = null;

			JapcRbacSub japcRbacSubTest = new JapcRbacSub();
			Parameter p = ParameterFactory.newInstance().newParameter(url);
			Selector sl = SelectorFactory.newSelector(selector);
			
			System.out.println(p.getDeviceName());
			System.out.println(p.getPropertyName());
			System.out.println(sl.getId());
			
			sh = p.createSubscription(sl, japcRbacSubTest);
			
			
			sh.setDataDeliveryMode(SubscriptionConfigurator.PUSH_MODE);
			System.out.println(sh.getDataDeliveryMode());
			sh.startMonitoring();
			System.out.println(sh.isMonitoring());
			System.out.println("DUPA");
		} 
		catch (ParameterException e) 
		{
			e.printStackTrace();
		} catch (AuthenticationException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } 
		finally 
		{
			MiddleTierRbaTokenHolder.clear();
		}
	}

	@Override
	public void exceptionOccured(String arg0, String arg1,
			ParameterException arg2)
	{
	    System.out.println("EXCEPTION OCCURED");
	}

	@Override
	public void valueReceived(String arg0, AcquiredParameterValue apv) 
	{
		System.out.println(apv);
	}

}
