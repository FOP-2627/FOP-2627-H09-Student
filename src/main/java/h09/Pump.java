package h09;

import h09.exceptions.BasinEmptyException;
import h09.exceptions.BasinOverflowException;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * This class specifies a structure that can transfer water from one basin to another.
 */
public class Pump {

    /**
     * Transfers water from one basin into another.
     *
     * @param source the source basin
     * @param target the target basin
     * @param amount the amount of water to transfer
     * @throws BasinEmptyException    if the source basin does not have enough water
     * @throws BasinOverflowException if the target basin would overflow
     */
    @StudentImplementationRequired("H9.2.2")
    public void pump(Basin source, Basin target, double amount) {
        // TODO: H9.2.2
        org.tudalgo.algoutils.student.Student.crash("H9.2.2 - Remove if implemented");
    }
}
