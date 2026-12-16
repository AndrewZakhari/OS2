package edu.os2.plagiarismchecker.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import edu.os2.plagiarismchecker.config.AppConfig;
import edu.os2.plagiarismchecker.exception.InvalidConfigurationException;

public final class InputPanel extends JPanel {

    private final JTextField directoryField;
    private final JButton browseButton;
    private final JSpinner thresholdSpinner;
    private final JSpinner threadSpinner;
    private final JButton startButton;

    private Runnable startAction;

    public InputPanel() {
        super(new BorderLayout(10, 10));

        AppConfig config;

        try {
            config = AppConfig.load();
        } catch (InvalidConfigurationException ex) {
            throw new IllegalStateException(
                    "Could not load application configuration.", ex
            );
        }

        setBorder(BorderFactory.createTitledBorder("Checker Inputs"));

        directoryField = new JTextField(
                config.submissionDirectory().toString(), 25
        );

        browseButton = new JButton("Browse...");

        thresholdSpinner = new JSpinner(
                new SpinnerNumberModel(
                        config.similarityThreshold(),
                        0.0,
                        100.0,
                        1.0
                )
        );

        threadSpinner = new JSpinner(
                new SpinnerNumberModel(
                        config.threadCount(),
                        1,
                        AppConfig.defaultThreadCount(),
                        1
                )
        );

        startButton = new JButton("Start Checking");

        buildLayout();

        browseButton.addActionListener(e -> chooseDirectory());

        startButton.addActionListener(e -> handleStart());
    }

    private void buildLayout() {

        JPanel fieldsPanel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        fieldsPanel.add(new JLabel("Submissions Directory:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        fieldsPanel.add(directoryField, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        fieldsPanel.add(browseButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        fieldsPanel.add(new JLabel("Similarity Threshold (%):"), gbc);

        gbc.gridx = 1;
        fieldsPanel.add(thresholdSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        fieldsPanel.add(new JLabel("Worker Threads:"), gbc);

        gbc.gridx = 1;
        fieldsPanel.add(threadSpinner, gbc);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttonPanel.add(startButton);

        add(fieldsPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void chooseDirectory() {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Select Submissions Directory");

        chooser.setFileSelectionMode(
                JFileChooser.DIRECTORIES_ONLY
        );

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            Path selectedPath =
                    chooser.getSelectedFile().toPath();

            directoryField.setText(selectedPath.toString());
        }
    }

    public Path getDirectory() {

        String path = directoryField.getText().trim();

        if (path.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please select a submissions directory."
            );
        }

        Path directory;

        try {
            directory = Path.of(path);
        } catch (java.nio.file.InvalidPathException ex) {
            throw new IllegalArgumentException(
                    "Invalid directory path."
            );
        }

        if (!Files.isDirectory(directory)
                || !Files.isReadable(directory)) {

            throw new IllegalArgumentException(
                    "Directory does not exist or cannot be read."
            );
        }

        return directory;
    }

    public double getThreshold() {

        return ((Number) thresholdSpinner.getValue())
                .doubleValue();
    }

    public int getThreadCount() {

        int threads = ((Number) threadSpinner.getValue())
                .intValue();

        if (threads < 1 || threads > AppConfig.defaultThreadCount()) {
            throw new IllegalArgumentException(
                    "Worker threads must be between 1 and "
                            + AppConfig.defaultThreadCount()
                            + "."
            );
        }

        return threads;
    }

    public void setStartAction(Runnable action) {

        this.startAction = action;
    }

    public void setRunning(boolean running) {

        directoryField.setEnabled(!running);
        browseButton.setEnabled(!running);
        thresholdSpinner.setEnabled(!running);
        threadSpinner.setEnabled(!running);
        startButton.setEnabled(!running);
    }

    private void handleStart() {

        try {

            getDirectory();

            if (startAction != null) {
                startAction.run();
            }

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid Input",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}
