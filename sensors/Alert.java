package farming.sensors;

import farming.enums.AlertSeverity;
import farming.enums.AlertStatus;
import java.time.LocalDateTime;

/**
 * Represents a system alert triggered when a sensor reading exceeds its threshold.
 */
public class Alert {
    private final AlertSeverity severity;
    private AlertStatus status;
    private final SensorReading reading;
    private final LocalDateTime timestamp;

    public Alert(AlertSeverity severity, SensorReading reading) {
        if (severity == null)
            throw new IllegalArgumentException("Severity cannot be null.");
        if (reading == null)
            throw new IllegalArgumentException("Reading cannot be null.");
        this.severity = severity;
        this.reading = reading;
        this.status = AlertStatus.NEW;
        this.timestamp = LocalDateTime.now();
    }

    /** Acknowledges the alert (farm manager has seen it). */
    public void acknowledge() {
        if (status == AlertStatus.DISMISSED)
            throw new IllegalStateException("Cannot acknowledge a dismissed alert.");
        this.status = AlertStatus.ACKNOWLEDGED;
    }

    /** Dismisses the alert (no action required). */
    public void dismiss() {
        if (status == AlertStatus.DISMISSED)
            throw new IllegalStateException("Alert is already dismissed.");
        this.status = AlertStatus.DISMISSED;
    }

    public AlertSeverity getSeverity() { return severity; }
    public AlertStatus getStatus() { return status; }
    public SensorReading getReading() { return reading; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("Alert[%s | %s | sensor=%s | time=%s]",
                severity, status, reading.getSensor().getCode(), timestamp);
    }
}
