package farming.sensors;

import farming.enums.SensorStatus;
import farming.enums.AlertSeverity;
import farming.exceptions.SensorException;
import farming.interfaces.Activatable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * Abstract base class for all sensors in the Smart Farming system.
 *
 * Template method pattern: sendReading() validates sensor state,
 * then delegates to doSendReading() implemented by each concrete subclass.
 */
public abstract class Sensor implements Activatable {
    private final String code;
    private SensorStatus status;
    private double minThreshold;
    private double maxThreshold;

    // Alert history stored per sensor (LinkedList for efficient head/tail operations)
    private final LinkedList<Alert> alertHistory;

    protected Sensor(String code, double minThreshold, double maxThreshold) {
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("Sensor code cannot be empty.");
        if (minThreshold >= maxThreshold)
            throw new IllegalArgumentException("minThreshold must be less than maxThreshold.");
        this.code = code;
        this.status = SensorStatus.ACTIVE;
        this.minThreshold = minThreshold;
        this.maxThreshold = maxThreshold;
        this.alertHistory = new LinkedList<>();
    }

    // ── Activatable ─────────────────────────────────────────────────────────

    @Override
    public void activate() throws SensorException {
        if (status == SensorStatus.ACTIVE)
            throw new SensorException("Sensor '" + code + "' is already active.");
        this.status = SensorStatus.ACTIVE;
    }

    @Override
    public void suspend() throws SensorException {
        if (status == SensorStatus.SUSPENDED)
            throw new SensorException("Sensor '" + code + "' is already suspended.");
        this.status = SensorStatus.SUSPENDED;
    }

    public void markFaulty() {
        this.status = SensorStatus.FAULTY;
    }

    // ── Template method ──────────────────────────────────────────────────────

    /**
     * Sends a reading from the sensor.
     * Validates sensor state, delegates measurement to subclass,
     * then auto-generates an alert if the value is out of range.
     *
     * @return the sensor reading
     * @throws SensorException if the sensor is not active
     */
    public SensorReading sendReading() throws SensorException {
        checkActive();
        SensorReading reading = doSendReading();
        // Auto-generate alert for numerical readings outside threshold
        if (reading instanceof NumericalReading) {
            double val = ((NumericalReading) reading).getValue();
            if (!isWithinThreshold(val)) {
                AlertSeverity sev = (val < minThreshold * 0.8 || val > maxThreshold * 1.2)
                        ? AlertSeverity.CRITICAL : AlertSeverity.WARNING;
                alertHistory.addFirst(new Alert(sev, reading)); // most recent first
            }
        }
        return reading;
    }

    /**
     * Subclasses implement this to produce the actual measurement.
     */
    protected abstract SensorReading doSendReading();

    // ── Threshold ────────────────────────────────────────────────────────────

    public boolean isWithinThreshold(double value) {
        return value >= minThreshold && value <= maxThreshold;
    }

    // ── Alert access ─────────────────────────────────────────────────────────

    public List<Alert> getAlertHistory() {
        return Collections.unmodifiableList(alertHistory);
    }

    /** Returns only NEW alerts. */
    public List<Alert> getActiveAlerts() {
        List<Alert> active = new ArrayList<>();
        for (Alert a : alertHistory) {
            if (a.getStatus() == farming.enums.AlertStatus.NEW) active.add(a);
        }
        return active;
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    protected void checkActive() throws SensorException {
        if (status != SensorStatus.ACTIVE)
            throw new SensorException(
                "Sensor '" + code + "' cannot send readings — status: " + status);
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public String getCode() { return code; }
    public SensorStatus getStatus() { return status; }
    public double getMinThreshold() { return minThreshold; }
    public double getMaxThreshold() { return maxThreshold; }

    public void setMinThreshold(double minThreshold) {
        if (minThreshold >= maxThreshold)
            throw new IllegalArgumentException("minThreshold must be < maxThreshold.");
        this.minThreshold = minThreshold;
    }

    public void setMaxThreshold(double maxThreshold) {
        if (maxThreshold <= minThreshold)
            throw new IllegalArgumentException("maxThreshold must be > minThreshold.");
        this.maxThreshold = maxThreshold;
    }

    @Override
    public String toString() {
        return String.format("%s{code='%s', status=%s, threshold=[%.2f, %.2f]}",
                getClass().getSimpleName(), code, status, minThreshold, maxThreshold);
    }
}
