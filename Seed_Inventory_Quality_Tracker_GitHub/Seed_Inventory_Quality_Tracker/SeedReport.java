import java.io.FileWriter;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Generates and saves inventory and quality reports.
 */
public class SeedReport {
    private static final int LOW_STOCK_LIMIT = 50;

    public static void generateReport(SeedInventory inventory) {
        List<SeedBatch> batches = inventory.getBatches();

        System.out.println("\n=============== INVENTORY REPORT ===============");
        inventory.displayBatches();

        System.out.println("LOW-STOCK BATCHES (quantity below " + LOW_STOCK_LIMIT + "):");
        List<SeedBatch> lowStock = batches.stream()
                .filter(batch -> batch.getQuantity() < LOW_STOCK_LIMIT)
                .collect(Collectors.toList());

        if (lowStock.isEmpty()) {
            System.out.println("No low-stock batches found.");
        } else {
            lowStock.forEach(batch ->
                    System.out.println(batch.getVariety() + " (" + batch.getBatchNo()
                            + ") : " + batch.getQuantity()));
        }

        System.out.println("\nQUALITY RANKING (highest germination first):");
        batches.stream()
                .filter(SeedBatch::isInspected)
                .sorted(Comparator.comparingDouble(SeedBatch::getGermination).reversed())
                .forEach(batch -> System.out.println(batch.getBatchNo() + " - "
                        + batch.getVariety() + " - "
                        + String.format("%.1f%%", batch.getGermination())
                        + " - " + batch.getQuality()));

        saveReport(inventory, lowStock);
    }

    private static void saveReport(SeedInventory inventory, List<SeedBatch> lowStock) {
        try (FileWriter writer = new FileWriter("SeedReport.txt")) {
            writer.write("SEED INVENTORY QUALITY REPORT\n");
            writer.write("Generated on: " + java.time.LocalDate.now() + "\n\n");
            writer.write("ALL SEED BATCHES\n");
            writer.write("Batch No. | Variety | Purchase Date | Quantity | Germination | Quality\n");

            for (SeedBatch batch : inventory.getBatches()) {
                writer.write(batch.getBatchNo() + " | "
                        + batch.getVariety() + " | "
                        + batch.getPurchaseDate() + " | "
                        + batch.getQuantity() + " | "
                        + (batch.isInspected()
                            ? String.format("%.1f%%", batch.getGermination()) : "Not tested")
                        + " | " + batch.getQuality() + "\n");
            }

            writer.write("\nLOW-STOCK BATCHES (below " + LOW_STOCK_LIMIT + ")\n");
            if (lowStock.isEmpty()) {
                writer.write("No low-stock batches found.\n");
            } else {
                for (SeedBatch batch : lowStock) {
                    writer.write(batch.getBatchNo() + " - " + batch.getVariety()
                            + " : " + batch.getQuantity() + "\n");
                }
            }

            writer.write("\nQUALITY RANKING\n");
            inventory.getBatches().stream()
                    .filter(SeedBatch::isInspected)
                    .sorted(Comparator.comparingDouble(SeedBatch::getGermination).reversed())
                    .forEach(batch -> {
                        try {
                            writer.write(batch.getBatchNo() + " - " + batch.getVariety()
                                    + " - " + batch.getGermination() + "% - "
                                    + batch.getQuality() + "\n");
                        } catch (IOException e) {
                            throw new ReportWriteException(e);
                        }
                    });

            System.out.println("\nReport saved successfully as SeedReport.txt");
        } catch (IOException | ReportWriteException e) {
            System.out.println("Could not save report: " + e.getMessage());
        }
    }

    private static class ReportWriteException extends RuntimeException {
        ReportWriteException(IOException cause) {
            super(cause);
        }
    }
}
