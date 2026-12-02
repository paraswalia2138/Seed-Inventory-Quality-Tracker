import java.time.LocalDate;

/**
 * Represents one batch of seeds in the inventory.
 */
public class SeedBatch {
    private final String variety;
    private final String batchNo;
    private final LocalDate purchaseDate;
    private int quantity;
    private double germination;
    private LocalDate inspectionDate;
    private boolean inspected;

    public SeedBatch(String variety, String batchNo, LocalDate purchaseDate, int quantity) {
        if (variety == null || variety.trim().isEmpty()) {
            throw new IllegalArgumentException("Seed variety cannot be empty.");
        }
        if (batchNo == null || batchNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Batch number cannot be empty.");
        }
        if (purchaseDate == null) {
            throw new IllegalArgumentException("Purchase date is required.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }

        this.variety = variety;
        this.batchNo = batchNo;
        this.purchaseDate = purchaseDate;
        this.quantity = quantity;
        this.germination = 0.0;
        this.inspected = false;
    }

    public String getVariety() {
        return variety;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getGermination() {
        return germination;
    }

    public LocalDate getInspectionDate() {
        return inspectionDate;
    }

    public boolean isInspected() {
        return inspected;
    }

    public void addStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Incoming quantity must be greater than zero.");
        }
        quantity += amount;
    }

    public void removeStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Outgoing quantity must be greater than zero.");
        }
        if (amount > quantity) {
            throw new IllegalArgumentException("Not enough stock available.");
        }
        quantity -= amount;
    }

    public void inspect(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Germination must be between 0 and 100.");
        }
        germination = percentage;
        inspectionDate = LocalDate.now();
        inspected = true;
    }

    public String getQuality() {
        if (!inspected) {
            return "Not Inspected";
        }
        return germination >= 80 ? "Good" : "Needs Review";
    }

    @Override
    public String toString() {
        String germinationText = inspected ? String.format("%.1f%%", germination) : "Not tested";
        return String.format("%-10s %-12s %-12s %-10d %-14s %-15s",
                batchNo, variety, purchaseDate, quantity, germinationText, getQuality());
    }
}
