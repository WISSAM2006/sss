package farming.enums;

/**
 * Represents the family/category of a crop.
 */
public enum CropFamily {
    CEREAL("Cereal"),
    VEGETABLE("Vegetable"),
    FRUIT("Fruit");

    private final String label;
    CropFamily(String label) { this.label = label; }
    public String getLabel() { return label; }

    @Override
    public String toString() { return label; }
}
