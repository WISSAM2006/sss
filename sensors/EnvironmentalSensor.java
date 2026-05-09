package farming.sensors;

import farming.exceptions.SensorException;

/**
 * Measures environmental conditions: temperature, humidity, or rainfall.
 * Allowed measureTypes: "temperature" | "humidity" | "rainfall"
 */
public class EnvironmentalSensor extends Sensor {
    private static final java.util.Set<String> VALID_TYPES =
            java.util.Set.of("temperature", "humidity", "rainfall");

    private final String measureType;

    public EnvironmentalSensor(String code, String measureType,
                               double minThreshold, double maxThreshold) {
        super(code, minThreshold, maxThreshold);
        if (measureType == null || !VALID_TYPES.contains(measureType.toLowerCase()))
            throw new IllegalArgumentException(
                "Invalid measureType. Must be one of: " + VALID_TYPES);
        this.measureType = measureType.toLowerCase();
    }

    public String getMeasureType() { return measureType; }

    @Override
    protected NumericalReading doSendReading() {
        // Simulate a sensor reading within or near the threshold range
        double simValue = getMinThreshold() + Math.random() * (getMaxThreshold() - getMinThreshold()) * 1.1;
        String unit = switch (measureType) {
            case "temperature" -> "°C";
            case "humidity"    -> "%";
            case "rainfall"    -> "mm";
            default            -> "";
        };
        return new NumericalReading(this, Math.round(simValue * 100.0) / 100.0, unit);
    }

    @Override
    public NumericalReading sendReading() throws SensorException {
        return (NumericalReading) super.sendReading();
    }
}
