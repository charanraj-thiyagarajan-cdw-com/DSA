package dp;

public class knapsack01 {
    public static void main(String[] args) {

        int[] wt1 = {2, 3, 4};
        int[] val1 = {4, 5, 6};
        int W1 = 5;
        System.out.println(knapsack(wt1, val1, W1, wt1.length - 1)); // 9

        int[] wt2 = {5, 4, 6};
        int[] val2 = {10, 40, 30};
        int W2 = 6;
        System.out.println(knapsackDP(wt2, val2, W2)); // 40
    }

    static int knapsack(int[] wt, int[] val, int W, int i) {

        // Base case
        if (i < 0 || W == 0) {
            return 0;
        }

        // If item doesn't fit, skip it
        if (wt[i] > W) {
            return knapsack(wt, val, W, i - 1);
        }

        // Choice: take or not take
        int take = val[i] + knapsack(wt, val, W - wt[i], i - 1);
        int notTake = knapsack(wt, val, W, i - 1);

        return Math.max(take, notTake);
    }

    static int knapsackDP(int[] wt, int[] val, int W) {

        int n = wt.length;
        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= W; w++) {

                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(
                            dp[i - 1][w],
                            val[i - 1] + dp[i - 1][w - wt[i - 1]]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        return dp[n][W];
    }
}
