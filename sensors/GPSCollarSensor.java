package farming.sensors;

import farming.animals.Animal;
import farming.enums.AlertSeverity;
import farming.exceptions.SensorException;

/**
 * GPS collar sensor attached to a ruminant animal.
 * Sends geographical position as (latitude, longitude) coordinates.
 * Triggers an alert when the animal strays outside the zone boundary.
 */
public class GPSCollarSensor extends Sensor {
    private Animal animal;
    // Zone boundary rectangle (simplified)
    private final double zoneLat;
    private final double zoneLon;
    private final double radiusKm;

    // Simulated current position
    private double currentLat;
    private double currentLon;

    public GPSCollarSensor(String code, Animal animal,
                           double zoneLat, double zoneLon, double radiusKm) {
        // minThreshold / maxThreshold not meaningful for GPS; use 0/1 as placeholders
        super(code, 0, 1);
        if (animal == null)
            throw new IllegalArgumentException("Animal cannot be null for GPSCollarSensor.");
        if (radiusKm <= 0)
            throw new IllegalArgumentException("Zone radius must be positive.");
        this.animal = animal;
        this.zoneLat = zoneLat;
        this.zoneLon = zoneLon;
        this.radiusKm = radiusKm;
        this.currentLat = zoneLat;
        this.currentLon = zoneLon;
    }

    public Animal getAnimal() { return animal; }

    /** Updates the simulated current position. */
    public void updatePosition(double lat, double lon) {
        this.currentLat = lat;
        this.currentLon = lon;
    }

    @Override
    protected GPSReading doSendReading() {
        return new GPSReading(this, currentLat, currentLon);
    }

    @Override
    public GPSReading sendReading() throws SensorException {
        checkActive();
        return (GPSReading) doSendReading();
    }

    /**
     * Returns true if the animal's last known position is outside the zone boundary.
     */
    public boolean isOutsideZone() {
        return distanceKm(currentLat, currentLon, zoneLat, zoneLon) > radiusKm;
    }

    /**
     * Generates a CRITICAL alert if the animal is outside the zone.
     * @return the generated Alert, or null if the animal is within the zone.
     */
    public Alert triggerAlert() throws SensorException {
        checkActive();
        if (!isOutsideZone()) return null;
        GPSReading reading = doSendReading();
        Alert alert = new Alert(AlertSeverity.CRITICAL, reading);
        return alert;
    }

    /** Haversine distance in km between two lat/lon points. */
    private static double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                 * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}
