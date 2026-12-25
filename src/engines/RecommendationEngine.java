package engines;

import data.HardwareDatabase;
import models.Laptop;

/**
 * Calculates domain-specific scores (0-100) and provides
 * intelligent laptop recommendations based on use-case factors.
 */
public class RecommendationEngine {

    private final HardwareDatabase hardwareDb;

    public RecommendationEngine() {
        this.hardwareDb = new HardwareDatabase();
    }

    public RecommendationEngine(HardwareDatabase hardwareDb) {
        this.hardwareDb = hardwareDb;
    }

    // Normalization Helpers (all mapped to 0-100)
    public double normalizeRam(int ram) {
        if (ram <= 4) return 30.0;
        if (ram <= 8) return 55.0;
        if (ram <= 16) return 80.0;
        if (ram <= 32) return 95.0;
        return 100.0;
    }

    public double normalizeStorage(int storageGb) {
        if (storageGb <= 128) return 30.0;
        if (storageGb <= 256) return 50.0;
        if (storageGb <= 512) return 75.0;
        if (storageGb <= 1024) return 90.0;
        return 100.0;
    }

    public double normalizeBattery(double hours) {
        double score = (hours / 15.0) * 100.0;
        return Math.min(100.0, Math.max(10.0, score));
    }

    public double normalizeWeight(double weightKg) {
        // Lower weight is better for mobility
        if (weightKg <= 1.0) return 100.0;
        double score = 100.0 - ((weightKg - 1.0) * 35.0);
        return Math.min(100.0, Math.max(10.0, score));
    }

    public double normalizeAffordability(double price) {
        // Lower price yields higher budget/student score
        // Calibrated for Indian Rupee market: ₹30,000 = 100, ₹2,50,000 = 10
        if (price <= 30000.0) return 100.0;
        double score = 100.0 - (((price - 30000.0) / 220000.0) * 90.0);
        return Math.min(100.0, Math.max(10.0, score));
    }

    public double normalizeScreenSize(double screenSize) {
        // Smaller screen yields higher mobility/portability score
        if (screenSize <= 14.0) return 100.0;
        if (screenSize >= 18.0) return 40.0;
        double score = 100.0 - (((screenSize - 14.0) / 4.0) * 60.0);
        return Math.min(100.0, Math.max(40.0, score));
    }

    /**
     * Programming Score:
     * Factors: Processor (35%), RAM (35%), Storage (15%), Battery (15%)
     */
    public double calculateProgrammingScore(Laptop laptop) {
        double cpuScore = hardwareDb.getProcessorScore(laptop.getProcessor());
        double ramScore = normalizeRam(laptop.getRam());
        double storageScore = normalizeStorage(laptop.getStorage());
        double batteryScore = normalizeBattery(laptop.getBatteryBackup());

        return (0.35 * cpuScore) + (0.35 * ramScore) + (0.15 * storageScore) + (0.15 * batteryScore);
    }

    /**
     * Gaming Score:
     * Factors: GPU (55%), Processor (25%), RAM (20%)
     */
    public double calculateGamingScore(Laptop laptop) {
        double gpuScore = hardwareDb.getGpuScore(laptop.getGpu());
        double cpuScore = hardwareDb.getProcessorScore(laptop.getProcessor());
        double ramScore = normalizeRam(laptop.getRam());

        return (0.55 * gpuScore) + (0.25 * cpuScore) + (0.20 * ramScore);
    }

    /**
     * Video Editing Score:
     * Factors: GPU (35%), Processor (30%), RAM (20%), Storage (15%)
     */
    public double calculateEditingScore(Laptop laptop) {
        double gpuScore = hardwareDb.getGpuScore(laptop.getGpu());
        double cpuScore = hardwareDb.getProcessorScore(laptop.getProcessor());
        double ramScore = normalizeRam(laptop.getRam());
        double storageScore = normalizeStorage(laptop.getStorage());

        return (0.35 * gpuScore) + (0.30 * cpuScore) + (0.20 * ramScore) + (0.15 * storageScore);
    }

    /**
     * Student Score:
     * Factors: Price (Affordability: 40%), Battery (35%), Weight (25%)
     */
    public double calculateStudentScore(Laptop laptop) {
        double priceScore = normalizeAffordability(laptop.getPrice());
        double batteryScore = normalizeBattery(laptop.getBatteryBackup());
        double weightScore = normalizeWeight(laptop.getWeight());

        return (0.40 * priceScore) + (0.35 * batteryScore) + (0.25 * weightScore);
    }

    /**
     * Office Work Score:
     * Factors: Battery (40%), Weight (35%), RAM (25%)
     */
    public double calculateOfficeScore(Laptop laptop) {
        double batteryScore = normalizeBattery(laptop.getBatteryBackup());
        double weightScore = normalizeWeight(laptop.getWeight());
        double ramScore = normalizeRam(laptop.getRam());

        return (0.40 * batteryScore) + (0.35 * weightScore) + (0.25 * ramScore);
    }

    /**
     * Portability Score:
     * Factors: Weight (50%), Battery (35%), Screen Size (15%)
     */
    public double calculatePortabilityScore(Laptop laptop) {
        double weightScore = normalizeWeight(laptop.getWeight());
        double batteryScore = normalizeBattery(laptop.getBatteryBackup());
        double screenScore = normalizeScreenSize(laptop.getScreenSize());

        return (0.50 * weightScore) + (0.35 * batteryScore) + (0.15 * screenScore);
    }

    /**
     * Overall Score:
     * Balanced aggregate across all computing dimensions.
     */
    public double calculateOverallScore(Laptop laptop) {
        double cpuScore = hardwareDb.getProcessorScore(laptop.getProcessor());
        double gpuScore = hardwareDb.getGpuScore(laptop.getGpu());
        double ramScore = normalizeRam(laptop.getRam());
        double storageScore = normalizeStorage(laptop.getStorage());
        double batteryScore = normalizeBattery(laptop.getBatteryBackup());
        double weightScore = normalizeWeight(laptop.getWeight());
        double priceScore = normalizeAffordability(laptop.getPrice());

        return (0.22 * cpuScore) +
               (0.20 * gpuScore) +
               (0.16 * ramScore) +
               (0.12 * storageScore) +
               (0.12 * batteryScore) +
               (0.10 * weightScore) +
               (0.08 * priceScore);
    }

    /**
     * Returns the winner ("Laptop A Wins", "Laptop B Wins", or "Tie") for a category.
     */
    public String determineCategoryWinner(double scoreA, double scoreB) {
        if (Math.abs(scoreA - scoreB) < 0.1) {
            return "Tie";
        }
        return scoreA > scoreB ? "Laptop A Wins" : "Laptop B Wins";
    }

    public String formatCategoryRecommendation(String category, double scoreA, double scoreB, Laptop a, Laptop b) {
        String winner = determineCategoryWinner(scoreA, scoreB);
        if ("Laptop A Wins".equals(winner)) {
            return String.format("%s: Laptop A (%s) [Score: %.1f vs %.1f]", category, a.getName(), scoreA, scoreB);
        } else if ("Laptop B Wins".equals(winner)) {
            return String.format("%s: Laptop B (%s) [Score: %.1f vs %.1f]", category, b.getName(), scoreB, scoreA);
        } else {
            return String.format("%s: Tie [Score: %.1f]", category, scoreA);
        }
    }

    /**
     * Generates a comprehensive best-use-case recommendation summary.
     */
    public String recommendBestUseCase(Laptop a, Laptop b) {
        StringBuilder sb = new StringBuilder();

        double progA = calculateProgrammingScore(a);
        double progB = calculateProgrammingScore(b);
        sb.append("• ").append(formatCategoryRecommendation("Best For Programming", progA, progB, a, b)).append("\n");

        double gameA = calculateGamingScore(a);
        double gameB = calculateGamingScore(b);
        sb.append("• ").append(formatCategoryRecommendation("Best For Gaming", gameA, gameB, a, b)).append("\n");

        double editA = calculateEditingScore(a);
        double editB = calculateEditingScore(b);
        sb.append("• ").append(formatCategoryRecommendation("Best For Editing", editA, editB, a, b)).append("\n");

        double studA = calculateStudentScore(a);
        double studB = calculateStudentScore(b);
        sb.append("• ").append(formatCategoryRecommendation("Best For Students", studA, studB, a, b)).append("\n");

        double offA = calculateOfficeScore(a);
        double offB = calculateOfficeScore(b);
        sb.append("• ").append(formatCategoryRecommendation("Best For Office Work", offA, offB, a, b)).append("\n");

        double portA = calculatePortabilityScore(a);
        double portB = calculatePortabilityScore(b);
        sb.append("• ").append(formatCategoryRecommendation("Best For Portability", portA, portB, a, b)).append("\n");

        double ovrA = calculateOverallScore(a);
        double ovrB = calculateOverallScore(b);
        String overallWinner = determineCategoryWinner(ovrA, ovrB);
        String winnerDisplay;
        if ("Laptop A Wins".equals(overallWinner)) {
            winnerDisplay = "Laptop A (" + a.getName() + ") [Overall Score: " + String.format("%.1f", ovrA) + " vs " + String.format("%.1f", ovrB) + "]";
        } else if ("Laptop B Wins".equals(overallWinner)) {
            winnerDisplay = "Laptop B (" + b.getName() + ") [Overall Score: " + String.format("%.1f", ovrB) + " vs " + String.format("%.1f", ovrA) + "]";
        } else {
            winnerDisplay = "Tie - Both laptops are equally recommended. [Overall Score: " + String.format("%.1f", ovrA) + "]";
        }
        sb.append("\n★ Overall Winner: ").append(winnerDisplay);

        return sb.toString();
    }

    public HardwareDatabase getHardwareDb() {
        return hardwareDb;
    }
}
