package farming.records;

import farming.zones.Zone;
import java.time.LocalDate;

/**
 * Production record for aquaculture zones (harvest weight in kg).
 */
public class HarvestRecord extends ProductionRecord {
    private final double harvestWeight;

    public HarvestRecord(LocalDate date, Zone zone, double harvestWeight) {
        super(date, zone);
        if (harvestWeight < 0)
            throw new IllegalArgumentException("Harvest weight cannot be negative.");
        this.harvestWeight = harvestWeight;
    }

    public double getHarvestWeight() { return harvestWeight; }

    @Override
    public void record() {
        System.out.printf("[HarvestRecord] Zone='%s' | Date=%s | Weight=%.2f kg%n",
                getZone().getCode(), getDate(), harvestWeight);
    }

    @Override
    public String toString() {
        return String.format("HarvestRecord{zone=%s, date=%s, weight=%.2f kg}",
                getZone().getCode(), getDate(), harvestWeight);
    }
}
