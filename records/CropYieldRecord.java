package farming.records;

import farming.zones.Zone;
import java.time.LocalDate;

/**
 * Production record for crop zones (crop yield amount in tonnes/ha).
 */
public class CropYieldRecord extends ProductionRecord {
    private final double yieldAmount;

    public CropYieldRecord(LocalDate date, Zone zone, double yieldAmount) {
        super(date, zone);
        if (yieldAmount < 0)
            throw new IllegalArgumentException("Yield amount cannot be negative.");
        this.yieldAmount = yieldAmount;
    }

    public double getYieldAmount() { return yieldAmount; }

    @Override
    public void record() {
        System.out.printf("[CropYieldRecord] Zone='%s' | Date=%s | Yield=%.2f t/ha%n",
                getZone().getCode(), getDate(), yieldAmount);
    }

    @Override
    public String toString() {
        return String.format("CropYieldRecord{zone=%s, date=%s, yield=%.2f t/ha}",
                getZone().getCode(), getDate(), yieldAmount);
    }
}
