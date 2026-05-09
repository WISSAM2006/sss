package farming.zones;

import farming.animals.Animal;
import farming.exceptions.AnimalException;
import farming.exceptions.DuplicateEntityException;
import farming.exceptions.EntityNotFoundException;
import farming.interfaces.Reportable;
import farming.support.FeedingProgramme;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A zone dedicated to livestock management.
 * Hosts animals and defines a feeding programme.
 * Animals are monitored by biometric and GPS collar sensors.
 */
public class LivestockZone extends Zone implements Reportable {
    private final List<Animal> animals;   // ArrayList
    private FeedingProgramme feedingProg;

    public LivestockZone(String code, String name) {
        super(code, name);
        this.animals = new ArrayList<>();
    }

    // ── Animal management ────────────────────────────────────────────────────

    public void addAnimal(Animal a) throws DuplicateEntityException {
        if (a == null) throw new IllegalArgumentException("Animal cannot be null.");
        for (Animal existing : animals)
            if (existing.getId() == a.getId())
                throw new DuplicateEntityException("Animal", String.valueOf(a.getId()));
        animals.add(a);
    }

    public void removeAnimal(Animal a) throws EntityNotFoundException {
        if (!animals.remove(a))
            throw new EntityNotFoundException("Animal", String.valueOf(a.getId()));
    }

    public Animal findAnimalById(int id) throws EntityNotFoundException {
        for (Animal a : animals)
            if (a.getId() == id) return a;
        throw new EntityNotFoundException("Animal", String.valueOf(id));
    }

    public List<Animal> getAnimals() { return Collections.unmodifiableList(animals); }

    // ── Feeding programme ────────────────────────────────────────────────────

    public void setFeedingProg(FeedingProgramme fp) {
        this.feedingProg = fp;
    }

    public FeedingProgramme getFeedingProg() throws AnimalException {
        if (feedingProg == null)
            throw new AnimalException("No feeding programme defined for zone '" + getCode() + "'.");
        return feedingProg;
    }

    // ── Reportable ───────────────────────────────────────────────────────────

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Livestock Zone Status Report ===\n");
        sb.append("Zone  : ").append(getCode()).append(" — ").append(getName()).append("\n");
        sb.append("Status: ").append(getStatus()).append("\n");
        sb.append("Animals (").append(animals.size()).append("):\n");
        for (Animal a : animals)
            sb.append("  ").append(a).append("\n");
        sb.append("Feeding Programme: ");
        sb.append(feedingProg != null ? feedingProg : "Not defined").append("\n");
        return sb.toString();
    }
}
