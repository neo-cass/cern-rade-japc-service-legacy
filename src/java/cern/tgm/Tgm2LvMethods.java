package cern.tgm;

import cern.rade.japcnaming.Japc2LvMethod;

/**
 * This class contains all names of the tgm2lv methods. They are only used in
 * {@link TgmService} servlet for distinguishing of which tgm method should be
 * called on a certain moment
 * @author vshaipov
 *
 */
public enum Tgm2LvMethods {
	GET_TRIGGER_NAMES("getTriggerNames"),
	GET_TGM_OBJECT("getTgmObj"),
	DEVICE_NAME("device name"),
	GROUPS_COUNT("groups count"),
	DEVICE_MASK("device mask");

	private String methodName;

	/**
	 * Retrieves an Enum by its value
	 * 
	 * @param methodName
	 *            a value which is contained by Enum
	 * @return Enum corresponding to its value, or NULL in case if non of Emums
	 *         contains a value such as the method name argument
	 */
	public static Tgm2LvMethods getEnum(String methodName) {
		Tgm2LvMethods[] values = Tgm2LvMethods.values();
		for (Tgm2LvMethods tgmMethod : values) {
			String standartMethodName = tgmMethod.getMethodName();
			if (standartMethodName.equals(methodName)) {
				return tgmMethod;
			}
		}
		return null;
	}
	
	/**
	 * Retrieves a TGM method name
	 * @return
	 */
	public String getMethodName() {
		return methodName;
	}

	private Tgm2LvMethods(String methodName) {
		this.methodName = methodName;
	}
}
