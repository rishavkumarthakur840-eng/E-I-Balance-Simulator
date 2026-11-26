package eiBalanceSimulator;

import java.util.ArrayList;

enum NeuronType { EXCITATORY,INHIBITORY}


class Neuron {

    int id;
    NeuronType type;

    double membranePotential = 0;
    double threshold = 10;
    double resetPotential = 0;

    boolean isFiring = false;
    int firingCount = 0;
    
    Neuron(int id, NeuronType type) {
        this.id = id;
        this.type = type;
    }

    // Receive a signal
    void receiveSignal(double signal) {
        membranePotential += signal;
    }

    // Check whether neuron fires
    void checkFiring() {

    	  if (membranePotential >= threshold) {

    	        isFiring = true;
    	        firingCount++;

    	        membranePotential = resetPotential;

    	    } else {

    	        isFiring = false;

            
            
        }
    }
    
    void applyLeak(double leakRate) {
        membranePotential *= leakRate;
    }
    void displayNeuron() {

        System.out.println(
            "Neuron ID: " + id +
            " | Type: " + type +
            " | Potential: " + membranePotential +
            " | Firing: " + isFiring
        );
    }
}

class Connection {

    Neuron source;
    Neuron target;
    double weight;

    Connection(Neuron source, Neuron target, double weight) {
        this.source = source;
        this.target = target;
        this.weight = weight;
    }

    void displayConnection() {

        System.out.println(
            source.id + " -> " + target.id +
            " | Signal: " + weight
        );
    }
    
}

public class Main {

    public static void main(String[] args) {

        ArrayList<Neuron> neurons = new ArrayList<>();
        
        
        
        int excitatoryCount = 0;
        int inhibitoryCount = 0;
        
        
        
        
        // Creating 8 excitatory neurons
        
        
        for (int i = 1; i <= 8; i++) {
            neurons.add(
                new Neuron(i, NeuronType.EXCITATORY)
            );
        }

        
        
        
        
        // Creating 2 inhibitory neurons
        
        
        for (int i = 9; i <= 10; i++) {
            neurons.add(
                new Neuron(i, NeuronType.INHIBITORY)
            );
        }

        
    

double inhibitionStrength = 3.0;

ArrayList<Connection> connections = new ArrayList<>();


connections.add(
    new Connection(neurons.get(0), neurons.get(1), 15.0)
);


connections.add(
    new Connection(neurons.get(1), neurons.get(2), 4.0)
);


connections.add(
    new Connection(neurons.get(8), neurons.get(1), -inhibitionStrength)
);

    
    
     
     
     
     
     
     
        
        
        for (Neuron neuron : neurons) {

            if (neuron.type == NeuronType.EXCITATORY) {
                excitatoryCount++;
            }
            else if (neuron.type == NeuronType.INHIBITORY) {
                inhibitoryCount++;
            }

        }
        
        
        
        
        
        int totalNeurons = neurons.size();

        double excitatoryPercentage =
                (excitatoryCount * 100.0) / totalNeurons;

        double inhibitoryPercentage =
                (inhibitoryCount * 100.0) / totalNeurons;
        
        
        // Display all neurons
        
        
        
       

        System.out.println("----------------------");
        System.out.println("Total neurons: " + neurons.size());
        
        
        System.out.println("\n--- NEURON STATISTICS ---");

        System.out.println("Total Neurons: " + totalNeurons);

        System.out.println("Excitatory Neurons: " + excitatoryCount);
        System.out.println("Inhibitory Neurons: " + inhibitoryCount);

        System.out.println("Excitatory Percentage: " +
                excitatoryPercentage + "%");

        System.out.println("Inhibitory Percentage: " +
                inhibitoryPercentage + "%");
        
      // Display connections
     // Display connections

        System.out.println("\n--- NEURAL CONNECTIONS ---");

        for (Connection connection : connections) {

            connection.displayConnection();

        }

        // Calculate total signal received by Neuron 2

        double totalSignal = 0;

        for (Connection c : connections) {

            if (c.target.id == 2) {

                totalSignal += c.weight;

            }

        }

        // Display total signal once

        System.out.println("\nTotal signal received by Neuron 2: "
                + totalSignal);
        
        
        System.out.println("\n--- PHASE 5: NEURAL ACTIVITY SIMULATION ---");

     // Simulation settings
     int simulationSteps = 50;
     double leakRate = 0.5;

     // Select input neurons
     Neuron excitatoryInput = neurons.get(0);
     Neuron inhibitoryInput = neurons.get(8);

     // Receiving neurons
     Neuron targetNeuron = neurons.get(1);
     Neuron nextNeuron = neurons.get(2);

     // Repeat simulation
     for (int step = 1; step <= simulationSteps; step++) {

         // 1. Apply membrane leakage
         for (Neuron neuron : neurons) {
             neuron.applyLeak(leakRate);
         }

         // 2. External stimulation
         excitatoryInput.receiveSignal(15.0);
         inhibitoryInput.receiveSignal(10.0);

         // 3. Check input neuron firing
         excitatoryInput.checkFiring();
         inhibitoryInput.checkFiring();

         // 4. Transmit signals to target neuron
         for (Connection connection : connections) {

             if (connection.source.isFiring &&
                 connection.target == targetNeuron) {

                 connection.target.receiveSignal(connection.weight);
             }
         }

         // 5. Check target neuron firing
         targetNeuron.checkFiring();

         // 6. Transmit signals from target to next neuron
         for (Connection connection : connections) {

             if (connection.source == targetNeuron &&
                 connection.source.isFiring) {

                 connection.target.receiveSignal(connection.weight);
             }
         }

         // 7. Check next neuron firing
         nextNeuron.checkFiring();
     }

     // 8. Display firing statistics
     System.out.println("\n--- FIRING RATE ANALYSIS ---");

     for (Neuron neuron : neurons) {

         double firingRate =
             (neuron.firingCount * 100.0) / simulationSteps;

         System.out.println(
             "Neuron " + neuron.id +
             " | Spikes: " + neuron.firingCount +
             " | Firing Rate: " + firingRate + "%"
         );
     }

     // 9. Display final neuron states
     System.out.println("\n--- FINAL NEURON STATES ---");

     for (Neuron neuron : neurons) {
         neuron.displayNeuron();
     }
     
     
        }
    }



