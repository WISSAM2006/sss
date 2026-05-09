package farming.sensors;

import farming.animals.Animal;
import farming.exceptions.SensorException;

/**
 * Monitors an animal's body temperature and activity level (steps/min).
 * Attached to a specific animal in a livestock zone.
 */
public class BiometricSensor extends Sensor {
    private Animal animal;

    /** measureType: "bodyTemp" (°C) or "activity" (steps/min) */
    private final String measureType;

    public BiometricSensor(String code, Animal animal, String measureType,
                           double minThreshold, double maxThreshold) {
        super(code, minThreshold, maxThreshold);
        if (animal == null)
            throw new IllegalArgumentException("Animal cannot be null for a BiometricSensor.");
        if (measureType == null || (!measureType.equals("bodyTemp") && !measureType.equals("activity")))
            throw new IllegalArgumentException("measureType must be 'bodyTemp' or 'activity'.");
        this.animal = animal;
        this.measureType = measureType;
    }

    public Animal getAnimal() { return animal; }
    public String getMeasureType() { return measureType; }

    @Override
    protected NumericalReading doSendReading() {
        double simValue = getMinThreshold() + Math.random() * (getMaxThreshold() - getMinThreshold());
        String unit = measureType.equals("bodyTemp") ? "°C" : "steps/min";
        return new NumericalReading(this, Math.round(simValue * 100.0) / 100.0, unit);
    }

    @Override
    public NumericalReading sendReading() throws SensorException {
        return (NumericalReading) super.sendReading();
    }
}
