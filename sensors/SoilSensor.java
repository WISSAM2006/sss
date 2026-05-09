package farming.sensors;

import farming.exceptions.SensorException;

/**
 * Measures soil conditions: pH, moisture, or nitrogen content.
 * Allowed measureTypes: "pH" | "moisture" | "nitrogen"
 */
public class SoilSensor extends Sensor {
    private static final java.util.Set<String> VALID_TYPES =
            java.util.Set.of("ph", "moisture", "nitrogen");

    private final String measureType;

    public SoilSensor(String code, String measureType,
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
        double simValue = getMinThreshold() + Math.random() * (getMaxThreshold() - getMinThreshold());
        String unit = switch (measureType) {
            case "ph"       -> "pH";
            case "moisture" -> "%";
            case "nitrogen" -> "mg/kg";
            default         -> "";
        };
        return new NumericalReading(this, Math.round(simValue * 100.0) / 100.0, unit);
    }

    @Override
    public NumericalReading sendReading() throws SensorException {
        return (NumericalReading) super.sendReading();
    }
}
