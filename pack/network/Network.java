package pack.network;

public class Network {
    final Neuron[][] layers;

    public Network(int... topology) {
        layers = new Neuron[topology.length][];
        for (int i = 0; i < topology.length; i++) {
            int layerSize = topology[i];
            layers[i] = new Neuron[layerSize + 1];
            for (int j = 0; j < layerSize; j++) {
                if (i == 0) {
                    layers[i][j] = new Neuron();
                }
                else {
                    layers[i][j] = new Neuron(layers[i - 1]);
                }
            }
            Neuron bias = new Neuron();
            bias.setOutput(1);
            layers[i][layerSize] = bias;
        }
    }

    public void setInput(Double... inputs) {
        for (int i = 0; i < inputs.length; i++) {
            layers[0][i].setOutput(inputs[i]);
        }
    }

    public double getError(Double... target) {
        double err = 0;
        for (int i = 0; i < target.length; i++) {
            double e = target[i] - layers[layers.length - 1][i].getOutput();
            err += e * e;
        }
        err /= target.length;
        return Math.sqrt(err);
    }

    public void feedForward() {
        for (int i = 1; i < layers.length; i++) {
            for (Neuron neuron: layers[i]) {
                neuron.feedForward();
            }
        }
    }

    public void backPropagate(Double... target) {
        for (int i = 0; i < target.length; i++) {
            layers[layers.length - 1][i].setError(target[i] - layers[layers.length - 1][i].getOutput());
        }
        for (int i = layers.length - 1; i >= 0; i--) {
            for (Neuron neuron: layers[i]) {
                neuron.backPropagate();
            }
        }
    }

    public double[] getResults() {
        double[] results = new double[layers[layers.length - 1].length - 1];
        for (int i = 0; i < results.length; i++) {
            results[i] = layers[layers.length - 1][i].getOutput();
        }
        return results;
    }

    public boolean[] getThresholdResults() {
        return getThresholdResults(0.5);
    }
    
    public boolean[] getThresholdResults(double threshold) {
        double[] res = getResults();
        boolean[] thresh = new boolean[res.length];
        for (int i = 0; i < thresh.length; i++) {
            thresh[i] = res[i] >= threshold;
        }
        return thresh;
    }

    public boolean[] getMaxResults() {
        double[] res = getResults();
        double max = Double.NEGATIVE_INFINITY;
        for (double x: res) max = Math.max(max, x);
        return getThresholdResults(max);
    }
}