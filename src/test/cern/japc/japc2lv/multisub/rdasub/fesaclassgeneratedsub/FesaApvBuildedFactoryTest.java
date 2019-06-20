//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import org.junit.Assert;
//import org.junit.Test;
//
//public class FesaApvBuildedFactoryTest{
//	private FesaApvBuilderFactory factory = new FesaApvBuilderFactory();
//
//	@Test
//	public void getApvBuilderTest(){
//		String url = FesaUrl.LHC_OFSU_ORBIT.getUrl();
//		FesaApvBuildable apvBuilder = factory.getApvBuilder(url);
//		Assert.assertNotNull(apvBuilder);
//		
//		url = "dummy url";
//		apvBuilder = factory.getApvBuilder(url);
//		Assert.assertNull(apvBuilder);
//	}
//}
