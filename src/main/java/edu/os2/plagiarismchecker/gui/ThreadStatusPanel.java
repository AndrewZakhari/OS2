package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.JTable;

/**
 * Live "Thread N: comparing Team A vs Team B" list/table. OWNER: Nouran (GUI share with Nada).
 */
public final class ThreadStatusPanel extends JPanel {

    private final JTable table = new JTable();

    public ThreadStatusPanel() {
        super(new BorderLayout());
        // TODO(Nouran): wrap table in JScrollPane with columns Thread | Activity | Elapsed (ms).
    }

    /** Replace rows with a snapshot of worker statuses. TODO(Nouran): implement. */
    public void setStatuses(List<edu.os2.plagiarismchecker.model.WorkerStatus> statuses) {
        throw new UnsupportedOperationException("TODO(Nouran): implement ThreadStatusPanel.setStatuses()");
    }
}
