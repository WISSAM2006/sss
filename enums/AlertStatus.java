package farming.enums;

/**
 * Represents the current status of an alert.
 */
public enum AlertStatus {
    NEW("New"),
    ACKNOWLEDGED("Acknowledged"),
    DISMISSED("Dismissed");

    private final String label;
    AlertStatus(String label) { this.label = label; }
    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
