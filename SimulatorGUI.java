package eiBalanceSimulator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SimulatorGUI {

    public SimulatorGUI() {

        JFrame frame = new JFrame("E-I Balance Simulator");
        frame.setSize(1000, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Main dashboard
        JPanel mainPanel = new JPanel(new BorderLayout(15, 20));
        mainPanel.setBorder(new EmptyBorder(25, 30, 25, 30));

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1));

        JLabel heading = new JLabel(
            "E-I BALANCE SIMULATOR",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel subtitle = new JLabel(
            "Neural Activity Monitoring Dashboard",
            SwingConstants.CENTER
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));

        header.add(heading);
        header.add(subtitle);

        // NEURON STATISTICS
        JPanel statistics = new JPanel(new GridLayout(1, 2, 20, 0));

        JLabel excitatoryLabel = new JLabel(
            "EXCITATORY NEURONS: 8",
            SwingConstants.CENTER
        );

        JLabel inhibitoryLabel = new JLabel(
            "INHIBITORY NEURONS: 2",
            SwingConstants.CENTER
        );

        excitatoryLabel.setFont(new Font("Arial", Font.BOLD, 16));
        inhibitoryLabel.setFont(new Font("Arial", Font.BOLD, 16));

        statistics.add(excitatoryLabel);
        statistics.add(inhibitoryLabel);

        // CONTROL PANEL
        JPanel controlPanel = new JPanel(new BorderLayout(10, 10));

        JLabel inhibitionLabel = new JLabel(
            "Inhibition Strength: 3",
            SwingConstants.CENTER
        );

        inhibitionLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JSlider inhibitionSlider = new JSlider(0, 20, 3);

        inhibitionSlider.setMajorTickSpacing(5);
        inhibitionSlider.setMinorTickSpacing(1);
        inhibitionSlider.setPaintTicks(true);
        inhibitionSlider.setPaintLabels(true);

        inhibitionSlider.addChangeListener(e -> {
            inhibitionLabel.setText(
                "Inhibition Strength: "
                + inhibitionSlider.getValue()
            );
        });

        controlPanel.add(inhibitionLabel, BorderLayout.NORTH);
        controlPanel.add(inhibitionSlider, BorderLayout.CENTER);

        // RESULTS AREA
        JTextArea resultArea = new JTextArea();

        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultArea.setText(
            "E-I Balance Simulator!\n\n"
            + "Adjust the inhibition strength and click "
            + "Run Simulation to view neural activity."
        );

        resultArea.setBorder(new EmptyBorder(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        FiringRateChart chart = new FiringRateChart();

        JPanel visualizationPanel =
            new JPanel(new GridLayout(1, 2, 15, 0));

        visualizationPanel.add(scrollPane);
        visualizationPanel.add(chart);

        // SIMULATION BUTTON
        JButton runButton = new JButton("RUN SIMULATION");

        runButton.setFont(new Font("Arial", Font.BOLD, 16));

        runButton.addActionListener(e -> {

            double inhibitionStrength = inhibitionSlider.getValue();

            SimulationEngine engine = new SimulationEngine();

            String results =
                engine.runSimulation(inhibitionStrength);

            resultArea.setText(results);
            resultArea.setCaretPosition(0);
            chart.setRates(engine.getFiringRates());
        });

        // CENTER CONTENT
        JPanel centerPanel = new JPanel(new BorderLayout(15, 20));

        JPanel upperPanel = new JPanel(new BorderLayout(10, 15));

        upperPanel.add(statistics, BorderLayout.NORTH);
        upperPanel.add(controlPanel, BorderLayout.CENTER);

        centerPanel.add(upperPanel, BorderLayout.NORTH);
        centerPanel.add(visualizationPanel, BorderLayout.CENTER);

        // Assemble dashboard
        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(runButton, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(SimulatorGUI::new);

    }
}