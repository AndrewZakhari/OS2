package edu.os2.plagiarismchecker;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import edu.os2.plagiarismchecker.config.AppConfig;
import edu.os2.plagiarismchecker.exception.InvalidConfigurationException;
import edu.os2.plagiarismchecker.gui.GuiController;
import edu.os2.plagiarismchecker.gui.MainFrame;

public final class Main {

    private Main() {

    }

    public static void main(String[] args) {
        try {
            AppConfig.load();
        } catch (InvalidConfigurationException e) {
            JOptionPane.showMessageDialog(null,
                    "Configuration error: " + e.getMessage(),
                    "Plagiarism Checker",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        runOnEdt(() -> {
            MainFrame frame = new MainFrame();
            new GuiController(frame);
            frame.setVisible(true);
        });
    }

    static void runOnEdt(Runnable task) {
        SwingUtilities.invokeLater(task);
    }
}
