package edu.os2.plagiarismchecker;

import javax.swing.SwingUtilities;

/**
 * Application entry point.
 *
 * <p>OWNER: Andrew. Loads {@link edu.os2.plagiarismchecker.config.AppConfig}, then creates and
 * shows Nada's {@code MainFrame} with a {@code GuiController} on the AWT Event Dispatch Thread.
 * The GUI is co-owned: Nada owns the shell/controller/matrix/progress, Nouran owns InputPanel,
 * SuspiciousPairsPanel and ThreadStatusPanel. Keep the wiring minimal.</p>
 */
public final class Main {

    private Main() {
        // utility class
    }

    public static void main(String[] args) {
        // TODO(Andrew): AppConfig config = AppConfig.load(); ... SwingUtilities.invokeLater(() -> {
        //     MainFrame frame = new MainFrame();
        //     new GuiController(frame);  // registers itself as the Start action + listener
        //     frame.setVisible(true);
        // });
        throw new UnsupportedOperationException("TODO(Andrew): implement Main.main() wiring");
    }

    /** Exposed so the stub's import stays meaningful once Andrew implements main(). */
    static void runOnEdt(Runnable task) {
        SwingUtilities.invokeLater(task);
    }
}
