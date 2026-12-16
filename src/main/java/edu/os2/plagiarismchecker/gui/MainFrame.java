package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;

public class MainFrame extends JFrame {

    private final InputPanel inputPanel = new InputPanel();
    private final SimilarityMatrixPanel matrixPanel = new SimilarityMatrixPanel();
    private final SuspiciousPairsPanel suspiciousPairsPanel =
            new SuspiciousPairsPanel();
    private final ProgressPanel progressPanel = new ProgressPanel();
    private final ThreadStatusPanel threadStatusPanel =
            new ThreadStatusPanel();

    public MainFrame() {
        setTitle("OS2 Plagiarism Checker - Project #6");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        add(inputPanel, BorderLayout.NORTH);

        JScrollPane matrixScrollPane = new JScrollPane(matrixPanel);
        matrixScrollPane.setPreferredSize(new Dimension(650, 450));

        JSplitPane rightSplitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                suspiciousPairsPanel,
                threadStatusPanel
        );

        rightSplitPane.setResizeWeight(0.65);
        rightSplitPane.setDividerLocation(280);

        JSplitPane mainSplitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                matrixScrollPane,
                rightSplitPane
        );

        mainSplitPane.setResizeWeight(0.68);
        mainSplitPane.setDividerLocation(700);

        add(mainSplitPane, BorderLayout.CENTER);

        add(progressPanel, BorderLayout.SOUTH);

        setMinimumSize(new Dimension(950, 600));
        setSize(1250, 750);
        setLocationRelativeTo(null);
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
