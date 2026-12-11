package edu.os2.plagiarismchecker.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.ToolTipManager;

public class SimilarityMatrixPanel extends JPanel {

    private static final int CELL_SIZE = 48;
    private static final int LABEL_WIDTH = 145;
    private static final int HEADER_HEIGHT = 125;
    private static final int PADDING = 15;

    private double[][] matrix = new double[0][0];

    private boolean[][] compared = new boolean[0][0];

    private boolean[][] suspicious = new boolean[0][0];

    private List<String> submissionNames = new ArrayList<>();

    public SimilarityMatrixPanel() {
        setBackground(Color.WHITE);
        setToolTipText("");

        ToolTipManager.sharedInstance().registerComponent(this);
    }

    public void setMatrix(
            double[][] matrix,
            List<String> submissionNames
    ) {
        int size = submissionNames.size();

        this.matrix = new double[size][size];
        this.compared = new boolean[size][size];
        this.suspicious = new boolean[size][size];

        this.submissionNames = new ArrayList<>(submissionNames);

        if (matrix != null) {
            int rows = Math.min(size, matrix.length);

            for (int row = 0; row < rows; row++) {
                if (matrix[row] == null) {
                    continue;
                }

                int columns = Math.min(size, matrix[row].length);

                for (int col = 0; col < columns; col++) {
                    this.matrix[row][col] = matrix[row][col];
                }
            }
        }

        updatePreferredSize();
        revalidate();
        repaint();
    }

    public void setCell(
            int row,
            int col,
            double percent,
            boolean isSuspicious
    ) {
        if (row < 0 || col < 0
                || row >= matrix.length
                || col >= matrix.length) {
            return;
        }

        // Update both directions because the matrix is symmetric.
        matrix[row][col] = percent;
        matrix[col][row] = percent;

        compared[row][col] = true;
        compared[col][row] = true;

        suspicious[row][col] = isSuspicious;
        suspicious[col][row] = isSuspicious;

        repaint();
    }

    private void updatePreferredSize() {
        int size = submissionNames.size();

        int width = LABEL_WIDTH + PADDING * 2 + size * CELL_SIZE;
        int height = HEADER_HEIGHT + PADDING * 2 + size * CELL_SIZE;

        setPreferredSize(new Dimension(width, height));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        int size = submissionNames.size();

        if (size == 0) {
            g2.setColor(Color.GRAY);
            g2.drawString(
                    "No submissions loaded yet.",
                    25,
                    35
            );

            g2.dispose();
            return;
        }

        drawColumnLabels(g2, size);
        drawRows(g2, size);

        g2.dispose();
    }

    private void drawColumnLabels(Graphics2D g2, int size) {
        g2.setFont(new Font("SansSerif", Font.BOLD, 11));

        for (int col = 0; col < size; col++) {
            String name = submissionNames.get(col);

            int x = LABEL_WIDTH + PADDING + col * CELL_SIZE;
            int y = HEADER_HEIGHT;

            Graphics2D rotated = (Graphics2D) g2.create();

            rotated.rotate(
                    -Math.PI / 2,
                    x + CELL_SIZE / 2.0,
                    y
            );

            FontMetrics metrics = rotated.getFontMetrics();

            int textWidth = metrics.stringWidth(name);

            rotated.setColor(Color.DARK_GRAY);

            rotated.drawString(
                    name,
                    (int) (x + CELL_SIZE / 2.0 - textWidth / 2.0),
                    y - 8
            );

            rotated.dispose();
        }
    }

    private void drawRows(Graphics2D g2, int size) {
        FontMetrics metrics;

        g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
        metrics = g2.getFontMetrics();

        for (int row = 0; row < size; row++) {
            String name = submissionNames.get(row);

            int y = HEADER_HEIGHT + PADDING + row * CELL_SIZE;

            g2.setColor(Color.DARK_GRAY);

            String displayedName = shortenName(
                    name,
                    LABEL_WIDTH - 15,
                    metrics
            );

            g2.drawString(
                    displayedName,
                    PADDING,
                    y + CELL_SIZE / 2 + 4
            );

            for (int col = 0; col < size; col++) {
                int x = LABEL_WIDTH + PADDING + col * CELL_SIZE;

                drawCell(g2, row, col, x, y);
            }
        }
    }

    private void drawCell(
            Graphics2D g2,
            int row,
            int col,
            int x,
            int y
    ) {
        Color background;

        if (row == col) {
            background = new Color(225, 225, 225);
        } else if (!compared[row][col]) {
            background = new Color(248, 248, 248);
        } else if (suspicious[row][col]) {
            background = new Color(255, 150, 150);
        } else {
            background = getSimilarityColor(matrix[row][col]);
        }

        g2.setColor(background);

        g2.fillRect(
                x,
                y,
                CELL_SIZE,
                CELL_SIZE
        );

        g2.setColor(Color.LIGHT_GRAY);

        g2.drawRect(
                x,
                y,
                CELL_SIZE,
                CELL_SIZE
        );

        if (compared[row][col] && row != col) {
            g2.setColor(Color.BLACK);

            String value = String.format(
                    "%.1f",
                    matrix[row][col]
            );

            FontMetrics metrics = g2.getFontMetrics();

            int textWidth = metrics.stringWidth(value);

            g2.drawString(
                    value,
                    x + (CELL_SIZE - textWidth) / 2,
                    y + CELL_SIZE / 2 + 4
            );
        }

        if (suspicious[row][col] && row != col) {
            g2.setColor(new Color(170, 0, 0));
            g2.drawRect(x + 2, y + 2, CELL_SIZE - 4, CELL_SIZE - 4);
        }
    }

    private Color getSimilarityColor(double percent) {
        double factor = Math.max(0, Math.min(100, percent)) / 100.0;

        int red = (int) (245 - factor * 35);
        int green = (int) (245 - factor * 125);
        int blue = (int) (245 - factor * 155);

        return new Color(red, green, blue);
    }

    private String shortenName(
            String name,
            int maxWidth,
            FontMetrics metrics
    ) {
        if (metrics.stringWidth(name) <= maxWidth) {
            return name;
        }

        String shortened = name;

        while (!shortened.isEmpty()
                && metrics.stringWidth(shortened + "...") > maxWidth) {
            shortened = shortened.substring(0, shortened.length() - 1);
        }

        return shortened + "...";
    }

    @Override
    public String getToolTipText(MouseEvent event) {
        int col = (event.getX() - LABEL_WIDTH - PADDING) / CELL_SIZE;

        int row = (event.getY() - HEADER_HEIGHT - PADDING) / CELL_SIZE;

        if (row < 0 || col < 0
                || row >= submissionNames.size()
                || col >= submissionNames.size()) {
            return null;
        }

        if (row == col) {
            return submissionNames.get(row);
        }

        if (!compared[row][col]) {
            return submissionNames.get(row)
                    + " vs "
                    + submissionNames.get(col)
                    + " - Not compared yet";
        }

        return submissionNames.get(row)
                + " vs "
                + submissionNames.get(col)
                + " - Similarity: "
                + String.format("%.2f%%", matrix[row][col])
                + (suspicious[row][col] ? " - Suspicious" : "");
    }
}