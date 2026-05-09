package farming.enums;

/**
 * Represents the health status of an animal.
 */
public enum HealthStatus {
    HEALTHY("Healthy"),
    SICK("Sick"),
    QUARANTINED("Quarantined");

    private final String label;
    HealthStatus(String label) { this.label = label; }
    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
