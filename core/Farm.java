package farming.core;

import farming.enums.ZoneStatus;
import farming.exceptions.DuplicateEntityException;
import farming.exceptions.EntityNotFoundException;
import farming.exceptions.ZoneException;
import farming.records.ProductionRecord;
import farming.sensors.Alert;
import farming.zones.Zone;

import java.util.*;

/**
 * The central class of the Smart Farming system.
 *
 * Manages all zones through:
 *   - A HashMap<String, Zone> for O(1) code-based lookup
 *   - An ArrayList<Zone> preserving insertion order for display
 *   - A LinkedList<ProductionRecord> for efficient record prepending
 *   - An ArrayDeque<Alert> as the global alert queue (FIFO)
 */
public class Farm {
    private final String name;
    private final List<Zone> zones;                     // ordered list
    private final Map<String, Zone> zoneIndex;          // code → zone (fast lookup)
    private final LinkedList<ProductionRecord> records; // most-recent first
    private final ArrayDeque<Alert> alertQueue;         // global alert queue

    public Farm(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Farm name cannot be empty.");
        this.name = name;
        this.zones = new ArrayList<>();
        this.zoneIndex = new HashMap<>();
        this.records = new LinkedList<>();
        this.alertQueue = new ArrayDeque<>();
    }

    // ── Zone management ──────────────────────────────────────────────────────

    public void addZone(Zone z) throws DuplicateEntityException {
        if (z == null) throw new IllegalArgumentException("Zone cannot be null.");
        if (zoneIndex.containsKey(z.getCode()))
            throw new DuplicateEntityException("Zone", z.getCode());
        zones.add(z);
        zoneIndex.put(z.getCode(), z);
    }

    public void removeZone(Zone z) throws EntityNotFoundException {
        if (z == null || !zoneIndex.containsKey(z.getCode()))
            throw new EntityNotFoundException("Zone", z == null ? "null" : z.getCode());
        zones.remove(z);
        zoneIndex.remove(z.getCode());
    }

    public Zone getZoneByCode(String code) throws EntityNotFoundException {
        Zone z = zoneIndex.get(code);
        if (z == null) throw new EntityNotFoundException("Zone", code);
        return z;
    }

    public List<Zone> getZones() { return Collections.unmodifiableList(zones); }

    public List<Zone> getActiveZones() {
        List<Zone> active = new ArrayList<>();
        for (Zone z : zones)
            if (z.getStatus() == ZoneStatus.ACTIVE) active.add(z);
        return active;
    }

    // ── Production records ───────────────────────────────────────────────────

    public void addRecord(ProductionRecord r) {
        if (r == null) throw new IllegalArgumentException("Record cannot be null.");
        records.addFirst(r);   // most recent at head
        r.record();            // print to console
    }

    public List<ProductionRecord> getRecords() {
        return Collections.unmodifiableList(records);
    }

    /** Returns all records for a given zone code. */
    public List<ProductionRecord> getRecordsByZone(String zoneCode) {
        List<ProductionRecord> result = new ArrayList<>();
        for (ProductionRecord r : records)
            if (r.getZone().getCode().equals(zoneCode)) result.add(r);
        return result;
    }

    // ── Alert management ─────────────────────────────────────────────────────

    public void enqueueAlert(Alert a) {
        if (a == null) throw new IllegalArgumentException("Alert cannot be null.");
        alertQueue.offer(a);
    }

    /** Processes and returns the next alert in the queue. */
    public Alert pollNextAlert() {
        return alertQueue.poll();
    }

    public int pendingAlertCount() { return alertQueue.size(); }

    public List<Alert> getAllQueuedAlerts() {
        return new ArrayList<>(alertQueue);
    }

    // ── Overview ─────────────────────────────────────────────────────────────

    /** Prints a full overview of all zones and their entities. */
    public void printOverview() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║  FARM OVERVIEW: " + name);
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.printf("║  Total zones  : %d (active: %d)%n",
                zones.size(), getActiveZones().size());
        System.out.printf("║  Total records: %d%n", records.size());
        System.out.printf("║  Pending alerts: %d%n", alertQueue.size());
        System.out.println("╠══════════════════════════════════════════════╣");
        for (Zone z : zones) {
            System.out.println("║  " + z);
        }
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    public String getName() { return name; }

    @Override
    public String toString() {
        return String.format("Farm{name='%s', zones=%d}", name, zones.size());
    }
}
