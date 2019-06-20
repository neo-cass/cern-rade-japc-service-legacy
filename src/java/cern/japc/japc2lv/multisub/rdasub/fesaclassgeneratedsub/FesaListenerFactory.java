//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import cern.japc.core.ParameterException;
//import cern.japc.japc2lv.multisub.SubscriberPropertiesComparable;
//
///**
// *
// * FESA subscription is a very special way to subscribe. If you need to obtain
// * data from devices working with filters you should generate the java code
// * describing the structure of a FESA device, normally it appears in
// * src/generated. Therefore this class creates listeners which are only
// * contained in {@link FesaUrl}
// *
// * @author vshaipov
// *
// */
//public class FesaListenerFactory 
//{
//
//	/**
//	 * Creates a FesaListener only for url's registered in {@link FesaUrl}.
//	 * This method can instantiate the listener only of
//	 * {@link FesaSecureListenerAbstract} type, for now this is the one example
//	 * to get FESA data, that is why there is a method argument of
//	 * {@link FesaSecureSubscriber} type.
//	 *
//	 * @param subscriber
//	 *            - FESA secure subscriber of type {@link FesaSecureSubscriber}
//	 * @param propertiesComparator
//	 *            - serving for analyzing that the subscriber can subscribe to
//	 *            the FESA listener
//	 * @return FESA listener - object which listens to the data of the subscriber
//	 *
//	 * @throws ParameterException if the FESA listener can be created
//	 */
//	public FesaListenerAbstract createFesaListener(	FesaSecureSubscription subscriber,
//			SubscriberPropertiesComparable propertiesComparator)
//			throws ParameterException 
//	{
//		String url = subscriber.getUrl();
//		if (url.startsWith(FesaUrl.LHC_OFSU_ORBIT.getUrl())) 
//		{
//			return new LhcOfsuOrbitSubscriberListener(subscriber,
//					propertiesComparator);
//		}
//		else
//		{
//			return null;
//		}
//	}
//}
