package cern.japc.japc2lv.multisub.blm;

public enum BlmField 
{
	BLM_TIMESTAMP_FIELD_NAME ("blmTimestamp"),
	LOSS_FIELD_NAME("loss"),
	THRESHOLD_FIELD_NAME("threshold"),
	LOSS_MASKED_FIELD_NAME("lossMasked"),
	LOSS_NOT_MASKED_FIELD_NAME("lossMasked"),
	EXPERT_NAMES_FIELD_NAME("expertNames");
	
	private String blmfieldName;
	
	BlmField(String blmfieldName)
	{
		this.blmfieldName = blmfieldName;
	}
	public String getBlmfieldName() 
	{
		return blmfieldName;
	}
}
