package farming.enums;

/**
 * Represents the operational status of a sensor.
 */
public enum SensorStatus {
    ACTIVE("Active"),
    FAULTY("Faulty"),
    SUSPENDED("Suspended");

    private final String label;
    SensorStatus(String label) { this.label = label; }
    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
