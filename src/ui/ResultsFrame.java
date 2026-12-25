package ui;

import engines.ComparisonEngine;
import engines.RecommendationEngine;
import models.Laptop;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ResultsFrame displays detailed laptop comparison results,
 * category scores, and recommendations in a clean, tabbed dashboard.
 */
public class ResultsFrame extends JFrame {

    private final Laptop laptopA;
    private final Laptop laptopB;
    private final ComparisonEngine comparisonEngine;
    private final RecommendationEngine recommendationEngine;

    // Design Tokens & Colors
    private static final Color BG_MAIN = new Color(248, 250, 252);
    private static final Color BG_CARD = new Color(255, 255, 255);
    private static final Color TEXT_DARK = new Color(15, 23, 42);
    private static final Color TEXT_MUTED = new Color(71, 85, 105);
    private static final Color PRIMARY_BLUE = new Color(37, 99, 235);
    private static final Color WINNER_GREEN = new Color(22, 101, 52);
    private static final Color WINNER_BG = new Color(240, 253, 244);
    private static final Color BORDER_COLOR = new Color(203, 213, 225);

    public ResultsFrame(Laptop laptopA, Laptop laptopB,
                        ComparisonEngine comparisonEngine,
                        RecommendationEngine recommendationEngine) {
        super("SpecWise Results");
        this.laptopA = laptopA;
        this.laptopB = laptopB;
        this.comparisonEngine = comparisonEngine;
        this.recommendationEngine = recommendationEngine;

        initComponents();

        setSize(1020, 720);
        setMinimumSize(new Dimension(850, 580));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JPanel rootPanel = new JPanel(new BorderLayout(0, 10));
        rootPanel.setBackground(BG_MAIN);
        rootPanel.setBorder(new EmptyBorder(14, 18, 14, 18));

        // Header Panel
        JPanel topHeader = new JPanel(new BorderLayout(8, 4));
        topHeader.setOpaque(false);

        JLabel lblTitle = new JLabel("SpecWise Comparison & Recommendation Dashboard");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(TEXT_DARK);

        JLabel lblSub = new JLabel(String.format("Comparing: %s  vs  %s", laptopA.getName(), laptopB.getName()));
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(PRIMARY_BLUE);

        topHeader.add(lblTitle, BorderLayout.NORTH);
        topHeader.add(lblSub, BorderLayout.SOUTH);
        rootPanel.add(topHeader, BorderLayout.NORTH);

        // Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tabbedPane.setBackground(BG_CARD);
        tabbedPane.setForeground(TEXT_DARK);

        // Tab 1: Specification Comparison
        tabbedPane.addTab("1. Specification Comparison", createSpecificationTab());

        // Tab 2: Category Scores
        tabbedPane.addTab("2. Category Scores", createCategoryScoresTab());

        // Tab 3: Final Recommendation
        tabbedPane.addTab("3. Final Recommendation", createRecommendationTab());

        rootPanel.add(tabbedPane, BorderLayout.CENTER);
        setContentPane(rootPanel);
    }

    /**
     * Tab 1: Specification Comparison Table
     */
    private JPanel createSpecificationTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(16, 16, 16, 16));

        String[] columns = {"Specification", "Laptop A (" + laptopA.getName() + ")", "Laptop B (" + laptopB.getName() + ")", "Winner"};

        String ramWin = formatWinnerDisplay(comparisonEngine.compareRAM(laptopA, laptopB));
        String storageWin = formatWinnerDisplay(comparisonEngine.compareStorage(laptopA, laptopB));
        String procWin = formatWinnerDisplay(comparisonEngine.compareProcessor(laptopA, laptopB));
        String gpuWin = formatWinnerDisplay(comparisonEngine.compareGPU(laptopA, laptopB));
        String weightWin = formatWinnerDisplay(comparisonEngine.compareWeight(laptopA, laptopB));
        String batteryWin = formatWinnerDisplay(comparisonEngine.compareBattery(laptopA, laptopB));
        String priceWin = formatWinnerDisplay(comparisonEngine.comparePrice(laptopA, laptopB));

        Object[][] data = {
            {"RAM", laptopA.getRam() + " GB", laptopB.getRam() + " GB", ramWin},
            {"Storage", laptopA.getStorage() + " GB", laptopB.getStorage() + " GB", storageWin},
            {"Processor", laptopA.getProcessor(), laptopB.getProcessor(), procWin},
            {"GPU", laptopA.getGpu(), laptopB.getGpu(), gpuWin},
            {"Weight", laptopA.getWeight() + " kg", laptopB.getWeight() + " kg", weightWin},
            {"Battery Backup", laptopA.getBatteryBackup() + " hours", laptopB.getBatteryBackup() + " hours", batteryWin},
            {"Price", "₹" + String.format("%,.0f", laptopA.getPrice()), "₹" + String.format("%,.0f", laptopB.getPrice()), priceWin}
        };

        JTable table = createStyledTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new LineBorder(BORDER_COLOR, 1));

        JLabel infoLabel = new JLabel("Individual specification winners determined by benchmark ranks and hardware thresholds.");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        infoLabel.setForeground(TEXT_MUTED);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(infoLabel, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Tab 2: Category Scores Table
     */
    private JPanel createCategoryScoresTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(BG_CARD);
        panel.setBorder(new EmptyBorder(16, 16, 16, 16));

        String[] columns = {"Category", "Laptop A (" + laptopA.getName() + ")", "Laptop B (" + laptopB.getName() + ")", "Category Leader"};

        double progA = recommendationEngine.calculateProgrammingScore(laptopA);
        double progB = recommendationEngine.calculateProgrammingScore(laptopB);

        double gameA = recommendationEngine.calculateGamingScore(laptopA);
        double gameB = recommendationEngine.calculateGamingScore(laptopB);

        double editA = recommendationEngine.calculateEditingScore(laptopA);
        double editB = recommendationEngine.calculateEditingScore(laptopB);

        double studA = recommendationEngine.calculateStudentScore(laptopA);
        double studB = recommendationEngine.calculateStudentScore(laptopB);

        double offA = recommendationEngine.calculateOfficeScore(laptopA);
        double offB = recommendationEngine.calculateOfficeScore(laptopB);

        double portA = recommendationEngine.calculatePortabilityScore(laptopA);
        double portB = recommendationEngine.calculatePortabilityScore(laptopB);

        double ovrA = recommendationEngine.calculateOverallScore(laptopA);
        double ovrB = recommendationEngine.calculateOverallScore(laptopB);

        Object[][] data = {
            {"Programming", String.format("%.1f / 100", progA), String.format("%.1f / 100", progB), formatWinnerDisplay(recommendationEngine.determineCategoryWinner(progA, progB))},
            {"Gaming", String.format("%.1f / 100", gameA), String.format("%.1f / 100", gameB), formatWinnerDisplay(recommendationEngine.determineCategoryWinner(gameA, gameB))},
            {"Video Editing", String.format("%.1f / 100", editA), String.format("%.1f / 100", editB), formatWinnerDisplay(recommendationEngine.determineCategoryWinner(editA, editB))},
            {"Student", String.format("%.1f / 100", studA), String.format("%.1f / 100", studB), formatWinnerDisplay(recommendationEngine.determineCategoryWinner(studA, studB))},
            {"Office Work", String.format("%.1f / 100", offA), String.format("%.1f / 100", offB), formatWinnerDisplay(recommendationEngine.determineCategoryWinner(offA, offB))},
            {"Portability", String.format("%.1f / 100", portA), String.format("%.1f / 100", portB), formatWinnerDisplay(recommendationEngine.determineCategoryWinner(portA, portB))},
            {"Overall Score", String.format("%.1f / 100", ovrA), String.format("%.1f / 100", ovrB), formatWinnerDisplay(recommendationEngine.determineCategoryWinner(ovrA, ovrB))}
        };

        JTable table = createStyledTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new LineBorder(BORDER_COLOR, 1));

        JLabel infoLabel = new JLabel("Category scores are calculated using multi-factor normalized scoring algorithms (scale 0 - 100).");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        infoLabel.setForeground(TEXT_MUTED);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(infoLabel, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Tab 3: Final Recommendation Dashboard with Quick Summary Card
     */
    private JScrollPane createRecommendationTab() {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(BG_CARD);
        contentPanel.setBorder(new EmptyBorder(16, 20, 16, 20));

        double ovrA = recommendationEngine.calculateOverallScore(laptopA);
        double ovrB = recommendationEngine.calculateOverallScore(laptopB);
        String overallVerdict = recommendationEngine.determineCategoryWinner(ovrA, ovrB);
        boolean isTie = "Tie".equals(overallVerdict);

        Laptop winnerLaptop = ("Laptop B Wins".equals(overallVerdict)) ? laptopB : laptopA;
        String winnerLabel;
        if (isTie) {
            winnerLabel = "Tie";
        } else {
            winnerLabel = ("Laptop B Wins".equals(overallVerdict)) ? "Laptop B: " + laptopB.getName() : "Laptop A: " + laptopA.getName();
        }
        double winnerScore = isTie ? ovrA : (("Laptop B Wins".equals(overallVerdict)) ? ovrB : ovrA);

        // 1. Quick Summary Card (Viva Friendly)
        JPanel summaryCard = new JPanel(new GridLayout(5, 2, 12, 8));
        summaryCard.setBackground(new Color(241, 245, 249));
        TitledBorder summaryBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(148, 163, 184), 1),
                "Quick Summary",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                PRIMARY_BLUE
        );
        summaryCard.setBorder(new CompoundBorder(summaryBorder, new EmptyBorder(10, 16, 12, 16)));

        addSummaryRow(summaryCard, "Winner:", winnerLabel);
        addSummaryRow(summaryCard, "Best Processor:", formatWinnerDisplay(comparisonEngine.compareProcessor(laptopA, laptopB)));
        addSummaryRow(summaryCard, "Best GPU:", formatWinnerDisplay(comparisonEngine.compareGPU(laptopA, laptopB)));
        addSummaryRow(summaryCard, "Best Battery:", formatWinnerDisplay(comparisonEngine.compareBattery(laptopA, laptopB)));
        addSummaryRow(summaryCard, "Best Value:", formatWinnerDisplay(comparisonEngine.comparePrice(laptopA, laptopB)));

        contentPanel.add(summaryCard);
        contentPanel.add(Box.createVerticalStrut(16));

        // 2. Highlighted Overall Winner Card
        JPanel winnerCard = new JPanel();
        winnerCard.setLayout(new BoxLayout(winnerCard, BoxLayout.Y_AXIS));
        winnerCard.setBackground(isTie ? new Color(239, 246, 255) : WINNER_BG);
        TitledBorder winnerBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(isTie ? PRIMARY_BLUE : new Color(34, 197, 94), 2),
                "OVERALL WINNER",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 18),
                isTie ? PRIMARY_BLUE : WINNER_GREEN
        );
        winnerCard.setBorder(new CompoundBorder(winnerBorder, new EmptyBorder(14, 20, 16, 20)));

        JLabel lblWinnerName = new JLabel(isTie ? "Both laptops are equally recommended." : winnerLaptop.getName());
        lblWinnerName.setFont(new Font("Segoe UI", Font.BOLD, isTie ? 21 : 24));
        lblWinnerName.setForeground(isTie ? PRIMARY_BLUE : WINNER_GREEN);
        lblWinnerName.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblWinnerScore = new JLabel(isTie
                ? String.format("Tied Overall Score: %.1f / 100", ovrA)
                : String.format("Overall Score: %.1f / 100", winnerScore));
        lblWinnerScore.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblWinnerScore.setForeground(TEXT_DARK);
        lblWinnerScore.setAlignmentX(Component.CENTER_ALIGNMENT);

        winnerCard.add(lblWinnerName);
        winnerCard.add(Box.createVerticalStrut(6));
        winnerCard.add(lblWinnerScore);

        contentPanel.add(winnerCard);
        contentPanel.add(Box.createVerticalStrut(16));

        // 3. Best Use Cases Card
        JPanel useCasesCard = new JPanel();
        useCasesCard.setLayout(new BoxLayout(useCasesCard, BoxLayout.Y_AXIS));
        useCasesCard.setBackground(BG_CARD);
        TitledBorder useCasesBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                "Best Use Cases",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                TEXT_DARK
        );
        useCasesCard.setBorder(new CompoundBorder(useCasesBorder, new EmptyBorder(12, 18, 14, 18)));

        JLabel lblBestFor = new JLabel("Best For:");
        lblBestFor.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblBestFor.setForeground(PRIMARY_BLUE);
        useCasesCard.add(lblBestFor);
        useCasesCard.add(Box.createVerticalStrut(6));

        // Determine use cases dynamically for winner
        double gameScore = ("Laptop B Wins".equals(overallVerdict)) ? recommendationEngine.calculateGamingScore(laptopB) : recommendationEngine.calculateGamingScore(laptopA);
        double progScore = ("Laptop B Wins".equals(overallVerdict)) ? recommendationEngine.calculateProgrammingScore(laptopB) : recommendationEngine.calculateProgrammingScore(laptopA);
        double editScore = ("Laptop B Wins".equals(overallVerdict)) ? recommendationEngine.calculateEditingScore(laptopB) : recommendationEngine.calculateEditingScore(laptopA);
        double studScore = ("Laptop B Wins".equals(overallVerdict)) ? recommendationEngine.calculateStudentScore(laptopB) : recommendationEngine.calculateStudentScore(laptopA);
        double offScore = ("Laptop B Wins".equals(overallVerdict)) ? recommendationEngine.calculateOfficeScore(laptopB) : recommendationEngine.calculateOfficeScore(laptopA);
        double portScore = ("Laptop B Wins".equals(overallVerdict)) ? recommendationEngine.calculatePortabilityScore(laptopB) : recommendationEngine.calculatePortabilityScore(laptopA);

        List<String> bestList = new ArrayList<>();
        if (progScore >= 65.0) bestList.add("✔ Programming & Software Development");
        if (gameScore >= 65.0) bestList.add("✔ Gaming & 3D Rendering");
        if (editScore >= 65.0) bestList.add("✔ Video Editing & Content Creation");
        if (studScore >= 68.0) bestList.add("✔ Students & Academic Tasks");
        if (offScore >= 68.0) bestList.add("✔ Office Work & Business Multitasking");
        if (portScore >= 68.0) bestList.add("✔ Frequent Portability & Commuting");

        if (bestList.isEmpty()) {
            bestList.add("✔ Everyday Web Browsing & Standard Office Use");
        }

        for (String item : bestList) {
            JLabel lblItem = new JLabel(item);
            lblItem.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lblItem.setForeground(TEXT_DARK);
            useCasesCard.add(lblItem);
            useCasesCard.add(Box.createVerticalStrut(3));
        }

        useCasesCard.add(Box.createVerticalStrut(10));
        JLabel lblNotRec = new JLabel("Not Recommended For:");
        lblNotRec.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblNotRec.setForeground(new Color(185, 28, 28));
        useCasesCard.add(lblNotRec);
        useCasesCard.add(Box.createVerticalStrut(6));

        List<String> notRecList = new ArrayList<>();
        if (portScore < 60.0 || winnerLaptop.getWeight() >= 2.0) {
            notRecList.add("✖ Frequent Travel & Lightweight Commuting");
        }
        if (gameScore < 50.0) {
            notRecList.add("✖ Heavy AAA Gaming");
        }
        if (winnerLaptop.getBatteryBackup() < 6.0) {
            notRecList.add("✖ Long Off-Grid Working Sessions");
        }
        if (editScore < 50.0) {
            notRecList.add("✖ Heavy 4K Video Editing");
        }
        if (notRecList.isEmpty()) {
            notRecList.add("✖ None (Well-rounded performance across all categories)");
        }

        for (String item : notRecList) {
            JLabel lblItem = new JLabel(item);
            lblItem.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            lblItem.setForeground(TEXT_DARK);
            useCasesCard.add(lblItem);
            useCasesCard.add(Box.createVerticalStrut(3));
        }

        contentPanel.add(useCasesCard);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        return scrollPane;
    }

    private void addSummaryRow(JPanel panel, String labelText, String valueText) {
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setForeground(TEXT_DARK);

        JLabel val = new JLabel(valueText);
        val.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        val.setForeground(TEXT_DARK);

        panel.add(lbl);
        panel.add(val);
    }

    private JTable createStyledTable(Object[][] data, String[] columns) {
        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(36);
        table.setGridColor(BORDER_COLOR);
        table.setShowGrid(true);
        table.setFillsViewportHeight(true);
        table.setSelectionBackground(new Color(224, 242, 254));
        table.setSelectionForeground(TEXT_DARK);

        // Header Styling
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(241, 245, 249));
        header.setForeground(TEXT_DARK);
        header.setPreferredSize(new Dimension(0, 40));
        header.setReorderingAllowed(false);

        // Cell Alignment & Highlighting
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        leftRenderer.setBorder(new EmptyBorder(0, 10, 0, 10));

        DefaultTableCellRenderer winnerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, col);
                setFont(new Font("Segoe UI", Font.BOLD, 14));
                String text = (value != null) ? value.toString() : "";
                if (text.contains("Laptop A")) {
                    setForeground(new Color(30, 64, 175));
                } else if (text.contains("Laptop B")) {
                    setForeground(new Color(5, 150, 105));
                } else if (text.contains("Tie")) {
                    setForeground(new Color(180, 83, 9));
                } else {
                    setForeground(TEXT_DARK);
                }
                setHorizontalAlignment(SwingConstants.CENTER);
                return c;
            }
        };

        table.getColumnModel().getColumn(0).setCellRenderer(leftRenderer);
        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(winnerRenderer);

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(160);
        table.getColumnModel().getColumn(1).setPreferredWidth(230);
        table.getColumnModel().getColumn(2).setPreferredWidth(230);
        table.getColumnModel().getColumn(3).setPreferredWidth(180);

        return table;
    }

    private String formatWinnerDisplay(String winner) {
        if ("Laptop A Wins".equals(winner)) {
            return "Laptop A (" + laptopA.getName() + ")";
        } else if ("Laptop B Wins".equals(winner)) {
            return "Laptop B (" + laptopB.getName() + ")";
        } else if ("Tie".equals(winner)) {
            return "Tie";
        }
        return winner;
    }
}
