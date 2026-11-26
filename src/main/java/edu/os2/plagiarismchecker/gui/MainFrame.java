package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;

import javax.swing.JFrame;

/**
 * Main application window. OWNER: Nada.
 *
 * <p>Layout plan: NORTH = {@link InputPanel}, CENTER = {@link SimilarityMatrixPanel},
 * EAST = suspicious pairs + thread status, SOUTH = {@link ProgressPanel}.</p>
 */
public final class MainFrame extends JFrame {

    private final InputPanel inputPanel = new InputPanel();
    private final SimilarityMatrixPanel matrixPanel = new SimilarityMatrixPanel();
    private final SuspiciousPairsPanel suspiciousPairsPanel = new SuspiciousPairsPanel();
    private final ProgressPanel progressPanel = new ProgressPanel();
    private final ThreadStatusPanel threadStatusPanel = new ThreadStatusPanel();

    public MainFrame() {
        setTitle("OS2 Plagiarism Checker - Project #6");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // TODO(Nada): assemble the panels with BorderLayout/JSplitPane and call pack().
    }

    public InputPanel inputPanel() {
        return inputPanel;
    }

    public SimilarityMatrixPanel matrixPanel() {
        return matrixPanel;
    }

    public SuspiciousPairsPanel suspiciousPairsPanel() {
        return suspiciousPairsPanel;
    }

    public ProgressPanel progressPanel() {
        return progressPanel;
    }

    public ThreadStatusPanel threadStatusPanel() {
        return threadStatusPanel;
    }
}
