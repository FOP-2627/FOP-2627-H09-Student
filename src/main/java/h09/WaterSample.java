package h09;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * This class represents a sample of water taken from a basin.
 */
public class WaterSample {

    private final double phValue;
    private final double pollution;
    private final double temperature;

    /**
     * Constructs a new {@link WaterSample}.
     *
     * @param phValue     the pH value of the water sample
     * @param pollution   the pollution level of the water sample
     * @param temperature the temperature of the water sample
     */
    @DoNotTouch
    public WaterSample(double phValue, double pollution, double temperature) {
        checkArguments(phValue, pollution, temperature);

        this.phValue = phValue;
        this.pollution = pollution;
        this.temperature = temperature;
    }

    /**
     * Returns the pH value of this sample.
     *
     * @return the pH value of this sample
     */
    @DoNotTouch
    public double getPhValue() {
        return phValue;
    }

    /**
     * Returns the pollution level of this sample.
     *
     * @return the pollution level of this sample
     */
    @DoNotTouch
    public double getPollution() {
        return pollution;
    }

    /**
     * Returns the temperature of this sample.
     *
     * @return the temperature of this sample
     */
    @DoNotTouch
    public double getTemperature() {
        return temperature;
    }

    /**
     * Checks the validity of the arguments for constructing a {@link WaterSample}.
     *
     * @param phValue     the pH value of this sample
     * @param pollution   the pollution level of this sample
     * @param temperature the temperature of this sample
     */
    @StudentImplementationRequired("H9.3.1")
    private static void checkArguments(double phValue, double pollution, double temperature) {
        // TODO: H9.3.1
        org.tudalgo.algoutils.student.Student.crash("H9.3.1 - Remove if implemented");
    }

    /**
     * Creates a new {@link WaterSample} based on the measurements from the given {@link Sensor}.
     *
     * @param sensor the sensor to measure the water sample
     * @return the created water sample
     */
    @StudentImplementationRequired("H9.3.2")
    public static WaterSample createWaterSample(Sensor sensor) {
        // TODO: H9.3.2
        return org.tudalgo.algoutils.student.Student.crash("H9.3.2 - Remove if implemented");
    }
}
