package cern.tgm;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cern.accsoft.commons.domain.CernTimingDomain;
import cern.japc.core.DeviceDescriptor;
import cern.japc.core.Parameters;
import cern.japc.core.factory.ParameterFactory;
import cern.timing.client.DomainService;
import cern.timing.client.Timing;
import cern.timing.domain.Cycle;
import cern.timing.domain.EnumItem;
import cern.timing.domain.FieldDescriptor;
import cern.timing.domain.FieldValue;
import cern.timing.domain.SuperCycle;
import cern.timing.domain.TimingFields;

/**
 * Replacement of the TgmUtil of japc-ext-tgm (EOL for LS3) for the TGM information used by this service. The
 * information is now read with the timing-client:
 * <ul>
 * <li>TGM machine = timing domain ({@link CernTimingDomain})</li>
 * <li>TGM group = timing field of the domain (USER, PROG_DEST, ...)</li>
 * <li>TGM line = enum item of the timing field</li>
 * </ul>
 */
public class TgmUtil {
    private static final Logger LOGGER = LoggerFactory.getLogger(TgmUtil.class);

    /** 'Machine' returned for devices without timing domain (same value as in japc-ext-tgm) */
    public static final String ASYNC = "ASYNC";

    private static final String USER = TimingFields.USER;
    /** FCT machine should never be used at the application level (as before) */
    private static final String TGM_MACHINE_FCT = "FCT";

    private TgmUtil() {
        // static class
    }

    /**
     * Returns the timing domain (TGM machine) name of the device or parameter, ASYNC when it has none.
     *
     * @param name device or japc Parameter name
     * @return the timing domain name or ASYNC
     */
    public static String getTgmMachineName(String name) {
        String machine = ASYNC;
        String deviceName = name;

        if (Parameters.isParameterName(name)) {
            deviceName = Parameters.extractDeviceName(name);
        }

        DeviceDescriptor deviceDescriptor = ParameterFactory.newInstance().getDeviceDescriptor(deviceName);
        String timingDomain = deviceDescriptor.getTimingDomain();
        if (timingDomain != null && !timingDomain.isEmpty()) {
            machine = timingDomain;
        }
        return machine;
    }

    /**
     * Returns the available machine (timing domain) names, sorted.
     *
     * @return the available machine names
     */
    public static String[] getTgmMachineNames() {
        Set<String> machines = new TreeSet<>();
        try {
            for (CernTimingDomain domain : CernTimingDomain.values()) {
                if (!TGM_MACHINE_FCT.equals(domain.getName())) {
                    machines.add(domain.getName());
                }
            }
        } catch (Exception ex) {
            LOGGER.debug(".getTgmMachineNames()", ex);
        }
        return machines.toArray(new String[machines.size()]);
    }

    /**
     * Returns the group (timing field) names of the machine (timing domain), sorted.
     *
     * @param machine the machine name
     * @return the group names, empty if the machine is unknown
     */
    public static String[] getTgmGroups(String machine) {
        Set<String> groups = new TreeSet<>();
        try {
            for (FieldDescriptor field : Timing.getFieldDescriptors(machine)) {
                groups.add(field.getName());
            }
        } catch (Exception ex) {
            LOGGER.debug(".getTgmGroups(" + machine + ")", ex);
        }
        return groups.toArray(new String[groups.size()]);
    }

    /**
     * The timing-client has no description (comment) of the groups.
     *
     * @return an empty String, as TgmUtil did when the comment could not be read
     */
    public static String getTgmGroupComment(String machine, String groupName) {
        return "";
    }

    /**
     * The timing-client has no description (comment) of the lines.
     *
     * @return an empty String
     */
    public static String getTgmLineComment(String machine, String groupName, String lineName) {
        return "";
    }

    /**
     * Returns the line names (enum items of the timing field, ordered by value) of the group of the machine.
     *
     * @param machine the machine name
     * @param group the group name
     * @return the line names, empty if there are none
     */
    public static String[] getLinesforMachineGroup(String machine, String group) {
        String[] lines = new String[0];
        if (!(USER.equals(group) && isNonPpmTgmMachine(machine))) {
            try {
                FieldDescriptor field = Timing.getFieldDescriptor(machine, group);
                if (field == null) {
                    LOGGER.error("TGMutil: cannot get {}/{} GROUP information.", machine, group);
                } else {
                    List<EnumItem> items = new ArrayList<>(field.getEnumItems());
                    items.sort(Comparator.comparingInt(EnumItem::getValue));
                    lines = new String[items.size()];
                    for (int i = 0; i < lines.length; i++) {
                        lines[i] = items.get(i).getName();
                    }
                }
            } catch (Exception ex) {
                LOGGER.error("TGMutil: cannot get lines for ({},{}) ", machine, group, ex);
            }
        }
        return lines;
    }

    /**
     * Returns the values of the group which are played in the current super cycle of the machine (for the USER
     * group: the active users).
     *
     * @param machine the machine name
     * @param group the group name
     * @return the active cycles
     * @throws Exception if the machine or the group do not exist or the timing information is not available
     */
    public static String[] getActiveCycles(String machine, String group) throws Exception {
        if (!CernTimingDomain.exists(machine)) {
            throw new Exception("Bad TgmMachine: " + machine);
        }
        DomainService domainService = Timing.getDomainService(machine);
        if (domainService.getFieldDescriptor(group) == null) {
            throw new Exception("Bad TgmGroup " + group);
        }

        Set<String> cycles = new LinkedHashSet<>();
        if (USER.equals(group)) {
            cycles.addAll(Timing.getActiveUsers(machine));
        } else {
            SuperCycle superCycle = Timing.getSuperCycle(machine);
            if (superCycle != null) {
                for (Cycle cycle : superCycle.getAllCycles()) {
                    FieldValue value = cycle.getFieldValues().get(group);
                    if (value != null) {
                        cycles.add(String.valueOf(TimingFields.getFieldValueOrDefault(value, null)));
                    }
                }
            }
        }
        return cycles.toArray(new String[cycles.size()]);
    }

    /**
     * Returns true if the machine (timing domain) is not a PPM (cycling) one or is unknown.
     */
    private static boolean isNonPpmTgmMachine(String machine) {
        try {
            return !CernTimingDomain.valueOf(machine).isCycling();
        } catch (Exception ex) {
            // unknown domain
            return true;
        }
    }
}
