package cern.util.japcrda.lhcdashboard;

import java.util.ArrayList;
import java.util.Iterator;

import javax.security.auth.login.LoginException;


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
import cern.rbac.client.impl.DefaultCallbackHandler;
import cern.rbac.client.impl.authentication.RbaLoginContext;
import cern.rbac.common.RbaToken;
import cern.rbac.common.authentication.LoginPolicy;
import cern.rbac.util.holder.MiddleTierRbaTokenHolder;

public class LhcDashboardListener implements ParameterValueListener 
{
	//for keeping sh objects alive
	private ArrayList<SubscriptionHandle> shList = new ArrayList<SubscriptionHandle>();
	private SubscriptionHandle creatSubscription(String url, String selector)
			throws ParameterException 
	{
		LhcDashboardListener lhcDashboardTest = new LhcDashboardListener();
		Parameter p = ParameterFactory.newInstance().newParameter(url);
		Selector sl = SelectorFactory.newSelector(selector);
		SubscriptionHandle sh = p.createSubscription(sl, lhcDashboardTest);
		sh.setDataDeliveryMode(SubscriptionConfigurator.PUSH_MODE);
		return sh;
	}

	public void startDashboardSubTest(ArrayList<String> urls) 
	{
		DefaultCallbackHandler callbackHandler = new DefaultCallbackHandler(
				"LHCDASHBOARD", "pma", "Topol1n0".toCharArray());
		RbaLoginContext ctx;
		try
		{
		    AuthenticationClient client = AuthenticationClient.create();
			RbaToken token = client.loginExplicit("pma", "Posmorana2019.".toCharArray());

			MiddleTierRbaTokenHolder.set(token);
			Iterator<String> urlsIter = urls.iterator();
			while (urlsIter.hasNext())
			{
				String url = urlsIter.next();
				SubscriptionHandle sh = creatSubscription(url, "");
				sh.startMonitoring();
				shList.add(sh);
			}
		}
		catch (ParameterException | AuthenticationException e)
		{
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
//		System.out.println(arg0);
	}

	@Override
	public void valueReceived(String arg0, AcquiredParameterValue apv) 
	{
//		System.out.println(apv);
	}

	public static void main(String[] args) throws InterruptedException 
	{
		ArrayList<String> urls = new ArrayList<String>();
		urls.add("LHC.BCTFR.A6R4.B1/Acquisition#wholeBeamIntensity");
		urls.add("LHC.BCTFR.A6R4.B2/Acquisition#wholeBeamIntensity");
		urls.add("LHC.BCTDC.A6R4.B1/Acquisition#totalIntensity");
		urls.add("LHC.BCTDC.A6R4.B2/Acquisition#totalIntensity");
		urls.add("DIP.ATLAS/ExptStatus#Status");
		urls.add("DIP.CMS/ExptStatus#Status");
		urls.add("LHC.BSRTS.5L4.B2/AcqToExperiments#sigmaH");
		urls.add("LHC.BSRTS.5L4.B2/AcqToExperiments#sigmaV");
		urls.add("DIP.LHCB/Luminosity#Lumi_TotInst");
		urls.add("DIP.CMS/Luminosity#Lumi_TotInst");
		urls.add("XTH.SMP1-XTIM/Acquisition#payload");
		urls.add("XTH.SMP2-XTIM/Acquisition#payload");

		urls.add("RPTE.UA63.RB.A56/SUB_51#I_MEAS");
		urls.add("LHC.BCTFR.A6R4.B1/LifetimeAcquisition#ltr_averageLifetime");
		urls.add("LHC.BCTFR.A6R4.B2/LifetimeAcquisition#ltr_averageLifetime");
		urls.add("LHC.BSRTS.5R4.B1/AcqToExperiments#sigmaH");
		urls.add("LHC.BSRTS.5R4.B1/AcqToExperiments#sigmaV");
		urls.add("LHC.OFSU/Tune#eigenmodeFreq");
		urls.add("DIP.ALICE/Luminosity#Lumi_TotInst");
		urls.add("DIP.ATLAS/Luminosity#Lumi_TotInst");
		urls.add("XTH.AMODE-XTIM/Acquisition#payload");
		urls.add("LHC.OFSU/QQpCircuitStrength#ofcDiagnostics");
		urls.add("LHC.OFSU/Logging#deflectionMax_h");
		urls.add("LHC.OFSU/Logging#deflectionMax_v");
		urls.add("ACCCON_SYS.ANYDATA_QUEUE/LHC_PAGE1#value");

		urls.add("RPTE.UA47.RB.A45/SUB_51#I_MEAS");

		LhcDashboardListener test = new LhcDashboardListener();
		test.startDashboardSubTest(urls);
	}
}
