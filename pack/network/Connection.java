package pack.network;

import pack.Origin;

class Connection {
    final Neuron neuron;
    double weight;
    double deltaWeight;

    public Connection(Neuron neuron) {
        this.neuron = neuron;

        weight = Origin.random.nextGaussian();
        deltaWeight = 0;
    }
    
}