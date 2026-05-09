package farming.zones;

import farming.exceptions.DuplicateEntityException;
import farming.exceptions.EntityNotFoundException;
import farming.interfaces.Reportable;
import farming.support.Crop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A zone dedicated to crop cultivation.
 * Hosts crop fields and is equipped with environmental and soil sensors.
 */
public class CropZone extends Zone implements Reportable {
    private final List<Crop> crops;   // ArrayList for indexed access

    public CropZone(String code, String name) {
        super(code, name);
        this.crops = new ArrayList<>();
    }

    // ── Crop management ──────────────────────────────────────────────────────

    public void addCrop(Crop c) throws DuplicateEntityException {
        if (c == null)
            throw new IllegalArgumentException("Crop cannot be null.");
        for (Crop existing : crops)
            if (existing.getId() == c.getId())
                throw new DuplicateEntityException("Crop", String.valueOf(c.getId()));
        crops.add(c);
    }

    public void removeCrop(Crop c) throws EntityNotFoundException {
        if (!crops.remove(c))
            throw new EntityNotFoundException("Crop", String.valueOf(c.getId()));
    }

    public Crop findCropById(int id) throws EntityNotFoundException {
        for (Crop c : crops)
            if (c.getId() == id) return c;
        throw new EntityNotFoundException("Crop", String.valueOf(id));
    }

    public List<Crop> getCrops() { return Collections.unmodifiableList(crops); }

    /** Returns crops that are ready to harvest. */
    public List<Crop> getHarvestReadyCrops() {
        List<Crop> ready = new ArrayList<>();
        for (Crop c : crops)
            if (c.isHarvestReady()) ready.add(c);
        return ready;
    }

    // ── Reportable ───────────────────────────────────────────────────────────

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Crop Zone Status Report ===\n");
        sb.append("Zone : ").append(getCode()).append(" — ").append(getName()).append("\n");
        sb.append("Status: ").append(getStatus()).append("\n");
        sb.append("Crops (").append(crops.size()).append("):\n");
        for (Crop c : crops) {
            sb.append("  ").append(c).append("\n");
            sb.append("    Harvest ready: ").append(c.isHarvestReady()).append("\n");
        }
        sb.append("Sensors (").append(getSensors().size()).append("):\n");
        for (var s : getSensors())
            sb.append("  ").append(s).append("\n");
        return sb.toString();
    }
}
