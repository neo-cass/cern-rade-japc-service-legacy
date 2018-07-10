package cern.util.japcrda;

import javax.security.auth.login.LoginException;

import cern.accsoft.security.rba.RBAToken;
import cern.accsoft.security.rba.login.DefaultCallbackHandler;
import cern.accsoft.security.rba.login.LoginPolicy;
import cern.accsoft.security.rba.login.RBALoginContext;
import cern.japc.AcquiredParameterValue;
import cern.japc.Parameter;
import cern.japc.ParameterException;
import cern.japc.ParameterValueListener;
import cern.japc.Selector;
import cern.japc.SubscriptionConfigurator;
import cern.japc.SubscriptionHandle;
import cern.japc.factory.ParameterFactory;
import cern.japc.factory.ParameterValueFactory;
import cern.rba.util.holder.MiddleTierRBATokenHolder;

public class JapcRbacSub implements ParameterValueListener
{

	public static void main(String[] args) 
	{
	    String url = "LHC.BCTDC.B6R4.B1/ExperimentAcquisition";
//		String url = "LHC.OFSU/Tune#acqStamp";

		String selector = "";

		DefaultCallbackHandler callbackHandler = new DefaultCallbackHandler(
				"LHCDASHBOARD", "pma", "Topol1n0".toCharArray());
		RBALoginContext ctx;
		try 
		{
			ctx = new RBALoginContext(LoginPolicy.EXPLICIT, callbackHandler);
			ctx.login();
			RBAToken token = ctx.getRBASubject().getAppToken();

			MiddleTierRBATokenHolder.set(token);
			SubscriptionHandle sh = null;

			JapcRbacSub japcRbacSubTest = new JapcRbacSub();
			Parameter p = ParameterFactory.newInstance().newParameter(url);
			Selector sl = ParameterValueFactory.newSelector(selector);
			sh = p.createSubscription(sl, japcRbacSubTest);
			sh.setDataDeliveryMode(SubscriptionConfigurator.PUSH_MODE);
			sh.startMonitoring();

		} 
		catch (LoginException e1)
		{
			e1.printStackTrace();
		}
		catch (ParameterException e) 
		{
			e.printStackTrace();
		} 
		finally 
		{
			MiddleTierRBATokenHolder.clear();
		}
	}

	@Override
	public void exceptionOccured(String arg0, String arg1,
			ParameterException arg2)
	{

	}

	@Override
	public void valueReceived(String arg0, AcquiredParameterValue apv) 
	{
//		System.out.println(apv);
	}

}
