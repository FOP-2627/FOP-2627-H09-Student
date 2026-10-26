package h09;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.util.Random;

/**
 * This class specifies a sensor for measuring pH, pollution and temperature.
 */
@DoNotTouch
public class Sensor {

    private static final Random RANDOM = new Random(1234567890L);
    private int durability;

    /**
     * Constructs a new {@link Sensor} with 100% durability.
     */
    public Sensor() {
        this.durability = 100;
    }

    /**
     * Constructs a new {@link Sensor} with the specified durability.
     *
     * @param durability the durability of the sensor
     */
    public Sensor(int durability) {
        this.durability = durability;
    }

    /**
     * Measures the pH level.
     *
     * @return the measured pH level
     */
    public double measurePh() {
        return RANDOM.nextGaussian(6, 0.2 + Math.abs(durability-- - 100) * 0.05);
    }

    /**
     * Measures the pollution level.
     *
     * @return the measured pollution level
     */
    public double measurePollution() {
        return RANDOM.nextGaussian(5, 0.1 + Math.abs(durability-- - 100) * 0.03);
    }

    /**
     * Measures the temperature.
     *
     * @return the measured temperature
     */
    public double measureTemperature() {
        return RANDOM.nextGaussian(20, 2 + Math.abs(durability-- - 100) * 0.1);
    }
}
