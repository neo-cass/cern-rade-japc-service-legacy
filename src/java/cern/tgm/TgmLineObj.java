package cern.tgm;

import cern.accsoft.timing.tgm.Tgm;
import cern.accsoft.timing.tgm.TgmException;
import cern.accsoft.timing.tgm.TgmIOErrorException;
import cern.accsoft.timing.tgm.TgmLine;
import cern.accsoft.timing.tgm.TgmNoLongerValidException;
import cern.accsoft.timing.tgm.TgmNotFoundException;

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
		try {
			TgmLine tgmLine = Tgm.getTgm().getMachine(tgmMachineName).getGroup(
					tgmGroupName).getDescriptor().getLine(tgmLineName);
			this.tgmLineDescription = tgmLine.getComment();

		} catch (TgmNoLongerValidException e) {
			e.printStackTrace();
		} catch (TgmIOErrorException e) {
			e.printStackTrace();
		} catch (TgmNotFoundException e) {
			e.printStackTrace();
		} catch (TgmException e) {
			e.printStackTrace();
		}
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
