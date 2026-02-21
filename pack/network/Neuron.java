package pack.network;

class Neuron {
    static final double ETA = 0.001;
    static final double ALPHA = 0.01;

    final Connection[] dendrons;
    double error;
    double gradient;
    double output;

    public Neuron() {
        this(null);
    }

    public Neuron(final Neuron[] layer) {
        if (layer == null) {
            dendrons = new Connection[0];
        }
        else {
            dendrons = new Connection[layer.length];
            for (int i = 0; i < layer.length; i++) {
                dendrons[i] = new Connection(layer[i]);
            }
        }
    }

    void addError(double err) {
        error += err;
    }

    static double sigmoid(double x) {
        return 1 / (1 + Math.exp(-x));
    }

    static double sigmoidPrime(double x) {
        return x * (1 - x);
    }

    void setError(double err) {
        error = err;
    }

    void setOutput(double out) {
        output = out;
    }    

    double getOutput() {
        return output;
    }

    void feedForward() {
        if (dendrons.length == 0) return;
        output = 0;
        for (Connection dendron: dendrons) {
            output += dendron.neuron.getOutput() * dendron.weight;
        }
        output = sigmoid(output);
    }

    void backPropagate() {
        gradient = error * sigmoidPrime(output);
        for (Connection dendron: dendrons) {
            dendron.deltaWeight = Neuron.ETA * (dendron.neuron.output * gradient) + Neuron.ALPHA * dendron.deltaWeight;
            dendron.weight += dendron.deltaWeight;
            dendron.neuron.addError(dendron.deltaWeight * gradient);
        }
        error = 0;
    }
}