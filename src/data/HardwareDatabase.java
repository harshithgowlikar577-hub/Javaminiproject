package data;

import java.util.HashMap;

/**
 * Maintains processor and GPU rankings and benchmark scores
 * using HashMap data structures.
 */
public class HardwareDatabase {

    private final HashMap<String, Integer> processorScores;
    private final HashMap<String, Integer> gpuScores;

    public static final String[] PROCESSOR_OPTIONS = {
        "Intel Core i3",
        "Intel Core i5",
        "Intel Core i7",
        "Intel Core i9",
        "Intel Core Ultra 5",
        "Intel Core Ultra 7",
        "Intel Core Ultra 9",
        "AMD Ryzen 3",
        "AMD Ryzen 5",
        "AMD Ryzen 7",
        "AMD Ryzen 9"
    };

    public static final String[] GPU_OPTIONS = {
        "No GPU",
        "RTX 2050",
        "RTX 3050",
        "RTX 4050",
        "RTX 4060",
        "RTX 4070",
        "RTX 5060",
        "RTX 5070",
        "RTX 5080",
        "RTX 5090"
    };

    public HardwareDatabase() {
        processorScores = new HashMap<>();
        gpuScores = new HashMap<>();
        initializeDatabase();
    }

    private void initializeDatabase() {
        // Processor Scores
        processorScores.put("Intel Core i3", 40);
        processorScores.put("Intel Core i5", 60);
        processorScores.put("Intel Core i7", 80);
        processorScores.put("Intel Core i9", 100);
        processorScores.put("Intel Core Ultra 5", 70);
        processorScores.put("Intel Core Ultra 7", 90);
        processorScores.put("Intel Core Ultra 9", 100);
        processorScores.put("AMD Ryzen 3", 45);
        processorScores.put("AMD Ryzen 5", 65);
        processorScores.put("AMD Ryzen 7", 85);
        processorScores.put("AMD Ryzen 9", 100);

        // GPU Scores
        gpuScores.put("No GPU", 0);
        gpuScores.put("RTX 2050", 40);
        gpuScores.put("RTX 3050", 55);
        gpuScores.put("RTX 4050", 70);
        gpuScores.put("RTX 4060", 80);
        gpuScores.put("RTX 4070", 85);
        gpuScores.put("RTX 5060", 90);
        gpuScores.put("RTX 5070", 95);
        gpuScores.put("RTX 5080", 98);
        gpuScores.put("RTX 5090", 100);
    }

    /**
     * Retrieves the benchmark score for a given processor.
     * @param processor Name of the processor
     * @return Score between 0 and 100 (defaults to 50 if unknown)
     */
    public int getProcessorScore(String processor) {
        if (processor == null) return 0;
        return processorScores.getOrDefault(processor.trim(), 50);
    }

    /**
     * Retrieves the benchmark score for a given GPU.
     * @param gpu Name of the GPU
     * @return Score between 0 and 100 (defaults to 0 if unknown)
     */
    public int getGpuScore(String gpu) {
        if (gpu == null) return 0;
        return gpuScores.getOrDefault(gpu.trim(), 0);
    }

    public HashMap<String, Integer> getProcessorScoresMap() {
        return new HashMap<>(processorScores);
    }

    public HashMap<String, Integer> getGpuScoresMap() {
        return new HashMap<>(gpuScores);
    }
}
