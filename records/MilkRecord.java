package farming.records;

import farming.zones.Zone;
import java.time.LocalDate;

/**
 * Production record for ruminant livestock zones (daily milk yield in litres).
 */
public class MilkRecord extends ProductionRecord {
    private final double milkYield;

    public MilkRecord(LocalDate date, Zone zone, double milkYield) {
        super(date, zone);
        if (milkYield < 0)
            throw new IllegalArgumentException("Milk yield cannot be negative.");
        this.milkYield = milkYield;
    }

    public double getMilkYield() { return milkYield; }

    @Override
    public void record() {
        System.out.printf("[MilkRecord] Zone='%s' | Date=%s | Yield=%.2f L%n",
                getZone().getCode(), getDate(), milkYield);
    }

    @Override
    public String toString() {
        return String.format("MilkRecord{zone=%s, date=%s, yield=%.2f L}",
                getZone().getCode(), getDate(), milkYield);
    }
}
