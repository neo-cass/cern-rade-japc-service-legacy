package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;

import java.util.HashSet;
import java.util.Set;

import cern.fesa.japc.ofsulhc.dm.impl.OfsulhcDmImpl;
import cern.fesa.japc.ofsulhc.enums.Averaging;
import cern.japc.EnumItem;
import cern.japc.EnumType;
import cern.japc.EnumTypeBitSize;
import cern.japc.Parameter;
import cern.japc.ParameterException;
import cern.japc.ParameterValue;
import cern.japc.Selector;
import cern.japc.SimpleParameterValue;
import cern.japc.SubscriptionHandle;
import cern.japc.factory.ParameterValueFactory;

import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
import cern.japc.japc2lv.multisub.rdasub.RdaJapcManager;
import cern.japc.spi.value.EnumItemData;
import cern.japc.spi.value.EnumerationRegistry;
import cern.rba.util.holder.MiddleTierRBATokenHolder;
import cern.rbac.RbacService;
import cern.rbac.RbacUserManager;
import cern.rbac.Token;

public class LhcOfsuOrbitSubscriberListener extends FesaSecureListenerAbstract 
{
	/**
	 * FESA device filter name, it's like in FESA SHELL
	 */
	private final static String ENUMNAME = "LhcOfsuOrbitAveraging";
	/**
	 * Represents a FESA device property as a java object
	 */
	private final String beanName;
	/**
	 * Represents a FESA device as a java object, in the current case this is
	 * the OFSULHC class in the FESA SHELL
	 */
	private final OfsulhcDmImpl dm;

	public LhcOfsuOrbitSubscriberListener(FesaSecureSubscription fesaSubscription,
			SubscriberPropertiesComparable propertiesComparator)
			throws ParameterException {
		super(fesaSubscription, propertiesComparator);
		beanName = OfsulhcDmImpl.ORBIT_PROPERTY_NAME;
		dm = new OfsulhcDmImpl(deviceName);
	}

	/**
	 * Activates an instance of {@link LhcOfsuOrbitSubscriberListener}
	 *
	 * @throws ParameterException
	 *             if one of the JAPC properties such as {@link Parameter},
	 *             {@link Selector} and e.t.c failed to be created while
	 *             activating <br> {@link NullPointerException} - in case of a RBAC
	 *             token is NULL while activating <br> {@link IllegalStateException}
	 *             - if {@link SubscriptionHandle} object isn't null,
	 *             {@link LhcOfsuOrbitSubscriberListener} is tried to be
	 *             activated more then one time while it has to be
	 *             activated only once for all possible clients
	 */
	@Override
	public void activate() throws ParameterException 
	{
		if (sh == null) 
		{
		    Token token = null;
		    if(!isAuthenticateByLocation())
		    {
		        token = RbacUserManager.getRequredToken(login, password,
					requiredTokenId, RbacService.getRbacUserList());
		    }
		    else
		    {
		        token = RbacUserManager.getRequiredToken(login, locationName, requiredTokenId, RbacService.getRbacUserList());
		    }
			if (token != null) {
				MiddleTierRBATokenHolder.set(token.getRbaToken());
				try 
				{
					sh = startLhcOfsuOrbitSubscription(dm);
				} 
				catch (ParameterException e)
				{
					throw new ParameterException(e.getMessage());
				} 
				finally
				{
				    //test of comment
					MiddleTierRBATokenHolder.clear();
				}
			} 
			else
			{
				throw new IllegalArgumentException("Token object is null");
			}
		} 
		else
		{
			throw new IllegalStateException(
					"SubscriptionHandle object isn't null, you've may"
							+ " tried to activaet LhcOfsuOrbitSubscriberListener one more time"
							+ "while it has to be activated only once for all possible clients");
		}
	}

	/**
	 * Starts a JAPC listener of the LhcOfsu device and its Orbit property
	 * @param dm - OFSULHC Datamodule
	 * @return activated instance of {@link SubscriptionHandle}
	 * @throws ParameterException
	 */
	private SubscriptionHandle startLhcOfsuOrbitSubscription(OfsulhcDmImpl dm)
			throws ParameterException
	{
		EnumType enumType = null;
		ParameterValue parameterValue = null;
		if (EnumerationRegistry.isRegistered(ENUMNAME)) 
		{
			enumType = EnumerationRegistry.getEnumType(ENUMNAME);
		} 
		else 
		{
			Set<EnumItemData> enumItems = new HashSet<EnumItemData>();
			Averaging[] enumValues = Averaging.values();
			for (Averaging averagingItem : enumValues) 
			{
				enumItems.add(new EnumItemData(averagingItem.getFesaValue(),
						averagingItem.name()));
			}
			EnumTypeBitSize bitRepresentation = EnumTypeBitSize.INT;
			enumType = EnumerationRegistry.registerEnumType(ENUMNAME,
					bitRepresentation, enumItems);
		}
		Averaging averagingCurrItem = Averaging.valueOf(filterStrValue);
		EnumItem item = enumType.valueOf(averagingCurrItem.getFesaValue());
		parameterValue = ParameterValueFactory.newParameterValue(new String[] { filterName },
		        new SimpleParameterValue[] { ParameterValueFactory.newParameterValue(item) });
		Selector sl = ParameterValueFactory.newSelector(selector,
				parameterValue);
		SubscriptionHandle sh = dm.createSubscription(beanName, sl, this);
		RdaJapcManager.setDataDeliveryMode(mode, sh);
		sh.startMonitoring();
		return sh;
	}

	@Override
	public void diactivate() 
	{
		if (sh != null) {
			sh.stopMonitoring();
		}
	}
}
