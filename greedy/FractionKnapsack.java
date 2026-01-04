package greedy;

import java.util.*;

public class FractionKnapsack {

    public static void main(String[] args) {

        int[] values1 = { 10, 20, 30 };
        int[] weights1 = { 2, 4, 6 };
        int W1 = 12;
        System.out.println(maxValue(values1, weights1, W1)); // 60.0

        int[] values2 = { 100 };
        int[] weights2 = { 50 };
        int W2 = 10;
        System.out.println(maxValue(values2, weights2, W2)); // 20.0
    }

    static double maxValue(int[] values, int[] weights, int W) {
        int n = values.length;
        double[][] items = new double[n][3];

        for (int i = 0; i < n; i++) {
            items[i][0] = values[i];
            items[i][1] = weights[i];
            items[i][2] = (double) values[i] / weights[i];
        }

        Arrays.sort(items, (a, b) -> Double.compare(b[2], a[2]));

        double totalValue = 0.0;
        int remainingWeight = W;

        for (double[] item : items) {
            if (remainingWeight == 0)
                break;

            if (item[1] <= remainingWeight) {
                totalValue += item[0];
                remainingWeight -= (int) item[1];
            } else {
                totalValue += item[2] * remainingWeight;
                remainingWeight = 0;
            }
        }

        return totalValue;
    }
}
