package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;

public class ProgressPanel extends JPanel {

    private final JProgressBar progressBar = new JProgressBar(0, 100);

    private final JLabel phaseLabel =
            new JLabel("Phase: Waiting", SwingConstants.LEFT);

    private final JLabel elapsedLabel =
            new JLabel("Elapsed time: 0.00 seconds", SwingConstants.RIGHT);

    public ProgressPanel() {
        setLayout(new BorderLayout(8, 5));
        setBorder(BorderFactory.createTitledBorder("Execution Progress"));

        progressBar.setStringPainted(true);
        progressBar.setString("Waiting...");
        progressBar.setValue(0);

        JPanel informationPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        informationPanel.add(phaseLabel);
        informationPanel.add(elapsedLabel);

        add(progressBar, BorderLayout.CENTER);
        add(informationPanel, BorderLayout.SOUTH);
    }

    public void setProgress(int compared, int total) {
        int percentage;

        if (total <= 0) {
            percentage = 100;
        } else {
            percentage = (int) Math.round(
                    (compared * 100.0) / total
            );
        }

        percentage = Math.max(0, Math.min(100, percentage));

        progressBar.setValue(percentage);
        progressBar.setString(compared + " / " + total
                + " (" + percentage + "%)");
    }

    public void setElapsedMillis(long millis) {
        double seconds = millis / 1000.0;

        elapsedLabel.setText(
                String.format("Elapsed time: %.2f seconds", seconds)
        );
    }

    public void setPhase(String phase) {
        phaseLabel.setText("Phase: " + phase);
    }
}
