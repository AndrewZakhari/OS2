package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;
import java.nio.file.Path;

import javax.swing.JPanel;

/**
 * Input controls: directory field + Browse button, threshold, thread count and Start button.
 * OWNER: Nouran (GUI share with Nada).
 */
public final class InputPanel extends JPanel {

    public InputPanel() {
        super(new BorderLayout());
        // TODO(Nouran): build JTextField + JFileChooser browse button + threshold/thread spinners + Start button.
    }

    /** Selected submission directory. TODO(Nouran): implement. */
    public Path getDirectory() {
        throw new UnsupportedOperationException("TODO(Nouran): implement InputPanel.getDirectory()");
    }

    /** Threshold in percent (0..100). TODO(Nouran): implement. */
    public double getThreshold() {
        throw new UnsupportedOperationException("TODO(Nouran): implement InputPanel.getThreshold()");
    }

    /** Worker count (0 = available processors). TODO(Nouran): implement. */
    public int getThreadCount() {
        throw new UnsupportedOperationException("TODO(Nouran): implement InputPanel.getThreadCount()");
    }

    /** Wire the Start button. TODO(Nouran): implement. */
    public void setStartAction(Runnable action) {
        throw new UnsupportedOperationException("TODO(Nouran): implement InputPanel.setStartAction()");
    }

    /** Enable/disable Start while a check is running. TODO(Nouran): implement. */
    public void setRunning(boolean running) {
        throw new UnsupportedOperationException("TODO(Nouran): implement InputPanel.setRunning()");
    }
}
