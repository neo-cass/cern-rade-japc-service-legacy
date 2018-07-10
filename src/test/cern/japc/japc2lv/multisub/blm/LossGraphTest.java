package cern.japc.japc2lv.multisub.blm;

import static org.junit.Assert.*;

import org.junit.Test;

public class LossGraphTest {

	private int count = 1000;
	private LossGraph lossGraph = new LossGraph(count);
	
	@Test
	public void testGetYellow() {
		double[] yellow = lossGraph.getYellow();
		assertTrue(yellow.length == count);
	}

	@Test
	public void testGetRed() {
		double[] red = lossGraph.getRed();
		assertTrue(red.length==count);
	}

	@Test
	public void testGetColdMagnets() {
		double[] coldMagnets = lossGraph.getColdMagnets();
		assertTrue(coldMagnets.length==count);
	}

	@Test
	public void testGetWarmMagnets() {
		double[] warmMagnets = lossGraph.getWarmMagnets();
		assertTrue(warmMagnets.length==count);
	}

	@Test
	public void testInsertTermalElement() {
		int index = 200;
		double thresholdValue = 1000;
		double value = 56.9;
		lossGraph.insertTermalElement(index, value, thresholdValue, LossGraph.COLD_MAGNET);
		assertTrue(lossGraph.getColdMagnets()[index] == value);
		
		index = 657;
		value = 35.9;
		lossGraph.insertTermalElement(index, value, thresholdValue, LossGraph.WARM_MAGNET);
		assertTrue(lossGraph.getWarmMagnets()[index] == value);
		
		index = 576;
		value = 456.9;		
		lossGraph.insertTermalElement(index, value, thresholdValue, LossGraph.WARM_MAGNET);
		assertTrue(lossGraph.getYellow()[index] == value);

		index = 36;
		value = 2987;		
		lossGraph.insertTermalElement(index, value, thresholdValue, LossGraph.WARM_MAGNET);
		assertTrue(lossGraph.getRed()[index] == value);
		
	}

}
