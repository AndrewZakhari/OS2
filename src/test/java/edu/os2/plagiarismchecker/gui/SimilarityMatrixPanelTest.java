package edu.os2.plagiarismchecker.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.List;

import org.junit.jupiter.api.Test;

class SimilarityMatrixPanelTest {

    @Test
    void rendersComparedSuspiciousCellsAndKeepsUncomparedCellsNeutral() {
        SimilarityMatrixPanel panel = new SimilarityMatrixPanel();
        double[][] matrix = {
                {0.0, Double.NaN},
                {Double.NaN, 0.0}
        };
        panel.setMatrix(matrix, List.of("Team One", "Team Two"));
        matrix[0][1] = 90.0;
        panel.setCell(0, 1, 80.0, true);

        Dimension size = panel.getPreferredSize();
        panel.setSize(size);
        BufferedImage image = new BufferedImage(size.width, size.height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        panel.paint(graphics);
        graphics.dispose();

        int firstCellX = 12 + 150;
        int firstCellY = 12 + 150;
        assertEquals(
                new Color(235, 105, 85).getRGB(),
                image.getRGB(firstCellX + 48 + 4, firstCellY + 4));
        assertEquals(new Color(246, 246, 246).getRGB(), image.getRGB(firstCellX + 4, firstCellY + 48 + 4));
    }

    @Test
    void rejectsNonSquareMatrices() {
        SimilarityMatrixPanel panel = new SimilarityMatrixPanel();
        assertThrows(IllegalArgumentException.class,
                () -> panel.setMatrix(new double[][] {{0.0, 50.0}}, List.of("Team One", "Team Two")));
    }
}
