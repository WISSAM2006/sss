package farming.records;

import farming.zones.Zone;
import java.time.LocalDate;

/**
 * Abstract base class for all zone production records.
 * Each zone generates exactly one type of production record.
 */
public abstract class ProductionRecord {
    private final LocalDate date;
    private final Zone zone;

    protected ProductionRecord(LocalDate date, Zone zone) {
        if (date == null)
            throw new IllegalArgumentException("Date cannot be null.");
        if (zone == null)
            throw new IllegalArgumentException("Zone cannot be null.");
        this.date = date;
        this.zone = zone;
    }

    public LocalDate getDate() { return date; }
    public Zone getZone() { return zone; }

    /**
     * Records (prints) the production data.
     * Each subclass provides specific output.
     */
    public abstract void record();
}
