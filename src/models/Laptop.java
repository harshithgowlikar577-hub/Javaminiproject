package models;

/**
 * Represents a Laptop model with hardware specifications and pricing.
 * Demonstrates OOP Encapsulation with private fields, constructors,
 * getters, setters, and toString().
 */
public class Laptop {
    private String name;
    private int ram;             // in GB
    private int storage;         // in GB
    private String processor;
    private String gpu;
    private double weight;       // in kg
    private double screenSize;   // in inches
    private double batteryBackup;// in hours
    private double price;        // price in ₹

    // Default Constructor
    public Laptop() {
        this.name = "Unknown Laptop";
        this.ram = 8;
        this.storage = 256;
        this.processor = "Intel Core i5";
        this.gpu = "No GPU";
        this.weight = 1.8;
        this.screenSize = 15.6;
        this.batteryBackup = 6.0;
        this.price = 55000.0;
    }

    // Parameterized Constructor
    public Laptop(String name, int ram, int storage, String processor, String gpu,
                  double weight, double screenSize, double batteryBackup, double price) {
        this.name = name;
        this.ram = ram;
        this.storage = storage;
        this.processor = processor;
        this.gpu = gpu;
        this.weight = weight;
        this.screenSize = screenSize;
        this.batteryBackup = batteryBackup;
        this.price = price;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = (name == null || name.trim().isEmpty()) ? "Unnamed Laptop" : name.trim();
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = Math.max(1, ram);
    }

    public int getStorage() {
        return storage;
    }

    public void setStorage(int storage) {
        this.storage = Math.max(16, storage);
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public String getGpu() {
        return gpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = Math.max(0.1, weight);
    }

    public double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(double screenSize) {
        this.screenSize = Math.max(7.0, screenSize);
    }

    public double getBatteryBackup() {
        return batteryBackup;
    }

    public void setBatteryBackup(double batteryBackup) {
        this.batteryBackup = Math.max(0.5, batteryBackup);
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = Math.max(1.0, price);
    }

    @Override
    public String toString() {
        return String.format("%s [RAM: %dGB, Storage: %dGB, CPU: %s, GPU: %s, Weight: %.2fkg, Screen: %.1f\", Battery: %.1fh, Price: ₹%.2f]",
                name, ram, storage, processor, gpu, weight, screenSize, batteryBackup, price);
    }
}
