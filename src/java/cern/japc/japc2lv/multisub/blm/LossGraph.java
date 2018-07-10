package cern.japc.japc2lv.multisub.blm;

public class LossGraph
{
	public static final int COLD_MAGNET = 0;
	public static final int WARM_MAGNET = 1;
	public static final int COLLIMATOR = 3;
	public static final String COLD_MAGNETS_PART_NAME = "cold magnets";
	public static final String WARM_MAGNETS_PART_NAME = "warm magnets";

	public static final String YELLOW_PART_NAME = "yellow";
	public static final String RED_PART_NAME = "red";

	private static final int GREEN_LEVEL = 30;
	private static final int YELLOW_LEVEL = 100;

	private double[] yellow = null;
	private double[] red = null;

	private double[] coldMagnets = null;
	private double[] warmMagnets = null;

	public LossGraph(int monitorDataLength)
	{
		yellow = new double[monitorDataLength];
		red = new double[monitorDataLength];
		coldMagnets = new double[monitorDataLength];
		warmMagnets = new double[monitorDataLength];
	}

	public double[] getYellow()
	{
		return yellow;
	}

	public double[] getRed()
	{
		return red;
	}

	public double[] getColdMagnets()
	{
		return coldMagnets;
	}

	public double[] getWarmMagnets() 
	{
		return warmMagnets;
	}

	private void insertYellowElement(int position, double yellowValue)
	{
		yellow[position] = yellowValue;
	}

	private void insertRedElement(int position, double redValue)
	{
		red[position] = redValue;
	}

	private void insertTermalElement(int position, double magnetElementValue, int magnetType)
	{
		if (magnetType == COLD_MAGNET)
		{
			coldMagnets[position] = magnetElementValue;
		}
		else if (magnetType == WARM_MAGNET || magnetType == COLLIMATOR)
		{
			warmMagnets[position] = magnetElementValue;
		}
	}


	public void insertTermalElement(int position, double lossValue, double thresholdValue, int magnetType)
	{
		double level = lossValue * 100/thresholdValue;
		
		if (level < GREEN_LEVEL)
		{
			insertTermalElement(position, lossValue, magnetType);
		}
		else if (level >= GREEN_LEVEL && level< YELLOW_LEVEL)
		{
			insertYellowElement(position, lossValue);
		}
		else if (level >=YELLOW_LEVEL)
		{
			insertRedElement(position, lossValue);
		}
	}
}
