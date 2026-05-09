package farming.animals;

import farming.enums.HealthStatus;

/**
 * Represents poultry animals (chickens, turkeys) in a livestock zone.
 */
public class Poultry extends Animal {

    public Poultry(int id, String species, int age, double weight, HealthStatus healthStatus) {
        super(id, species, age, weight, healthStatus);
    }

    /**
     * Returns the daily egg count.
     * In a real system this would come from production records.
     */
    public int getEggCount() {
        return getHealthStatus() == HealthStatus.HEALTHY ? 1 : 0;
    }
}
