package h09;

import h09.exceptions.BasinEmptyException;
import h09.exceptions.*;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * This class controls the facility and can transfer water from one basin into another.
 */
public class ControlCenter {

    private Basin[] basins;
    private int basinCount;

    private final IncidentLog incidentLog;
    private final Pump pump;

    /**
     * Constructs a new {@link ControlCenter}.
     *
     * @param basinCapacity the initial amount of basins in this facility
     */
    @DoNotTouch
    public ControlCenter(int basinCapacity) {
        if (basinCapacity <= 0) {
            basinCapacity = 1;
        }

        basins = new Basin[basinCapacity];
        basinCount = 0;

        incidentLog = new IncidentLog();
        pump = new Pump();
    }

    /**
     * Returns the incident log.
     *
     * @return the incident log
     */
    @DoNotTouch
    public IncidentLog getIncidentLog() {
        return incidentLog;
    }

    /**
     * Adds a basin to the facility.
     *
     * @param basin the basin to add
     */
    @DoNotTouch
    public void addBasin(Basin basin) {
        if (basinCount == basins.length) {
            Basin[] newBasins = new Basin[basins.length * 2];

            for (int i = 0; i < basins.length; i++) {
                newBasins[i] = basins[i];
            }
            basins = newBasins;
        }

        basins[basinCount] = basin;
        basinCount++;
    }

    /**
     * Searches for a basin by name and returns it if found.
     *
     * @param name the name of the basin to search for
     * @return the found basin
     * @throws BasinNotFoundException if no basin with the given name is found
     */
    @StudentImplementationRequired("H9.5.1")
    public Basin findBasin(String name) {
        // TODO: H9.5.1
        return org.tudalgo.algoutils.student.Student.crash("H9.5.1 - Remove if implemented");
    }

    /**
     * Transfers water from one basin into another.
     *
     * @param sourceName the name of the basin to transfer the water from
     * @param targetName the name of the basin to transfer the water to
     * @param amount     the amount of water to transfer
     * @throws BasinNotFoundException if no basin is found for {@code sourceName} or {@code targetName}
     * @throws BasinEmptyException    if the source basin is empty
     * @throws BasinOverflowException if the target basin would overflow
     */
    @StudentImplementationRequired("H9.5.2")
    public void transfer(String sourceName, String targetName, double amount) {
        // TODO: H9.5.2
        org.tudalgo.algoutils.student.Student.crash("H9.5.2 - Remove if implemented");
    }

    /**
     * Safely transfers water from one basin into another.
     * If any exceptions occur while transferring, they will be added to the incident log.
     *
     * @param sourceName the name of the basin to transfer the water from
     * @param targetName the name of the basin to transfer the water to
     * @param amount     the amount of water to transfer
     */
    @StudentImplementationRequired("H9.5.3")
    public void safeTransfer(String sourceName, String targetName, double amount) {
        // TODO: H9.5.3
        org.tudalgo.algoutils.student.Student.crash("H9.5.3 - Remove if implemented");
    }
}
