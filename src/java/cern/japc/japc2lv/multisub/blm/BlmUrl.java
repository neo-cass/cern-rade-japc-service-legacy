package cern.japc.japc2lv.multisub.blm;

public enum BlmUrl
{
	LOSS_FILTERD_URL("BLM.LOSS_FILTERED"),
	BLM_URL("BLM"), 
	LOSS_URL("BLM.LOSS"), 
	THRESHOLD_URL("BLM.THRESHOLD"),
	EXPERT_NAMES_URL("BLM.EXPERTNAMES");

	private String blmUrl;

	BlmUrl(String blmUrl)
	{
		this.blmUrl = blmUrl;
	}

	public String getBlmUrl()
	{
		return blmUrl;
	}
}
