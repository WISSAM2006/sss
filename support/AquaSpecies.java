package farming.support;

/**
 * Represents an aquaculture species (fish, shrimp, etc.) held in an AquacultureZone.
 */
public class AquaSpecies {
    private final String name;
    private int count;

    public AquaSpecies(String name, int count) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Species name cannot be empty.");
        if (count < 0)
            throw new IllegalArgumentException("Count cannot be negative.");
        this.name = name;
        this.count = count;
    }

    public String getName() { return name; }
    public int getCount() { return count; }

    public void setCount(int count) {
        if (count < 0)
            throw new IllegalArgumentException("Count cannot be negative.");
        this.count = count;
    }

    public void incrementCount(int amount) {
        if (amount < 0)
            throw new IllegalArgumentException("Amount cannot be negative.");
        this.count += amount;
    }

    public void decrementCount(int amount) {
        if (amount < 0 || amount > this.count)
            throw new IllegalArgumentException("Invalid decrement amount.");
        this.count -= amount;
    }

    @Override
    public String toString() {
        return String.format("AquaSpecies{name='%s', count=%d}", name, count);
    }
}
