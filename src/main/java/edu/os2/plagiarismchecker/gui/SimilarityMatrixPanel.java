package edu.os2.plagiarismchecker.gui;

import java.awt.Graphics;
import java.util.List;

import javax.swing.JPanel;

/**
 * Renders the N×N similarity matrix as a colored grid; each cell is colored as soon as its pair
 * has been compared. OWNER: Nada.
 */
public final class SimilarityMatrixPanel extends JPanel {

    /**
     * Replace the displayed matrix (deep copy from Andrew's SimilarityMatrix.snapshot()) and the
     * team names used as row/column headers. TODO(Nada): implement.
     */
    public void setMatrix(double[][] matrix, List<String> submissionNames) {
        throw new UnsupportedOperationException("TODO(Nada): implement SimilarityMatrixPanel.setMatrix()");
    }

    /** Color a single cell as soon as its pair is compared. TODO(Nada): implement. */
    public void setCell(int row, int col, double percent, boolean suspicious) {
        throw new UnsupportedOperationException("TODO(Nada): implement SimilarityMatrixPanel.setCell()");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // TODO(Nada): draw headers and one colored square per cell (neutral = not compared,
        // shaded by percentage = compared, highlighted = suspicious).
    }
}
