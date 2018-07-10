package cern.tgm;

import java.util.ArrayList;

import cern.japc.ext.tgm.TgmUtil;

public class TgmGroupObj {

	private String tgmMachineName;
	private String tgmGroupName;
	private String tgmGroupDescription;
	private ArrayList<TgmLineObj> tgmLinesList = new ArrayList<TgmLineObj>();

	/**
	 * the constructor allows to generate a TGM GROUP object with filled TGM LINES
	 * 
	 * @param tgmMachineName
	 *            the name of MACHINE (LHS,PSB,SPS e.t.c.)
	 * @param tgmGroupName
	 *            the name of TGM GROUP
	 */
	public TgmGroupObj(String tgmMachineName, String tgmGroupName) {
		this.tgmMachineName = tgmMachineName;
		this.tgmGroupName = tgmGroupName;
		setTgmGroupDescription(tgmGroupName);
		setTgmLinesList(tgmMachineName, tgmGroupName);
	}
	
	/**
	 *constructor
	 * 
	 * @param tgmGroupDescription a description of TGM GROUP 
	 * @param tgmGroupName the name of TGM GROUP
	 * @param tgmLinesList the list of TGM LINEs
	 * @param tgmMachineName the name of machine  
	 */
	public TgmGroupObj(String tgmGroupDescription, String tgmGroupName,
			ArrayList<TgmLineObj> tgmLinesList, String tgmMachineName) {
		super();
		this.tgmGroupDescription = tgmGroupDescription;
		this.tgmGroupName = tgmGroupName;
		this.tgmLinesList = tgmLinesList;
		this.tgmMachineName = tgmMachineName;
	}

	public String getTgmMachineName() {
		return tgmMachineName;
	}

	public String getTgmGroupName() {
		return tgmGroupName;
	}

	public String getTgmGroupDescription() {
		return tgmGroupDescription;
	}
	
	public void setTgmGroupDescription(String tgmGroupName) {
		this.tgmGroupDescription = TgmUtil.getTgmGroupComment(tgmMachineName,
				tgmGroupName);
	}

	public void setTgmGroupDescr(String tgmGroupDescription) {
		this.tgmGroupDescription = tgmGroupDescription;
	}

	public ArrayList<TgmLineObj> getTgmLinesList() {
		return tgmLinesList;
	}

	public void setTgmLinesList(String tgmMachineName, String tgmGroupName) {
		String[] lines = TgmUtil.getLinesforMachineGroup(tgmMachineName,
				tgmGroupName);
		for (int i = 0; i < lines.length; i++) {
			TgmLineObj tgmLineObj = new TgmLineObj(tgmMachineName,
					tgmGroupName, lines[i]);
			this.tgmLinesList.add(tgmLineObj);
//			this.tgmLineDescriptionsList.add(tgmLineObj.getTgmLineDescription());
		}
	}

	public void setTgmLinesList(ArrayList<TgmLineObj> tgmLinesList) {
		this.tgmLinesList = tgmLinesList;
	}

	public String toString() {
		String header =  getTgmMachineName() + " " + getTgmGroupName() + "\n";
		ArrayList<TgmLineObj > linesList = getTgmLinesList();
		String info = new String("");
		for (TgmLineObj tgmLineObj : linesList) {
			 info = info.concat(tgmLineObj.getTgmLineName() + " " + tgmLineObj.getTgmLineDescription() + "\n");
		}
		return header.concat(info);
	}
	
	
//	public ArrayList<String> getTgmLineDescriptionsList() {
//		return tgmLineDescriptionsList;
//	}
//
//	public void setTgmLineDescriptionsList(ArrayList<String> tgmLineDescriptionsList) {
//		this.tgmLineDescriptionsList = tgmLineDescriptionsList;
//	}

	public void setTgmMachineName(String tgmMachineName) {
		this.tgmMachineName = tgmMachineName;
	}

	public void setTgmGroupName(String tgmGroupName) {
		this.tgmGroupName = tgmGroupName;
	}
}
