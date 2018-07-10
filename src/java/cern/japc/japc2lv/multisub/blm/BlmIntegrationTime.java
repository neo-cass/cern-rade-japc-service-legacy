package cern.japc.japc2lv.multisub.blm;

public enum BlmIntegrationTime 
{
	US_40(0),
	US_80(1),
	US_320(2),
	US_640(3),
	US_2560(4),
	MS_10(5),
	MS_82(6),
	MS_655(7),
	S_1point3(8),
	S_5point2(9),
	S_20point9(10),
	S_83point8(11),
	UNKNOWN(12);

	private int position;
	
	BlmIntegrationTime(int position)
	{
		this.position = position;
	}

	public int getPosition()
	{
		return position;
	}
}
