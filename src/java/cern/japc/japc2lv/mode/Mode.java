package cern.japc.japc2lv.mode;

/**
 * JAPC operation Modes
 *
 * @author ${user}
 * @version $Revision$, $Date$, $Author$
 */
public enum Mode {
	RDA_SUB_PUSH, INCA_SUB_PUSH, RDA_SUB_PULL, INCA_SUB_PULL, RDA_GET, INCA_GET, RDA_SET, INCA_SET, UNKNOWN;

	public static Mode getModeByName(String mode) {
		if (mode.equals("RDA_SUB_PUSH")) {
			return RDA_SUB_PUSH;
		} else if (mode.equals("INCA_SUB_PUSH")) {
			return INCA_SUB_PUSH;
		} else if (mode.equals("RDA_SUB_PULL")) {
			return RDA_SUB_PULL;
		} else if (mode.equals("INCA_SUB_PULL")) {
			return INCA_SUB_PULL;
		} else if (mode.equals("RDA_GET")) {
			return RDA_GET;
		} else if (mode.equals("INCA_GET")) {
			return INCA_GET;
		} else if (mode.equals("RDA_SET")) {
			return RDA_SET;
		} else if (mode.equals("INCA_SET")) {
			return INCA_SET;
		} else {
			return UNKNOWN;
		}
	}
}