package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.JTable;

/**
 * Table of suspicious pairs sorted by descending similarity. OWNER: Nouran (GUI share with Nada).
 * Columns: Team A | Team B | Similarity %.
 */
public final class SuspiciousPairsPanel extends JPanel {

    private final JTable table = new JTable();

    public SuspiciousPairsPanel() {
        super(new BorderLayout());
        // TODO(Nouran): wrap table in JScrollPane, set a DefaultTableModel with the three columns.
    }

    /** Replace table rows with the sorted suspicious results. TODO(Nouran): implement. */
    public void setResults(List<edu.os2.plagiarismchecker.model.SimilarityResult> results) {
        throw new UnsupportedOperationException("TODO(Nouran): implement SuspiciousPairsPanel.setResults()");
    }
}
