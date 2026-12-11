package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import edu.os2.plagiarismchecker.model.WorkerStatus;

/**
 * Live worker activity table.
 * OWNER: Nouran (GUI share with Nada).
 *
 * Columns: Thread | Activity | Elapsed (ms).
 */
public final class ThreadStatusPanel extends JPanel {

    private final DefaultTableModel tableModel;
    private final JTable table;

    public ThreadStatusPanel() {
        super(new BorderLayout());

        setBorder(
                BorderFactory.createTitledBorder("Thread Status"));

        tableModel = new DefaultTableModel(
                new Object[] {
                        "Thread",
                        "Activity",
                        "Elapsed (ms)"
                },
                0) {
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
                BorderLayout.CENTER);
    }

    /**
     * Replaces the table rows with the latest worker statuses.
     */
    public void setStatuses(List<WorkerStatus> statuses) {

        // Copy statuses before sorting.
        List<WorkerStatus> sortedStatuses = new ArrayList<>();

        if (statuses != null) {
            for (WorkerStatus status : statuses) {
                if (status != null) {
                    sortedStatuses.add(status);
                }
            }
        }

        // Sort by worker ID.
        sortedStatuses.sort(
                Comparator.comparingInt(
                        WorkerStatus::workerId));

        // Clear previous rows.
        tableModel.setRowCount(0);

        // Display the latest status of each thread.
        for (WorkerStatus status : sortedStatuses) {

            tableModel.addRow(new Object[] {

                    // Worker IDs are already 1-based.
                    "Thread " + status.workerId(),

                    status.activity(),

                    status.elapsedMillis()
            });
        }
    }
}