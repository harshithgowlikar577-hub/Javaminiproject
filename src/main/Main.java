package main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import ui.SpecWiseGUI;

/**
 * Entry point for SpecWise – Smart Laptop Comparison & Recommendation System.
 */
public class Main {

    public static void main(String[] args) {
        // Optional: Attempt to set system look and feel for native window chrome
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fall back to default cross-platform look and feel
        }

        // Launch UI safely on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            SpecWiseGUI app = new SpecWiseGUI();
            app.setVisible(true);
        });
    }
}
