package farming.sensors;

/**
 * A sensor reading carrying a single numerical value and its unit of measurement.
 * Used by environmental, soil, water, and biometric sensors.
 */
public class NumericalReading extends SensorReading {
    private final double value;
    private final String unit;

    public NumericalReading(Sensor sensor, double value, String unit) {
        super(sensor);
        if (unit == null || unit.isBlank())
            throw new IllegalArgumentException("Unit cannot be empty.");
        this.value = value;
        this.unit = unit;
    }

    public double getValue() { return value; }
    public String getUnit() { return unit; }

    @Override
    public String toString() {
        return String.format("NumericalReading[sensor=%s, value=%.3f %s, time=%s]",
                getSensor().getCode(), value, unit, getTimestamp());
    }
}
