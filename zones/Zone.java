package farming.zones;

import farming.enums.ZoneStatus;
import farming.exceptions.ZoneException;
import farming.exceptions.DuplicateEntityException;
import farming.exceptions.EntityNotFoundException;
import farming.interfaces.Activatable;
import farming.sensors.Sensor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstract base class for all farm zones.
 * A zone has a unique code, a name, a status, and a list of sensors.
 * Suspending a zone automatically suspends all its sensors.
 */
public abstract class Zone implements Activatable {
    private final String code;
    private final String name;
    private ZoneStatus status;
    private final List<Sensor> sensors;   // ArrayList for O(1) indexed access

    protected Zone(String code, String name) {
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("Zone code cannot be empty.");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Zone name cannot be empty.");
        this.code = code;
        this.name = name;
        this.status = ZoneStatus.ACTIVE;
        this.sensors = new ArrayList<>();
    }

    // ── Activatable ─────────────────────────────────────────────────────────

    @Override
    public void activate() throws ZoneException {
        if (status == ZoneStatus.ACTIVE)
            throw new ZoneException("Zone '" + code + "' is already active.");
        this.status = ZoneStatus.ACTIVE;
        // Reactivate all suspended sensors
        for (Sensor s : sensors) {
            try { s.activate(); } catch (Exception ignored) {}
        }
    }

    @Override
    public void suspend() throws ZoneException {
        if (status == ZoneStatus.SUSPENDED)
            throw new ZoneException("Zone '" + code + "' is already suspended.");
        this.status = ZoneStatus.SUSPENDED;
        // Cascade suspension to all sensors
        for (Sensor s : sensors) {
            try { s.suspend(); } catch (Exception ignored) {}
        }
    }

    // ── Sensor management ───────────────────────────────────────────────────

    public void addSensor(Sensor s) throws DuplicateEntityException {
        if (s == null)
            throw new IllegalArgumentException("Sensor cannot be null.");
        for (Sensor existing : sensors) {
            if (existing.getCode().equals(s.getCode()))
                throw new DuplicateEntityException("Sensor", s.getCode());
        }
        sensors.add(s);
    }

    public void removeSensor(String code) throws EntityNotFoundException {
        Sensor toRemove = findSensor(code);
        sensors.remove(toRemove);
    }

    public Sensor findSensor(String code) throws EntityNotFoundException {
        for (Sensor s : sensors)
            if (s.getCode().equals(code)) return s;
        throw new EntityNotFoundException("Sensor", code);
    }

    public List<Sensor> getSensors() { return Collections.unmodifiableList(sensors); }

    // ── Getters ─────────────────────────────────────────────────────────────

    public String getCode() { return code; }
    public String getName() { return name; }
    public ZoneStatus getStatus() { return status; }
    public boolean isActive() { return status == ZoneStatus.ACTIVE; }

    @Override
    public String toString() {
        return String.format("%s{code='%s', name='%s', status=%s, sensors=%d}",
                getClass().getSimpleName(), code, name, status, sensors.size());
    }
}
