package farming.support;

import farming.enums.CropFamily;
import farming.enums.GrowthStage;
import java.time.LocalDate;

/**
 * Represents a crop planted in a CropZone.
 */
public class Crop {
    private final int id;
    private final CropFamily family;
    private final LocalDate plantingDate;
    private LocalDate harvestDate;
    private GrowthStage growthStage;
    private double optimalPHMin;
    private double optimalPHMax;
    private double optimalMoistureMin;
    private double optimalMoistureMax;

    public Crop(int id, CropFamily family, LocalDate plantingDate,
                LocalDate harvestDate, double optimalPHMin, double optimalPHMax,
                double optimalMoistureMin, double optimalMoistureMax) {
        if (id <= 0)
            throw new IllegalArgumentException("Crop ID must be positive.");
        if (family == null)
            throw new IllegalArgumentException("CropFamily cannot be null.");
        if (plantingDate == null)
            throw new IllegalArgumentException("Planting date cannot be null.");
        if (harvestDate != null && harvestDate.isBefore(plantingDate))
            throw new IllegalArgumentException("Harvest date cannot be before planting date.");
        if (optimalPHMin < 0 || optimalPHMin > 14 || optimalPHMax < optimalPHMin)
            throw new IllegalArgumentException("Invalid pH range.");
        if (optimalMoistureMin < 0 || optimalMoistureMax < optimalMoistureMin)
            throw new IllegalArgumentException("Invalid moisture range.");

        this.id = id;
        this.family = family;
        this.plantingDate = plantingDate;
        this.harvestDate = harvestDate;
        this.growthStage = GrowthStage.SOWING;
        this.optimalPHMin = optimalPHMin;
        this.optimalPHMax = optimalPHMax;
        this.optimalMoistureMin = optimalMoistureMin;
        this.optimalMoistureMax = optimalMoistureMax;
    }

    public int getId() { return id; }
    public CropFamily getFamily() { return family; }
    public LocalDate getPlantingDate() { return plantingDate; }
    public LocalDate getHarvestDate() { return harvestDate; }
    public GrowthStage getGrowthStage() { return growthStage; }
    public double getOptimalPHMin() { return optimalPHMin; }
    public double getOptimalPHMax() { return optimalPHMax; }
    public double getOptimalMoistureMin() { return optimalMoistureMin; }
    public double getOptimalMoistureMax() { return optimalMoistureMax; }

    public void updateGrowthStage(GrowthStage stage) {
        if (stage == null)
            throw new IllegalArgumentException("Growth stage cannot be null.");
        this.growthStage = stage;
    }

    /** Returns true if the crop is at HARVEST stage and past its harvest date. */
    public boolean isHarvestReady() {
        return growthStage == GrowthStage.HARVEST &&
               (harvestDate == null || !LocalDate.now().isBefore(harvestDate));
    }

    /** Returns true if the given pH value is within optimal range. */
    public boolean isPHOptimal(double ph) {
        return ph >= optimalPHMin && ph <= optimalPHMax;
    }

    /** Returns true if the given moisture value is within optimal range. */
    public boolean isMoistureOptimal(double moisture) {
        return moisture >= optimalMoistureMin && moisture <= optimalMoistureMax;
    }

    @Override
    public String toString() {
        return String.format("Crop{id=%d, family=%s, stage=%s, planted=%s}",
                id, family, growthStage, plantingDate);
    }
}
