package edu.os2.plagiarismchecker.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.Component;
import java.awt.Container;
import java.util.Arrays;

import javax.swing.JLabel;
import javax.swing.JProgressBar;

import org.junit.jupiter.api.Test;

class ProgressPanelTest {

    @Test
    void updatesProgressAndRejectsInvalidCounts() {
        ProgressPanel panel = new ProgressPanel();
        panel.setProgress(3, 4);

        JProgressBar progressBar = Arrays.stream(panel.getComponents())
                .filter(JProgressBar.class::isInstance)
                .map(JProgressBar.class::cast)
                .findFirst()
                .orElseThrow();

        assertEquals(75, progressBar.getValue());
        assertEquals("3 / 4", progressBar.getString());
        assertThrows(IllegalArgumentException.class, () -> panel.setProgress(5, 4));
    }

    @Test
    void acceptsPhaseAndElapsedTimeAndRejectsNegativeElapsedTime() {
        ProgressPanel panel = new ProgressPanel();
        panel.setPhase("Comparison");
        panel.setElapsedMillis(3_723_004);

        assertEquals("Comparison", findLabel(panel, "Comparison"));
        assertEquals("Elapsed: 01:02:03.004", findLabel(panel, "Elapsed:"));
        assertThrows(IllegalArgumentException.class, () -> panel.setElapsedMillis(-1));
    }

    private static String findLabel(Container container, String prefix) {
        for (Component component : container.getComponents()) {
            if (component instanceof JLabel label && label.getText().startsWith(prefix)) {
                return label.getText();
            }
            if (component instanceof Container child) {
                String text = findLabel(child, prefix);
                if (text != null) {
                    return text;
                }
            }
        }
        return null;
    }
}
