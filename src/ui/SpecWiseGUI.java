package ui;

import data.HardwareDatabase;
import engines.ComparisonEngine;
import engines.RecommendationEngine;
import models.Laptop;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

/**
 * SpecWiseGUI - Main Application Window for SpecWise.
 * Provides dual laptop input forms, instant demo data loading, input clearing,
 * validation, and opens the dedicated ResultsFrame upon comparison.
 */
public class SpecWiseGUI extends JFrame {

    // Engines & Data (DO NOT modify logic)
    private final HardwareDatabase hardwareDb;
    private final ComparisonEngine comparisonEngine;
    private final RecommendationEngine recommendationEngine;

    // GUI Components - Laptop A
    private JTextField txtNameA;
    private JTextField txtRamA;
    private JTextField txtStorageA;
    private JComboBox<String> cbProcessorA;
    private JComboBox<String> cbGpuA;
    private JTextField txtWeightA;
    private JTextField txtScreenSizeA;
    private JTextField txtBatteryA;
    private JTextField txtPriceA;

    // GUI Components - Laptop B
    private JTextField txtNameB;
    private JTextField txtRamB;
    private JTextField txtStorageB;
    private JComboBox<String> cbProcessorB;
    private JComboBox<String> cbGpuB;
    private JTextField txtWeightB;
    private JTextField txtScreenSizeB;
    private JTextField txtBatteryB;
    private JTextField txtPriceB;

    // Action Buttons
    private JButton btnLoadDemo;
    private JButton btnClearInputs;
    private JButton btnCompare;

    // Design Tokens & Colors
    private static final Color BG_MAIN = new Color(248, 250, 252);
    private static final Color BG_CARD = new Color(255, 255, 255);
    private static final Color TEXT_DARK = new Color(15, 23, 42);
    private static final Color TEXT_MUTED = new Color(71, 85, 105);
    private static final Color PRIMARY_BLUE = new Color(37, 99, 235);
    private static final Color PRIMARY_BLUE_HOVER = new Color(29, 78, 216);
    private static final Color BTN_SECONDARY_BG = new Color(241, 245, 249);
    private static final Color BTN_SECONDARY_HOVER = new Color(226, 232, 240);
    private static final Color BORDER_COLOR = new Color(203, 213, 225);

    public SpecWiseGUI() {
        super("SpecWise – Smart Laptop Comparison & Recommendation System");

        this.hardwareDb = new HardwareDatabase();
        this.comparisonEngine = new ComparisonEngine(hardwareDb);
        this.recommendationEngine = new RecommendationEngine(hardwareDb);

        initComponents();
        buildUI();
        setupListeners();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 800);
        setMinimumSize(new Dimension(1050, 720));
        setResizable(true);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        // Laptop A Inputs
        txtNameA = createStyledTextField();
        txtRamA = createStyledTextField();
        txtStorageA = createStyledTextField();
        cbProcessorA = createStyledComboBox(HardwareDatabase.PROCESSOR_OPTIONS);
        cbGpuA = createStyledComboBox(HardwareDatabase.GPU_OPTIONS);
        txtWeightA = createStyledTextField();
        txtScreenSizeA = createStyledTextField();
        txtBatteryA = createStyledTextField();
        txtPriceA = createStyledTextField();

        // Laptop B Inputs
        txtNameB = createStyledTextField();
        txtRamB = createStyledTextField();
        txtStorageB = createStyledTextField();
        cbProcessorB = createStyledComboBox(HardwareDatabase.PROCESSOR_OPTIONS);
        cbGpuB = createStyledComboBox(HardwareDatabase.GPU_OPTIONS);
        txtWeightB = createStyledTextField();
        txtScreenSizeB = createStyledTextField();
        txtBatteryB = createStyledTextField();
        txtPriceB = createStyledTextField();

        // Action Buttons
        btnLoadDemo = new JButton("LOAD DEMO DATA");
        btnLoadDemo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLoadDemo.setForeground(PRIMARY_BLUE);
        btnLoadDemo.setBackground(BTN_SECONDARY_BG);
        btnLoadDemo.setFocusPainted(false);
        btnLoadDemo.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(PRIMARY_BLUE, 1),
                new EmptyBorder(8, 18, 8, 18)
        ));
        btnLoadDemo.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnClearInputs = new JButton("CLEAR INPUTS");
        btnClearInputs.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnClearInputs.setForeground(TEXT_MUTED);
        btnClearInputs.setBackground(BTN_SECONDARY_BG);
        btnClearInputs.setFocusPainted(false);
        btnClearInputs.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1),
                new EmptyBorder(8, 18, 8, 18)
        ));
        btnClearInputs.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnCompare = new JButton("COMPARE LAPTOPS");
        btnCompare.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnCompare.setForeground(Color.WHITE);
        btnCompare.setBackground(PRIMARY_BLUE);
        btnCompare.setFocusPainted(false);
        btnCompare.setBorderPainted(false);
        btnCompare.setOpaque(true);
        btnCompare.setPreferredSize(new Dimension(320, 50));
        btnCompare.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover animations
        btnCompare.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCompare.setBackground(PRIMARY_BLUE_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCompare.setBackground(PRIMARY_BLUE);
            }
        });

        btnLoadDemo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLoadDemo.setBackground(BTN_SECONDARY_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLoadDemo.setBackground(BTN_SECONDARY_BG);
            }
        });

        btnClearInputs.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnClearInputs.setBackground(BTN_SECONDARY_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnClearInputs.setBackground(BTN_SECONDARY_BG);
            }
        });
    }

    private JTextField createStyledTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setForeground(Color.BLACK);
        tf.setBackground(Color.WHITE);
        tf.setCaretColor(Color.BLACK);
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(BORDER_COLOR, 1),
                new EmptyBorder(6, 10, 6, 10)
        ));
        return tf;
    }

    private JComboBox<String> createStyledComboBox(String[] options) {
        JComboBox<String> cb = new JComboBox<>(options);
        cb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cb.setForeground(Color.BLACK);
        cb.setBackground(Color.WHITE);
        return cb;
    }

    private void buildUI() {
        JPanel rootPanel = new JPanel(new BorderLayout(0, 16));
        rootPanel.setBackground(BG_MAIN);
        rootPanel.setBorder(new EmptyBorder(18, 28, 22, 28));

        // 1. Redesigned Centered Header
        JPanel headerPanel = createHeaderPanel();

        // 2. Middle Section: Dual Laptop Specification Input Panels
        JPanel centerPanel = new JPanel(new BorderLayout(0, 16));
        centerPanel.setOpaque(false);

        // Utility toolbar with Load Demo and Clear Inputs
        JPanel utilityToolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        utilityToolbar.setOpaque(false);
        utilityToolbar.add(btnLoadDemo);
        utilityToolbar.add(btnClearInputs);

        JPanel inputsGrid = new JPanel(new GridLayout(1, 2, 24, 0));
        inputsGrid.setOpaque(false);

        JPanel panelA = createLaptopPanel("Laptop A Specifications",
                txtNameA, txtRamA, txtStorageA, cbProcessorA, cbGpuA,
                txtWeightA, txtScreenSizeA, txtBatteryA, txtPriceA);

        JPanel panelB = createLaptopPanel("Laptop B Specifications",
                txtNameB, txtRamB, txtStorageB, cbProcessorB, cbGpuB,
                txtWeightB, txtScreenSizeB, txtBatteryB, txtPriceB);

        inputsGrid.add(panelA);
        inputsGrid.add(panelB);

        centerPanel.add(utilityToolbar, BorderLayout.NORTH);
        centerPanel.add(inputsGrid, BorderLayout.CENTER);

        // 3. Bottom Section: Center Aligned Prominent Compare Button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        bottomPanel.setOpaque(false);
        bottomPanel.add(btnCompare);

        rootPanel.add(headerPanel, BorderLayout.NORTH);
        rootPanel.add(centerPanel, BorderLayout.CENTER);
        rootPanel.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(rootPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(2, 0, 8, 0));

        // Main Title
        JLabel lblTitle = new JLabel("SPECWISE");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblTitle.setForeground(TEXT_DARK);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle
        JLabel lblSubtitle = new JLabel("Smart Laptop Comparison & Recommendation System");
        lblSubtitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblSubtitle.setForeground(PRIMARY_BLUE);
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Description
        JLabel lblDesc = new JLabel("Compare laptop specifications, evaluate performance scores, and discover the best device for your needs.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblDesc.setForeground(TEXT_MUTED);
        lblDesc.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(lblTitle);
        header.add(Box.createVerticalStrut(4));
        header.add(lblSubtitle);
        header.add(Box.createVerticalStrut(4));
        header.add(lblDesc);

        return header;
    }

    private JPanel createLaptopPanel(String title,
                                     JTextField txtName,
                                     JTextField txtRam,
                                     JTextField txtStorage,
                                     JComboBox<String> cbProcessor,
                                     JComboBox<String> cbGpu,
                                     JTextField txtWeight,
                                     JTextField txtScreen,
                                     JTextField txtBattery,
                                     JTextField txtPrice) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_CARD);

        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                title,
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                TEXT_DARK
        );
        panel.setBorder(new CompoundBorder(border, new EmptyBorder(14, 18, 16, 18)));

        JPanel grid = new JPanel(new GridLayout(9, 2, 14, 10));
        grid.setOpaque(false);

        addFormRow(grid, "Laptop Name", txtName);
        addFormRow(grid, "RAM (GB)", txtRam);
        addFormRow(grid, "Storage (GB)", txtStorage);
        addFormRow(grid, "Processor", cbProcessor);
        addFormRow(grid, "GPU", cbGpu);
        addFormRow(grid, "Weight (kg)", txtWeight);
        addFormRow(grid, "Screen Size (inches)", txtScreen);
        addFormRow(grid, "Battery Backup (hours)", txtBattery);
        addFormRow(grid, "Price (₹)", txtPrice);

        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    private void addFormRow(JPanel parent, String labelText, JComponent component) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(TEXT_DARK);
        parent.add(label);
        parent.add(component);
    }

    private void setupListeners() {
        btnLoadDemo.addActionListener(e -> loadDemoData());
        btnClearInputs.addActionListener(e -> clearAllInputs());
        btnCompare.addActionListener(e -> handleCompareAction());
    }

    /**
     * Loads the faculty demonstration & viva dataset into both laptop panels.
     */
    private void loadDemoData() {
        // Laptop A: ASUS ROG Zephyrus G16
        txtNameA.setText("ASUS ROG Zephyrus G16");
        txtRamA.setText("32");
        txtStorageA.setText("1024");
        cbProcessorA.setSelectedItem("Intel Core i9");
        cbGpuA.setSelectedItem("RTX 4070");
        txtWeightA.setText("1.95");
        txtScreenSizeA.setText("16");
        txtBatteryA.setText("7");
        txtPriceA.setText("175000");

        // Laptop B: LENOVO Legion Slim 5
        txtNameB.setText("LENOVO Legion Slim 5");
        txtRamB.setText("24");
        txtStorageB.setText("1000");
        cbProcessorB.setSelectedItem("Intel Core Ultra 9");
        cbGpuB.setSelectedItem("RTX 4050");
        txtWeightB.setText("1.42");
        txtScreenSizeB.setText("16");
        txtBatteryB.setText("8");
        txtPriceB.setText("175000");
    }

    /**
     * Resets all input fields and selection controls to default states.
     */
    private void clearAllInputs() {
        txtNameA.setText("");
        txtRamA.setText("");
        txtStorageA.setText("");
        cbProcessorA.setSelectedIndex(0);
        cbGpuA.setSelectedIndex(0);
        txtWeightA.setText("");
        txtScreenSizeA.setText("");
        txtBatteryA.setText("");
        txtPriceA.setText("");

        txtNameB.setText("");
        txtRamB.setText("");
        txtStorageB.setText("");
        cbProcessorB.setSelectedIndex(0);
        cbGpuB.setSelectedIndex(0);
        txtWeightB.setText("");
        txtScreenSizeB.setText("");
        txtBatteryB.setText("");
        txtPriceB.setText("");

        txtNameA.requestFocus();
    }

    /**
     * Validates input fields and opens the dedicated ResultsFrame.
     */
    private void handleCompareAction() {
        Laptop laptopA = validateAndBuildLaptop("Laptop A",
                txtNameA, txtRamA, txtStorageA, cbProcessorA, cbGpuA,
                txtWeightA, txtScreenSizeA, txtBatteryA, txtPriceA);
        if (laptopA == null) return;

        Laptop laptopB = validateAndBuildLaptop("Laptop B",
                txtNameB, txtRamB, txtStorageB, cbProcessorB, cbGpuB,
                txtWeightB, txtScreenSizeB, txtBatteryB, txtPriceB);
        if (laptopB == null) return;

        // Open ResultsFrame in a dedicated window without closing main window
        ResultsFrame resultsFrame = new ResultsFrame(laptopA, laptopB, comparisonEngine, recommendationEngine);
        resultsFrame.setVisible(true);
    }

    private Laptop validateAndBuildLaptop(String laptopLabel,
                                          JTextField txtName,
                                          JTextField txtRam,
                                          JTextField txtStorage,
                                          JComboBox<String> cbProcessor,
                                          JComboBox<String> cbGpu,
                                          JTextField txtWeight,
                                          JTextField txtScreen,
                                          JTextField txtBattery,
                                          JTextField txtPrice) {
        // Laptop Name
        String name = txtName.getText().trim();
        if (name.isEmpty()) {
            showError("Please enter Laptop Name for " + laptopLabel + ".", txtName);
            return null;
        }

        // RAM
        String ramStr = txtRam.getText().trim();
        if (ramStr.isEmpty()) {
            showError("Please enter RAM for " + laptopLabel + ".", txtRam);
            return null;
        }
        int ram;
        try {
            ram = Integer.parseInt(ramStr);
            if (ram <= 0 || ram > 256) {
                showError("RAM for " + laptopLabel + " must be between 1 and 256 GB.", txtRam);
                return null;
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric value for RAM in " + laptopLabel + " (e.g., 16).", txtRam);
            return null;
        }

        // Storage
        String storageStr = txtStorage.getText().trim();
        if (storageStr.isEmpty()) {
            showError("Please enter Storage for " + laptopLabel + ".", txtStorage);
            return null;
        }
        int storage;
        try {
            storage = Integer.parseInt(storageStr);
            if (storage <= 0 || storage > 16384) {
                showError("Storage for " + laptopLabel + " must be between 16 and 16384 GB.", txtStorage);
                return null;
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric value for Storage in " + laptopLabel + " (e.g., 512, 1024).", txtStorage);
            return null;
        }

        // Processor & GPU
        String processor = (String) cbProcessor.getSelectedItem();
        String gpu = (String) cbGpu.getSelectedItem();

        // Weight
        String weightStr = txtWeight.getText().trim();
        if (weightStr.isEmpty()) {
            showError("Please enter Weight for " + laptopLabel + ".", txtWeight);
            return null;
        }
        double weight;
        try {
            weight = Double.parseDouble(weightStr);
            if (weight <= 0.2 || weight > 10.0) {
                showError("Weight for " + laptopLabel + " must be between 0.3 and 10.0 kg.", txtWeight);
                return null;
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric value for Weight in " + laptopLabel + " (e.g., 1.8).", txtWeight);
            return null;
        }

        // Screen Size
        String screenStr = txtScreen.getText().trim();
        if (screenStr.isEmpty()) {
            showError("Please enter Screen Size for " + laptopLabel + ".", txtScreen);
            return null;
        }
        double screen;
        try {
            screen = Double.parseDouble(screenStr);
            if (screen < 7.0 || screen > 24.0) {
                showError("Screen Size for " + laptopLabel + " must be between 7.0 and 24.0 inches.", txtScreen);
                return null;
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric value for Screen Size in " + laptopLabel + " (e.g., 15.6).", txtScreen);
            return null;
        }

        // Battery Backup
        String batteryStr = txtBattery.getText().trim();
        if (batteryStr.isEmpty()) {
            showError("Please enter Battery Backup for " + laptopLabel + ".", txtBattery);
            return null;
        }
        double battery;
        try {
            battery = Double.parseDouble(batteryStr);
            if (battery <= 0.0 || battery > 36.0) {
                showError("Battery Backup for " + laptopLabel + " must be between 0.5 and 36.0 hours.", txtBattery);
                return null;
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric value for Battery Backup in " + laptopLabel + " (e.g., 8.0).", txtBattery);
            return null;
        }

        // Price
        String priceStr = txtPrice.getText().trim();
        if (priceStr.isEmpty()) {
            showError("Please enter Price for " + laptopLabel + ".", txtPrice);
            return null;
        }
        double price;
        try {
            price = Double.parseDouble(priceStr);
            if (price <= 0.0 || price > 5000000.0) {
                showError("Price for " + laptopLabel + " must be a positive amount in ₹.", txtPrice);
                return null;
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric value for Price in " + laptopLabel + " (e.g., 65000).", txtPrice);
            return null;
        }

        return new Laptop(name, ram, storage, processor, gpu, weight, screen, battery, price);
    }

    private void showError(String message, JComponent componentToFocus) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
        if (componentToFocus != null) {
            componentToFocus.requestFocus();
        }
    }
}
