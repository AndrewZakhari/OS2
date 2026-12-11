
package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import edu.os2.plagiarismchecker.model.SimilarityResult;

/**
 * Table of suspicious pairs sorted by descending similarity.
 * OWNER: Nouran (GUI share with Nada).
 *
 * Columns: Team A | Team B | Similarity %.
 */
public final class SuspiciousPairsPanel extends JPanel {

    private final DefaultTableModel tableModel;

    private final JTable table;

    public SuspiciousPairsPanel() {
        super(new BorderLayout());

        setBorder(
                BorderFactory.createTitledBorder("Suspicious Pairs")
        );

        tableModel = new DefaultTableModel(
                new Object[]{
                    "Team A",
                    "Team B",
                    "Similarity %"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        table.setRowHeight(25);
        table.setFillsViewportHeight(true);

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );
    }

    /**
     * Replaces the table rows with suspicious results.
     * Results are sorted from highest to lowest similarity.
     */
    public void setResults(List<SimilarityResult> results) {

        // Keep only suspicious results.
        List<SimilarityResult> sortedResults =
                new ArrayList<>();

        if (results != null) {

            for (SimilarityResult result : results) {

                if (result != null && result.suspicious()) {
                    sortedResults.add(result);
                }
            }
        }

        // Sort by similarity percentage descending.
        sortedResults.sort(
                Comparator.comparingDouble(
                        SimilarityResult::similarityPercent
                ).reversed()
        );

        // Remove previous rows.
        tableModel.setRowCount(0);

        // Add the new results.
        for (SimilarityResult result : sortedResults) {

            tableModel.addRow(new Object[]{

                "Team " + (result.leftIndex() + 1),

                "Team " + (result.rightIndex() + 1),

                String.format(
                        Locale.ROOT,
                        "%.2f%%",
                        result.similarityPercent()
                )
            });
        }
    }
}
