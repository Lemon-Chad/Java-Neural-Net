package pack.data;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import java.util.Map;
import java.util.HashMap;

public class Data {
    public static Map<Double, Double[][]> loadData() throws IOException {
        Map<Double, Double[][]> data = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("dump.txt"))) {
            String line;
            Double i = 0.0;
            while ((line = br.readLine()) != null) {
                String[] sections = line.split("-");
                Double[][] images = new Double[5][64];
                for (int j = 0; j < 5; j++) for (int k = 0; k < 64; k++) {
                    char c = sections[j].charAt(k);
                    images[j][k] = c == 'x' ? 1.0 : 0.0;
                }
                data.put(i, images);
                i++;
            }
        }
        return data;
    }

    public static Double[][][] generateTest(Map<Double, Double[][]> data) {
        Double[][][] test = new Double[50][2][];
        int q = 0;
        for (Map.Entry<Double, Double[][]> entry: data.entrySet()) {
            for (int i = 0; i < 5; i++) {
                Double[] question = entry.getValue()[(int) Math.round((entry.getValue().length - 1) * Math.random())];
                Double[] answer = new Double[10];
                for (int j = 0; j < 10; j++) answer[j] = 0.0;
                answer[entry.getKey().intValue()] = 1.0;
                test[q][0] = question;
                test[q][1] = answer;
                q++;
            }
            
        }
        return test;
    }
}