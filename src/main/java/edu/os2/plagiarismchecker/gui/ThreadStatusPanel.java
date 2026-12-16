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

import edu.os2.plagiarismchecker.model.WorkerStatus;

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

    public void setStatuses(List<WorkerStatus> statuses) {

        List<WorkerStatus> sortedStatuses = new ArrayList<>();

        if (statuses != null) {
            for (WorkerStatus status : statuses) {
                if (status != null) {
                    sortedStatuses.add(status);
                }
            }
        }

        sortedStatuses.sort(
                Comparator.comparingInt(
                        WorkerStatus::workerId));

        tableModel.setRowCount(0);

        for (WorkerStatus status : sortedStatuses) {

            tableModel.addRow(new Object[] {

                    "Thread " + status.workerId(),

                    status.activity(),

                    String.format(Locale.ROOT, "%.3f", status.elapsedMicros() / 1000.0)
            });
        }
    }
}
