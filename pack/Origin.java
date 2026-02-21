package pack;

import java.util.Random;
import pack.network.Network;
import pack.data.Data;
import java.util.Map;
import java.io.IOException;

public class Origin {
    public static final Random random = new Random();
    
    public static void main(String[] args) throws IOException {
        int shape = 8 * 8;
        int output = 10;
        int i = 0;
        Network net = new Network(shape, 25, 15, output);
        Map<Double, Double[][]> data = Data.loadData();
        while (true) {
            Double[][][] test = Data.generateTest(data);
            double err = 0;
            for (Double[][] entry: test) {
                net.setInput(entry[0]);
                net.feedForward();
                net.backPropagate(entry[1]);
                err += net.getError(entry[1]);
            }
            if (i % 10_000 == 0) {
                System.out.println("Error: " + err);
                System.out.println("Questions: " + test.length);
                System.out.println("Average: " + err / test.length);
            }
            i++;
        }
    }
}