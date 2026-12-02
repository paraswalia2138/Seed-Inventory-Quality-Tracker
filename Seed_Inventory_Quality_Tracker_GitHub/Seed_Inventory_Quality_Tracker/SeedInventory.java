import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Stores and manages all seed batches.
 */
public class SeedInventory {
    private final ArrayList<SeedBatch> batches;
    private final HashMap<String, Integer> stockByVariety;

    public SeedInventory() {
        batches = new ArrayList<>();
        stockByVariety = new HashMap<>();
    }

    public void addBatch(SeedBatch batch) {
        if (batch == null) {
            throw new IllegalArgumentException("Batch cannot be null.");
        }
        if (findBatch(batch.getBatchNo()) != null) {
            throw new IllegalArgumentException("Batch number already exists: " + batch.getBatchNo());
        }

        batches.add(batch);
        updateVarietyStock(batch.getVariety(), batch.getQuantity());
        System.out.println("Batch added successfully: " + batch.getBatchNo());
    }

    public SeedBatch findBatch(String batchNo) {
        for (SeedBatch batch : batches) {
            if (batch.getBatchNo().equalsIgnoreCase(batchNo)) {
                return batch;
            }
        }
        return null;
    }

    public void addIncomingStock(String batchNo, int quantity) {
        SeedBatch batch = requireBatch(batchNo);
        batch.addStock(quantity);
        updateVarietyStock(batch.getVariety(), quantity);
        System.out.println("Incoming stock updated for " + batchNo + ".");
    }

    public void removeOutgoingStock(String batchNo, int quantity) {
        SeedBatch batch = requireBatch(batchNo);
        batch.removeStock(quantity);
        updateVarietyStock(batch.getVariety(), -quantity);
        System.out.println("Outgoing stock updated for " + batchNo + ".");
    }

    public void inspectBatch(String batchNo, double germination) {
        SeedBatch batch = requireBatch(batchNo);
        batch.inspect(germination);
        System.out.println("Inspection recorded for " + batchNo + ": " + batch.getQuality());
    }

    private SeedBatch requireBatch(String batchNo) {
        SeedBatch batch = findBatch(batchNo);
        if (batch == null) {
            throw new IllegalArgumentException("Batch not found: " + batchNo);
        }
        return batch;
    }

    private void updateVarietyStock(String variety, int change) {
        int newQuantity = stockByVariety.getOrDefault(variety, 0) + change;
        stockByVariety.put(variety, newQuantity);
    }

    public ArrayList<SeedBatch> getBatches() {
        return new ArrayList<>(batches);
    }

    public Map<String, Integer> getStockByVariety() {
        return new HashMap<>(stockByVariety);
    }

    public void displayBatches() {
        System.out.println("\n---------------- SEED INVENTORY ----------------");
        System.out.printf("%-10s %-12s %-12s %-10s %-14s %-15s%n",
                "Batch No.", "Variety", "Purchase", "Quantity", "Germination", "Quality");
        System.out.println("----------------------------------------------------------------------------");
        for (SeedBatch batch : batches) {
            System.out.println(batch);
        }
        System.out.println();
    }

    public void displayVarietyStock() {
        System.out.println("----------- VARIETY-WISE STOCK -----------");
        for (Map.Entry<String, Integer> entry : stockByVariety.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println();
    }
}
