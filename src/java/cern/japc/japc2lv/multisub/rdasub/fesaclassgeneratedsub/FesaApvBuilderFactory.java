//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import cern.japc.core.AcquiredParameterValue;
//
///**
// * 
// * This class manages a creation of builders of {@link AcquiredParameterValue}
// * objects for data exchange protocol of FESA generated devices and LabVIEW
// * 
// * @author vshaipov
// * 
// */
//public class FesaApvBuilderFactory 
//{
//	/**
//	 * builder of {@link AcquiredParameterValue} objects. This builder makes apv
//	 * objects recognizable on a labview client
//	 * 
//	 * @see LhcOfsuOrbitApvBuilder
//	 */
//	private static LhcOfsuOrbitApvBuilder lhcOfsuOrbitApvBuilder = new LhcOfsuOrbitApvBuilder();
//
//	/**
//	 * Retrieves an {@link FesaApvBuildable} builder of
//	 * {@link AcquiredParameterValue} objects for data exchange protocol of FESA generated devices and LabVIEW
//	 * 
//	 * @param url - url to FESA generated device
//	 * @return builder of {@link AcquiredParameterValue}
//	 * objects 
//	 * 
//	 * @see LhcOfsuOrbitApvBuilder
//	 */
//	public FesaApvBuildable getApvBuilder(String url)
//	{
//		if (url.startsWith(FesaUrl.LHC_OFSU_ORBIT.getUrl()))
//		{
//			return lhcOfsuOrbitApvBuilder;
//		} 
//		else
//		{
//			return null;
//		}
//	}
//}
