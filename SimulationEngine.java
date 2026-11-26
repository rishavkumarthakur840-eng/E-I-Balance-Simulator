package eiBalanceSimulator;

import java.util.ArrayList;

public class SimulationEngine {
	private double[] firingRates = new double[10];
    public String runSimulation(double inhibitionStrength) {

        ArrayList<Neuron> neurons = new ArrayList<>();

        // Create 8 excitatory neurons
        for (int i = 1; i <= 8; i++) {
            neurons.add(new Neuron(i, NeuronType.EXCITATORY));
        }

        // Create 2 inhibitory neurons
        for (int i = 9; i <= 10; i++) {
            neurons.add(new Neuron(i, NeuronType.INHIBITORY));
        }

        // Create connections
        ArrayList<Connection> connections = new ArrayList<>();

        connections.add(new Connection(
            neurons.get(0), neurons.get(1), 15.0
        ));

        connections.add(new Connection(
            neurons.get(1), neurons.get(2), 4.0
        ));

        connections.add(new Connection(
            neurons.get(8), neurons.get(1), -inhibitionStrength
        ));

        // Simulation settings
        int simulationSteps = 50;
        double leakRate = 0.5;

        Neuron excitatoryInput = neurons.get(0);
        Neuron inhibitoryInput = neurons.get(8);

        Neuron targetNeuron = neurons.get(1);
        Neuron nextNeuron = neurons.get(2);

        // Run simulation
        for (int step = 1; step <= simulationSteps; step++) {

            for (Neuron neuron : neurons) {
                neuron.applyLeak(leakRate);
            }

            excitatoryInput.receiveSignal(15.0);
            inhibitoryInput.receiveSignal(10.0);

            excitatoryInput.checkFiring();
            inhibitoryInput.checkFiring();

            for (Connection connection : connections) {
                if (connection.source.isFiring &&
                    connection.target == targetNeuron) {

                    connection.target.receiveSignal(connection.weight);
                }
            }

            targetNeuron.checkFiring();

            for (Connection connection : connections) {
                if (connection.source == targetNeuron &&
                    connection.source.isFiring) {

                    connection.target.receiveSignal(connection.weight);
                }
            }

            nextNeuron.checkFiring();
        }

        // Generate results
        StringBuilder results = new StringBuilder();

        results.append("E-I BALANCE SIMULATION RESULTS\n");
        results.append("==============================\n\n");

        results.append("Inhibition Strength: ")
               .append(inhibitionStrength).append("\n");

        results.append("Simulation Steps: ")
               .append(simulationSteps).append("\n\n");

        results.append("NEURON FIRING RATES\n");
        results.append("------------------------------\n");
        for (int i = 0; i < neurons.size(); i++) {
        Neuron neuron = neurons.get(i);

        double firingRate =
            (neuron.firingCount * 100.0) / simulationSteps;

        firingRates[i] = firingRate;

        results.append("Neuron ")
               .append(neuron.id)
               .append(" | ")
               .append(neuron.type)
               .append(" | Spikes: ")
               .append(neuron.firingCount)
               .append(" | Rate: ")
               .append(firingRate)
               .append("%\n");
    }

        return results.toString();
    }
    public double[] getFiringRates() {
        return firingRates.clone();
    }
}