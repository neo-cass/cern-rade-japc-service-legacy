//package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;
//
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.Test;
//
//public class FesaApvBuildedFactoryTest{
//	private FesaApvBuilderFactory factory = new FesaApvBuilderFactory();
//
//	@Test
//	public void getApvBuilderTest(){
//		String url = FesaUrl.LHC_OFSU_ORBIT.getUrl();
//		FesaApvBuildable apvBuilder = factory.getApvBuilder(url);
//		Assertions.assertNotNull(apvBuilder);
//		
//		url = "dummy url";
//		apvBuilder = factory.getApvBuilder(url);
//		Assertions.assertNull(apvBuilder);
//	}
//}
