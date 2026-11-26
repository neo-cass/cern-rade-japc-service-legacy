package cern.tgm;


public class TgmLineObj {
	private String tgmGroupName;
	private String tgmLineName;
	private String tgmLineDescription;
	private String tgmMachineName;

	public TgmLineObj() {
	}

	public TgmLineObj(String tgmMachineName, String tgmGroupName,
			String tgmLineName) {
		this.tgmGroupName = tgmGroupName;
		this.tgmLineName = tgmLineName;
		this.tgmMachineName = tgmMachineName;
		setTgmLineDescription(tgmGroupName, tgmMachineName, tgmLineName);
	}

	public String getTgmGroupName() {
		return tgmGroupName;
	}

	public String getTgmMachineName() {
		return tgmMachineName;
	}

	public String getTgmLineName() {
		return tgmLineName;
	}

	public String getTgmLineDescription() {
		return tgmLineDescription;
	}

	public void setTgmLineDescription(String tgmGroupName,
			String tgmMachineName, String tgmLineName) {
		// the timing-client does not provide the comment of the lines
		this.tgmLineDescription = TgmUtil.getTgmLineComment(tgmMachineName, tgmGroupName, tgmLineName);
	}

	public void setTgmLineDescription(String tgmLineDescription) {
		this.tgmLineDescription = tgmLineDescription;
	}

	public void setTgmGroupName(String tgmGroupName) {
		this.tgmGroupName = tgmGroupName;
	}

	public void setTgmLineName(String tgmLineName) {
		this.tgmLineName = tgmLineName;
	}

	public void setTgmMachineName(String tgmMachineName) {
		this.tgmMachineName = tgmMachineName;
	}

	public String toString() {
		return getTgmMachineName() + "." + getTgmGroupName() + "."
				+ getTgmLineName() + " " + getTgmLineDescription();
	}
}
