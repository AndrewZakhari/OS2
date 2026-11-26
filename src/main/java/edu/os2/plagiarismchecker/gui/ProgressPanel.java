package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.JProgressBar;

/**
 * Progress bar, phase label, compared/total counts and total execution time. OWNER: Nada.
 */
public final class ProgressPanel extends JPanel {

    private final JProgressBar progressBar = new JProgressBar(0, 100);

    public ProgressPanel() {
        super(new BorderLayout());
        // TODO(Nada): assemble progress bar + status labels.
    }

    /** Update compared / total pairs. TODO(Nada): implement. */
    public void setProgress(int compared, int total) {
        throw new UnsupportedOperationException("TODO(Nada): implement ProgressPanel.setProgress()");
    }

    /** Show elapsed wall-clock time. TODO(Nada): implement. */
    public void setElapsedMillis(long millis) {
        throw new UnsupportedOperationException("TODO(Nada): implement ProgressPanel.setElapsedMillis()");
    }

    /** Show current phase ("Preparation" / "Comparison" / "Done"). TODO(Nada): implement. */
    public void setPhase(String phase) {
        throw new UnsupportedOperationException("TODO(Nada): implement ProgressPanel.setPhase()");
    }
}
