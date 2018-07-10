package cern.japc.japc2lv.multisub.rdasub.fesaclassgeneratedsub;

/**
 * 
 * Keeps url's of FESA devices registered in this project
 * 
 * @author vshaipov
 * 
 */
public enum FesaUrl 
{
	LHC_OFSU_ORBIT("FESA.LHC.OFSU/Orbit"), FESA("FESA"), TEST("FESA.LLL.OOOO/someField");
	private String url;

	FesaUrl(String url) 
	{
		this.url = url;
	}

	/**
	 * Retrieves a String value of a FESA url
	 * 
	 * @return
	 */
	public String getUrl()
	{
		return url;
	}
}
