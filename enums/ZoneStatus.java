package farming.enums;

/**
 * Represents the operational status of a farm zone.
 */
public enum ZoneStatus {
    ACTIVE("Active"),
    SUSPENDED("Suspended");

    private final String label;
    ZoneStatus(String label) { this.label = label; }
    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
