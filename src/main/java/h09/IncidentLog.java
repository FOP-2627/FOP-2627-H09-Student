package h09;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * This class logs incidents that occur in the facility.
 */
public class IncidentLog {

    private int incidentCount;
    private Exception[] incidents;

    /**
     * Constructs a new {@link IncidentLog}.
     */
    @DoNotTouch
    public IncidentLog() {
        this.incidentCount = 0;
        this.incidents = new Exception[5];
    }

    /**
     * Returns the amount of incidents logged.
     *
     * @return the amount of incidents logged
     */
    @DoNotTouch
    public int getIncidentCount() {
        return incidentCount;
    }

    /**
     * Overrides the amount of incidents logged.
     *
     * @param incidentCount the new amount of incidents logged
     */
    @DoNotTouch
    public void setIncidentCount(int incidentCount) {
        this.incidentCount = incidentCount;
    }

    /**
     * Returns the raw logged exceptions as an array.
     *
     * @return the raw logged exceptions as an array
     */
    @DoNotTouch
    public Exception[] getIncidents() {
        return incidents;
    }

    /**
     * Adds an exception to this incident log.
     *
     * @param exception the exception to log
     */
    @StudentImplementationRequired("H9.4.1")
    public void logIncident(Exception exception) {
        // TODO: H9.4.1
        org.tudalgo.algoutils.student.Student.crash("H9.4.1 - Remove if implemented");
    } 

    /**
     * Returns the incident at the specified index.
     *
     * @param index the index of the incident to return
     * @return the incident at the specified index
     */
    @StudentImplementationRequired("H9.4.2")
    public Exception getIncident(int index) {
        // TODO: H9.4.2
        return org.tudalgo.algoutils.student.Student.crash("H9.4.2 - Remove if implemented");
    } 

    /**
     * Prints all logged incidents on the console.
     */
    @StudentImplementationRequired("H9.4.3")
    public void printIncidentLog() {
        // TODO: H9.4.3
        org.tudalgo.algoutils.student.Student.crash("H9.4.3 - Remove if implemented");
    } 
}
