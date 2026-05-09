package farming;

import farming.animals.*;
import farming.core.Farm;
import farming.enums.*;
import farming.exceptions.*;
import farming.records.*;
import farming.sensors.*;
import farming.support.*;
import farming.zones.*;
import java.time.LocalDate;

/**
 * Entry point — demonstrates all major features of the Smart Farming system.
 * Shows: zone management, sensors, animals, alerts, production records,
 *        exceptions, and collections.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("\n══════════ ESI Smart Farming System ══════════\n");

        // ─── 1. Create farm ─────────────────────────────────────────────────
        Farm farm = new Farm("ESI Experimental Farm");

        // ─── 2. Create zones ────────────────────────────────────────────────
        CropZone       cropZone  = new CropZone("CZ-01", "North Wheat Field");
        LivestockZone  liveZone  = new LivestockZone("LZ-01", "West Pasture");
        AquacultureZone aquaZone = new AquacultureZone("AQ-01", "South Fish Tank", 50000);

        try {
            farm.addZone(cropZone);
            farm.addZone(liveZone);
            farm.addZone(aquaZone);

            // Duplicate zone — should throw DuplicateEntityException
            farm.addZone(new CropZone("CZ-01", "Duplicate"));
        } catch (DuplicateEntityException e) {
            System.out.println("[EXPECTED] " + e.getMessage());
        }

        // ─── 3. Add crops ───────────────────────────────────────────────────
        try {
            Crop wheat = new Crop(1, CropFamily.CEREAL,
                    LocalDate.now().minusMonths(2), LocalDate.now().plusMonths(1),
                    6.0, 7.0, 40.0, 70.0);
            wheat.updateGrowthStage(GrowthStage.GROWTH);

            Crop tomato = new Crop(2, CropFamily.VEGETABLE,
                    LocalDate.now().minusWeeks(6), LocalDate.now().plusWeeks(2),
                    5.5, 6.8, 50.0, 80.0);
            tomato.updateGrowthStage(GrowthStage.MATURITY);

            cropZone.addCrop(wheat);
            cropZone.addCrop(tomato);
            System.out.println("[CropZone] Added " + cropZone.getCrops().size() + " crops.");

            // Duplicate crop
            cropZone.addCrop(wheat);
        } catch (DuplicateEntityException e) {
            System.out.println("[EXPECTED] " + e.getMessage());
        }

        // ─── 4. Add sensors to crop zone ────────────────────────────────────
        try {
            EnvironmentalSensor tempSensor = new EnvironmentalSensor("ES-01", "temperature", 10.0, 35.0);
            EnvironmentalSensor humSensor  = new EnvironmentalSensor("ES-02", "humidity",    30.0, 80.0);
            SoilSensor         phSensor   = new SoilSensor("SS-01", "ph",       5.5, 7.5);
            SoilSensor         moistSensor= new SoilSensor("SS-02", "moisture", 30.0, 70.0);

            cropZone.addSensor(tempSensor);
            cropZone.addSensor(humSensor);
            cropZone.addSensor(phSensor);
            cropZone.addSensor(moistSensor);
            System.out.println("[CropZone] Sensors added: " + cropZone.getSensors().size());

            // Send readings and collect alerts
            NumericalReading reading = tempSensor.sendReading();
            System.out.println("[Sensor Reading] " + reading);

        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // ─── 5. Add animals ──────────────────────────────────────────────────
        try {
            Ruminant cow1  = new Ruminant(101, "Holstein Cow", 4, 620.0, HealthStatus.HEALTHY, true);
            Ruminant sheep = new Ruminant(102, "Merino Sheep", 2, 75.0,  HealthStatus.HEALTHY, false);
            Poultry  hen   = new Poultry(201, "Leghorn Hen",  1, 2.1,   HealthStatus.HEALTHY);

            liveZone.addAnimal(cow1);
            liveZone.addAnimal(sheep);
            liveZone.addAnimal(hen);
            System.out.println("[LivestockZone] Animals added: " + liveZone.getAnimals().size());

            // Health update
            cow1.updateHealthStatus(HealthStatus.SICK);
            cow1.logHealthEvent("Veterinarian visit — prescribed antibiotics.");
            System.out.println("[Animal] Health log entries: " + cow1.getHealthLog().size());

            // Feeding programme
            FeedingProgramme fp = new FeedingProgramme("Mixed Hay", 5.0, 3);
            liveZone.setFeedingProg(fp);
            System.out.println("[LivestockZone] " + liveZone.getFeedingProg());

        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // ─── 6. GPS Collar + alert ───────────────────────────────────────────
        try {
            Ruminant trackedCow = (Ruminant) liveZone.findAnimalById(101);
            GPSCollarSensor gps = new GPSCollarSensor("GPS-01", trackedCow,
                    36.7500, 3.0500, 0.5);  // zone centre + 500m radius
            liveZone.addSensor(gps);

            // Simulate cow straying outside zone
            gps.updatePosition(36.7600, 3.0650);  // ~1.4 km away → outside
            System.out.println("[GPS] Outside zone: " + gps.isOutsideZone());
            Alert gpsAlert = gps.triggerAlert();
            if (gpsAlert != null) {
                farm.enqueueAlert(gpsAlert);
                System.out.println("[ALERT TRIGGERED] " + gpsAlert);
            }
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // ─── 7. Biometric sensor ─────────────────────────────────────────────
        try {
            Poultry hen = (Poultry) liveZone.findAnimalById(201);
            BiometricSensor bioSensor = new BiometricSensor("BIO-01", hen, "bodyTemp", 38.0, 42.0);
            liveZone.addSensor(bioSensor);
            NumericalReading bioReading = bioSensor.sendReading();
            System.out.println("[Biometric] " + bioReading);

            // Check if alert was auto-generated
            if (!bioSensor.getAlertHistory().isEmpty()) {
                Alert bioAlert = bioSensor.getAlertHistory().get(0);
                farm.enqueueAlert(bioAlert);
                System.out.println("[AUTO-ALERT] " + bioAlert);
            }
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // ─── 8. Aquaculture zone ─────────────────────────────────────────────
        try {
            aquaZone.addSpecies(new AquaSpecies("Tilapia", 500));
            aquaZone.addSpecies(new AquaSpecies("Shrimp",  1200));
            WaterSensor ws = new WaterSensor("WS-01", "temperature", 20.0, 30.0);
            WaterSensor wo = new WaterSensor("WS-02", "dissolved_o2", 5.0, 12.0);
            aquaZone.addSensor(ws);
            aquaZone.addSensor(wo);
            System.out.println("[AquaZone] Total aquatic individuals: " + aquaZone.totalAnimalCount());
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // ─── 9. Production records ───────────────────────────────────────────
        System.out.println("\n--- Production Records ---");
        farm.addRecord(new CropYieldRecord(LocalDate.now(), cropZone, 4.5));
        farm.addRecord(new MilkRecord(LocalDate.now(), liveZone, 320.5));
        farm.addRecord(new EggRecord(LocalDate.now(), liveZone, 85));
        farm.addRecord(new HarvestRecord(LocalDate.now(), aquaZone, 78.2));

        // ─── 10. Zone suspension cascade ────────────────────────────────────
        System.out.println("\n--- Suspending crop zone ---");
        try {
            cropZone.suspend();
            System.out.println("[Zone] CZ-01 suspended. Sensor statuses:");
            for (var s : cropZone.getSensors())
                System.out.println("  " + s.getCode() + " → " + s.getStatus());

            // Try to read from a suspended sensor
            cropZone.getSensors().get(0).sendReading();
        } catch (SensorException e) {
            System.out.println("[EXPECTED SensorException] " + e.getMessage());
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        // ─── 11. Zone not found ──────────────────────────────────────────────
        System.out.println("\n--- Zone Lookup ---");
        try {
            farm.getZoneByCode("XX-99");
        } catch (EntityNotFoundException e) {
            System.out.println("[EXPECTED] " + e.getMessage());
        }

        // ─── 12. Alert processing ────────────────────────────────────────────
        System.out.println("\n--- Alert Queue (" + farm.pendingAlertCount() + " pending) ---");
        Alert next;
        while ((next = farm.pollNextAlert()) != null) {
            System.out.println("  Processing: " + next);
            next.acknowledge();
            System.out.println("  Status now: " + next.getStatus());
        }

        // ─── 13. Reportable zones ────────────────────────────────────────────
        System.out.println("\n" + cropZone.generateReport());
        System.out.println(liveZone.generateReport());
        System.out.println(aquaZone.generateReport());

        // ─── 14. Farm overview ───────────────────────────────────────────────
        farm.printOverview();
    }
}
