package engines;
import data.HardwareDatabase;
import models.Laptop;
/**
 * Compares individual specifications between two laptops.
 * Returns: "Laptop A Wins", "Laptop B Wins", or "Tie".
 */
public class ComparisonEngine {
    private final HardwareDatabase hardwareDb;
    public static final String WINNER_A = "Laptop A Wins";
    public static final String WINNER_B = "Laptop B Wins";
    public static final String TIE = "Tie";
    public ComparisonEngine() {
        this.hardwareDb = new HardwareDatabase();
    }
    public ComparisonEngine(HardwareDatabase hardwareDb) {
        this.hardwareDb = hardwareDb;
    }
    /**
     * Compares RAM: Higher is better.
     */
    public String compareRAM(Laptop a, Laptop b) {
        if (a.getRam() > b.getRam()) {
            return WINNER_A;
        } else if (b.getRam() > a.getRam()) {
            return WINNER_B;
        }
        return TIE;
    }
    /**
     * Compares Storage: Higher is better.
     */
    public String compareStorage(Laptop a, Laptop b) {
        if (a.getStorage() > b.getStorage()) {
            return WINNER_A;
        } else if (b.getStorage() > a.getStorage()) {
            return WINNER_B;
        }
        return TIE;
    }
    /**
     * Compares Processor: Higher benchmark score from HardwareDatabase is better.
     */
    public String compareProcessor(Laptop a, Laptop b) {
        int scoreA = hardwareDb.getProcessorScore(a.getProcessor());
        int scoreB = hardwareDb.getProcessorScore(b.getProcessor());
        if (scoreA > scoreB) {
            return WINNER_A;
        } else if (scoreB > scoreA) {
            return WINNER_B;
        }
        return TIE;
    }
    /**
     * Compares GPU: Higher benchmark score from HardwareDatabase is better.
     */
    public String compareGPU(Laptop a, Laptop b) {
        int scoreA = hardwareDb.getGpuScore(a.getGpu());
        int scoreB = hardwareDb.getGpuScore(b.getGpu());
        if (scoreA > scoreB) {
            return WINNER_A;
        } else if (scoreB > scoreA) {
            return WINNER_B;
        }
        return TIE;
    }
    /**
     * Compares Weight: Lower weight is better (more portable/ergonomic).
     */
    public String compareWeight(Laptop a, Laptop b) {
        if (Math.abs(a.getWeight() - b.getWeight()) < 0.001) {
            return TIE;
        }
        return a.getWeight() < b.getWeight() ? WINNER_A : WINNER_B;
    }
    /**
     * Compares Battery Backup: Longer backup hours is better.
     */
    public String compareBattery(Laptop a, Laptop b) {
        if (Math.abs(a.getBatteryBackup() - b.getBatteryBackup()) < 0.01) {
            return TIE;
        }
        return a.getBatteryBackup() > b.getBatteryBackup() ? WINNER_A : WINNER_B;
    }
    /**
     * Compares Price: Lower price is better (more affordable / budget-friendly).
     */
    public String comparePrice(Laptop a, Laptop b) {
        if (Math.abs(a.getPrice() - b.getPrice()) < 0.01) {
            return TIE;
        }
        return a.getPrice() < b.getPrice() ? WINNER_A : WINNER_B;
    }  /**
     * Compares Portability: Evaluates mobility factors.
     * Returns "Laptop A Wins", "Laptop B Wins", or "Tie".
     */
    public String comparePortability(Laptop a, Laptop b) {
        RecommendationEngine rec = new RecommendationEngine(hardwareDb);
        double portA = rec.calculatePortabilityScore(a);
        double portB = rec.calculatePortabilityScore(b);
        if (Math.abs(portA - portB) < 0.1) {
            return TIE;
        }
        return portA > portB ? WINNER_A : WINNER_B;
    }
     /**
     * Formats the winner string with the actual laptop names for richer display.
     */
    public String formatResultWithNames(String result, Laptop a, Laptop b) {
        if (WINNER_A.equals(result)) {
            return WINNER_A + " (" + a.getName() + ")";
        } else if (WINNER_B.equals(result)) {
            return WINNER_B + " (" + b.getName() + ")";
        }
        return TIE;
    }
 public HardwareDatabase getHardwareDb() {
        return hardwareDb;
    }
}
