package farming.sensors;

import java.time.LocalDateTime;

/**
 * Abstract base class for all sensor readings.
 */
public abstract class SensorReading {
    private final LocalDateTime timestamp;
    private final Sensor sensor;

    protected SensorReading(Sensor sensor) {
        if (sensor == null)
            throw new IllegalArgumentException("Sensor cannot be null for a reading.");
        this.sensor = sensor;
        this.timestamp = LocalDateTime.now();
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public Sensor getSensor() { return sensor; }

    @Override
    public String toString() {
        return String.format("Reading[sensor=%s, time=%s]", sensor.getCode(), timestamp);
    }
}
