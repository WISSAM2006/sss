package farming.zones;

import farming.exceptions.DuplicateEntityException;
import farming.exceptions.EntityNotFoundException;
import farming.interfaces.Reportable;
import farming.support.AquaSpecies;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A zone dedicated to aquaculture.
 * Contains a tank monitored by water sensors and holds aquatic species.
 */
public class AquacultureZone extends Zone implements Reportable {
    private final List<AquaSpecies> species;
    private double tankCapacity;   // in litres

    public AquacultureZone(String code, String name, double tankCapacity) {
        super(code, name);
        if (tankCapacity <= 0)
            throw new IllegalArgumentException("Tank capacity must be positive.");
        this.tankCapacity = tankCapacity;
        this.species = new ArrayList<>();
    }

    public double getTankCapacity() { return tankCapacity; }

    public void setTankCapacity(double tankCapacity) {
        if (tankCapacity <= 0)
            throw new IllegalArgumentException("Tank capacity must be positive.");
        this.tankCapacity = tankCapacity;
    }

    // ── Species management ───────────────────────────────────────────────────

    public void addSpecies(AquaSpecies s) throws DuplicateEntityException {
        if (s == null) throw new IllegalArgumentException("AquaSpecies cannot be null.");
        for (AquaSpecies existing : species)
            if (existing.getName().equalsIgnoreCase(s.getName()))
                throw new DuplicateEntityException("AquaSpecies", s.getName());
        species.add(s);
    }

    public AquaSpecies findSpeciesByName(String name) throws EntityNotFoundException {
        for (AquaSpecies s : species)
            if (s.getName().equalsIgnoreCase(name)) return s;
        throw new EntityNotFoundException("AquaSpecies", name);
    }

    public List<AquaSpecies> getSpecies() { return Collections.unmodifiableList(species); }

    public int totalAnimalCount() {
        return species.stream().mapToInt(AquaSpecies::getCount).sum();
    }

    // ── Reportable ───────────────────────────────────────────────────────────

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Aquaculture Zone Status Report ===\n");
        sb.append("Zone    : ").append(getCode()).append(" — ").append(getName()).append("\n");
        sb.append("Status  : ").append(getStatus()).append("\n");
        sb.append("Capacity: ").append(tankCapacity).append(" L\n");
        sb.append("Species (").append(species.size()).append("), total ").append(totalAnimalCount()).append(" individuals:\n");
        for (AquaSpecies s : species)
            sb.append("  ").append(s).append("\n");
        sb.append("Sensors (").append(getSensors().size()).append("):\n");
        for (var sensor : getSensors())
            sb.append("  ").append(sensor).append("\n");
        return sb.toString();
    }
}
