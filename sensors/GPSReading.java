package farming.sensors;

/**
 * A sensor reading carrying GPS coordinates (latitude, longitude).
 * Used exclusively by GPSCollarSensor.
 */
public class GPSReading extends SensorReading {
    private final double latitude;
    private final double longitude;

    public GPSReading(Sensor sensor, double latitude, double longitude) {
        super(sensor);
        if (latitude < -90 || latitude > 90)
            throw new IllegalArgumentException("Latitude must be between -90 and 90.");
        if (longitude < -180 || longitude > 180)
            throw new IllegalArgumentException("Longitude must be between -180 and 180.");
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }

    @Override
    public String toString() {
        return String.format("GPSReading[sensor=%s, lat=%.6f, lon=%.6f, time=%s]",
                getSensor().getCode(), latitude, longitude, getTimestamp());
    }
}
