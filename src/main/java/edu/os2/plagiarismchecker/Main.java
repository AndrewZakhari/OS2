package edu.os2.plagiarismchecker;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import edu.os2.plagiarismchecker.config.AppConfig;
import edu.os2.plagiarismchecker.exception.InvalidConfigurationException;
import edu.os2.plagiarismchecker.gui.GuiController;
import edu.os2.plagiarismchecker.gui.MainFrame;

/**
 * Application entry point.
 *
 * <p>OWNER: Andrew. Loads and validates {@link AppConfig}, then creates and shows Nada's
 * {@code MainFrame} with a {@code GuiController} on the AWT Event Dispatch Thread. The GUI is
 * co-owned: Nada owns the shell/controller/matrix/progress, Nouran owns InputPanel,
 * SuspiciousPairsPanel and ThreadStatusPanel.</p>
 */
public final class Main {

    private Main() {
        // utility class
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

    /** Run a task on the Swing Event Dispatch Thread. */
    static void runOnEdt(Runnable task) {
        SwingUtilities.invokeLater(task);
    }
}
