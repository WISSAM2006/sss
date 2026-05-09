package farming.records;

import farming.zones.Zone;
import java.time.LocalDate;

/**
 * Production record for poultry livestock zones (daily egg count).
 */
public class EggRecord extends ProductionRecord {
    private final int eggCount;

    public EggRecord(LocalDate date, Zone zone, int eggCount) {
        super(date, zone);
        if (eggCount < 0)
            throw new IllegalArgumentException("Egg count cannot be negative.");
        this.eggCount = eggCount;
    }

    public int getEggCount() { return eggCount; }

    @Override
    public void record() {
        System.out.printf("[EggRecord] Zone='%s' | Date=%s | Eggs=%d%n",
                getZone().getCode(), getDate(), eggCount);
    }

    @Override
    public String toString() {
        return String.format("EggRecord{zone=%s, date=%s, eggs=%d}",
                getZone().getCode(), getDate(), eggCount);
    }
}
