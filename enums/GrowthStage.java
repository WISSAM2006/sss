package farming.enums;

/**
 * Represents the growth stage of a crop.
 */
public enum GrowthStage {
    SOWING("Sowing"),
    GERMINATION("Germination"),
    GROWTH("Growth"),
    MATURITY("Maturity"),
    HARVEST("Harvest");

    private final String label;
    GrowthStage(String label) { this.label = label; }
    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
