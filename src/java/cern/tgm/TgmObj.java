package cern.tgm;

import java.io.IOException;
import java.util.ArrayList;

import cern.japc.ext.tgm.TgmUtil;
import cern.rade.datacoding.ContainerType;
import cern.rade.datacoding.DataContainer;

public class TgmObj {
	private String tgmMachineName;
	private ArrayList<TgmGroupObj> tgmGroupList = new ArrayList<TgmGroupObj>();

	/**
	 * constructor
	 * 
	 * @param tgmGroupList
	 *            the list of TGM GROUPS
	 * @param tgmMachineName
	 *            the name of machine
	 */
	public TgmObj(ArrayList<TgmGroupObj> tgmGroupList, String tgmMachineName) {
		super();
		this.tgmGroupList = tgmGroupList;
		this.tgmMachineName = tgmMachineName;
	}

	/**
	 * the constructor allows to generate a TGM Object described in the web page
	 * of Timing section
	 * http://ab-dep-co-ht.web.cern.ch/ab-dep-co-ht/timing/Seq/tgm.htm#
	 * 
	 * @param tgmMachineName
	 *            the name of machine
	 */
	public TgmObj(String tgmMachineName) {
		this.tgmMachineName = tgmMachineName;
		String[] tgmGroups = TgmUtil.getTgmGroups(tgmMachineName);
		for (int i = 0; i < tgmGroups.length; i++) {
			TgmGroupObj tgmGroupObj = new TgmGroupObj(tgmMachineName,
					tgmGroups[i]);
			this.tgmGroupList.add(tgmGroupObj);
		}
	}

	public String getTgmMachineName() {
		return tgmMachineName;
	}

	public void setTgmMachineName(String tgmMachineName) {
		this.tgmMachineName = tgmMachineName;
	}

	public ArrayList<TgmGroupObj> getTgmGroupList() {
		return tgmGroupList;
	}

	public void setTgmGroupList(ArrayList<TgmGroupObj> tgmGroupList) {
		this.tgmGroupList = tgmGroupList;
	}

	public String toString() {
		String info = new String("");
		ArrayList<TgmGroupObj> tgmGroupsList = getTgmGroupList();
		for (TgmGroupObj tgmGroupObj : tgmGroupsList) {
			info = info.concat(tgmGroupObj.toString() + "\n");
			ArrayList<TgmLineObj> tgmLinesList = tgmGroupObj.getTgmLinesList();
			for (TgmLineObj tgmLineObj : tgmLinesList) {
				info = info.concat(tgmLineObj.toString() + "\n");
			}
		}
		return info;
	}

	public void encodeTgmObj(DataContainer data) throws IOException {
	
		data.writeString("machine name", tgmMachineName);
		data.writeInt(Tgm2LvMethods.GROUPS_COUNT.getMethodName(), tgmGroupList.size());
		
		for (int i = 0; i < tgmGroupList.size(); i++) {
			DataContainer dataIn = new DataContainer(ContainerType.CLUSTER);
			
			dataIn.writeString("group name", tgmGroupList.get(i).getTgmGroupName());
			dataIn.writeString("group description", tgmGroupList.get(i).getTgmGroupDescription());
			
			ArrayList<TgmLineObj> tgmLineList = tgmGroupList.get(i).getTgmLinesList();
			String[] tgmLineNameArr = new String[tgmLineList.size()];
			String[] tgmLineDescriptionArr = new String[tgmLineList.size()];
			for (int j = 0; j<tgmLineList.size(); j++){
				tgmLineNameArr[j] = tgmLineList.get(j).getTgmLineName();
				tgmLineDescriptionArr[j] = tgmLineList.get(j).getTgmLineDescription();
			}
			
			dataIn.writeStringArr("line name", tgmLineNameArr);
			dataIn.writeStringArr("line description", tgmLineDescriptionArr);
			
			data.writeCluster(Integer.toString(i), dataIn);
		}
	}
}
