package h09;

import h09.exceptions.BasinEmptyException;
import h09.exceptions.BasinOverflowException;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * This class describes a structure that can hold a certain amount of water.
 */
public class Basin {

    private final String name;
    private final double maxWaterLevel;
    private double waterLevel;

    /**
     * Constructs a new {@link Basin}.
     *
     * @param name          the name of the basin
     * @param maxWaterLevel the maximum amount of water the basin can hold
     * @param waterAmount   the initial amount of water in the basin
     */
    @DoNotTouch
    public Basin(String name, double maxWaterLevel, double waterAmount) {
        this.name = name;
        this.maxWaterLevel = maxWaterLevel;
        this.waterLevel = waterAmount;
    }

    /**
     * Returns the name of this basin.
     *
     * @return the name of this basin
     */
    @DoNotTouch
    public String getName() {
        return name;
    }

    /**
     * Returns the maximum water level of this basin.
     *
     * @return the maximum water level of this basin.
     */
    @DoNotTouch
    public double getMaxWaterLevel() {
        return maxWaterLevel;
    }

    /**
     * Returns the current water level of this basin.
     *
     * @return the current water level of this basin
     */
    @DoNotTouch
    public double getWaterLevel() {
        return waterLevel;
    }

    /**
     * Adds the given amount of water to this basin.
     *
     * @param amountOfWater the amount of water to add
     * @throws BasinOverflowException if the basin would overflow
     */
    @StudentImplementationRequired("H9.2.1")
    public void addWater(double amountOfWater) {
        // TODO: H9.2.1
        org.tudalgo.algoutils.student.Student.crash("H9.2.1 - Remove if implemented");
    }

    /**
     * Removes the given amount of water from this basin.
     *
     * @param amountOfWater the amount of water to remove
     * @throws BasinEmptyException if the basin does not hold enough water
     */
    @StudentImplementationRequired("H9.2.1")
    public void removeWater(double amountOfWater) {
        // TODO: H9.2.1
        org.tudalgo.algoutils.student.Student.crash("H9.2.1 - Remove if implemented");
    }
}
