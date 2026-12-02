import java.time.LocalDate;

/**
 * Main class: starts the Seed Inventory Quality Tracker.
 */
public class Main {
    public static void main(String[] args) {
        SeedInventory inventory = new SeedInventory();

        // Create three sample seed batches.
        SeedBatch wheat = new SeedBatch("Wheat", "B101", LocalDate.now(), 150);
        SeedBatch rice = new SeedBatch("Rice", "B102", LocalDate.now(), 130);
        SeedBatch maize = new SeedBatch("Maize", "B103", LocalDate.now(), 40);

        // Add batches to inventory.
        inventory.addBatch(wheat);
        inventory.addBatch(rice);
        inventory.addBatch(maize);

        // Demonstrate incoming and outgoing stock.
        inventory.addIncomingStock("B101", 20);
        inventory.removeOutgoingStock("B102", 10); // Demonstrate outgoing stock.

        // Record quality inspection results.
        inventory.inspectBatch("B101", 95);
        inventory.inspectBatch("B102", 75);
        inventory.inspectBatch("B103", 60);

        // Display stock and generate the report.
        inventory.displayBatches();
        inventory.displayVarietyStock();
        SeedReport.generateReport(inventory);
    }
}
