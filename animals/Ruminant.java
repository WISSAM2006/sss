package farming.animals;

import farming.enums.HealthStatus;

/**
 * Represents ruminant animals (cows, sheep, goats) in a livestock zone.
 * May optionally carry a GPS collar.
 */
public class Ruminant extends Animal {
    private boolean hasGPSCollar;

    public Ruminant(int id, String species, int age, double weight,
                    HealthStatus healthStatus, boolean hasGPSCollar) {
        super(id, species, age, weight, healthStatus);
        this.hasGPSCollar = hasGPSCollar;
    }

    public boolean hasGPSCollar() { return hasGPSCollar; }

    public void setHasGPSCollar(boolean hasGPSCollar) {
        this.hasGPSCollar = hasGPSCollar;
        logHealthEvent(hasGPSCollar ? "GPS collar attached." : "GPS collar removed.");
    }

    /**
     * Simulates milk yield retrieval (daily yield in litres).
     * In a real system this would come from production records.
     */
    public double getMilkYield() {
        // Simulated value; real data comes from MilkRecord
        return getHealthStatus() == HealthStatus.HEALTHY ? 25.0 : 0.0;
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") +
               String.format(", hasGPSCollar=%b}", hasGPSCollar);
    }
}
