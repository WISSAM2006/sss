package farming.animals;

import farming.enums.HealthStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstract base class for all animals monitored in livestock zones.
 * Ruminants and Poultry extend this class.
 */
public abstract class Animal {
    private final int id;
    private final String species;
    private int age;
    private double weight;
    private HealthStatus healthStatus;
    private final List<String> healthLog;   // chronological health event log

    protected Animal(int id, String species, int age, double weight, HealthStatus healthStatus) {
        if (id <= 0)
            throw new IllegalArgumentException("Animal ID must be positive.");
        if (species == null || species.isBlank())
            throw new IllegalArgumentException("Species cannot be empty.");
        if (age < 0)
            throw new IllegalArgumentException("Age cannot be negative.");
        if (weight <= 0)
            throw new IllegalArgumentException("Weight must be positive.");
        if (healthStatus == null)
            throw new IllegalArgumentException("HealthStatus cannot be null.");

        this.id = id;
        this.species = species;
        this.age = age;
        this.weight = weight;
        this.healthStatus = healthStatus;
        this.healthLog = new ArrayList<>();
        logHealthEvent("Animal registered. Initial status: " + healthStatus);
    }

    public int getId() { return id; }
    public String getSpecies() { return species; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }
    public HealthStatus getHealthStatus() { return healthStatus; }

    public void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative.");
        this.age = age;
    }

    public void setWeight(double weight) {
        if (weight <= 0) throw new IllegalArgumentException("Weight must be positive.");
        double old = this.weight;
        this.weight = weight;
        logHealthEvent(String.format("Weight updated: %.2f kg → %.2f kg", old, weight));
    }

    public void updateHealthStatus(HealthStatus status) {
        if (status == null) throw new IllegalArgumentException("HealthStatus cannot be null.");
        HealthStatus old = this.healthStatus;
        this.healthStatus = status;
        logHealthEvent("Health status changed: " + old + " → " + status);
    }

    public void logHealthEvent(String event) {
        if (event == null || event.isBlank())
            throw new IllegalArgumentException("Health event description cannot be empty.");
        String entry = "[" + java.time.LocalDateTime.now() + "] " + event;
        healthLog.add(entry);
    }

    public List<String> getHealthLog() {
        return Collections.unmodifiableList(healthLog);
    }

    @Override
    public String toString() {
        return String.format("%s{id=%d, species='%s', age=%d, weight=%.2f kg, health=%s}",
                getClass().getSimpleName(), id, species, age, weight, healthStatus);
    }
}
