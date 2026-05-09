package farming.enums;

/**
 * Represents the severity level of an alert.
 */
public enum AlertSeverity {
    WARNING("Warning"),
    CRITICAL("Critical");

    private final String label;
    AlertSeverity(String label) { this.label = label; }
    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
