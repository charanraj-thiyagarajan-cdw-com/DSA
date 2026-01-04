package dp;

public class subsetsum {

    static boolean subsetSumRecursive(int[] arr, int target, int i) {

        // Base cases
        if (target == 0) {
            return true;
        }
        if (i < 0) {
            return false;
        }

        // If element is bigger than target, skip it
        if (arr[i] > target) {
            return subsetSumRecursive(arr, target, i - 1);
        }

        // Choice: include or exclude
        return subsetSumRecursive(arr, target - arr[i], i - 1)
                || subsetSumRecursive(arr, target, i - 1);
    }

    static boolean subsetSumDP(int[] arr, int target) {

        int n = arr.length;
        boolean[][] dp = new boolean[n + 1][target + 1];

        // Sum 0 is always possible
        for (int i = 0; i <= n; i++) {
            dp[i][0] = true;
        }

        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= target; s++) {

                if (arr[i - 1] <= s) {
                    dp[i][s] = dp[i - 1][s]
                            || dp[i - 1][s - arr[i - 1]];
                } else {
                    dp[i][s] = dp[i - 1][s];
                }
            }
        }

        return dp[n][target];
    }

    public static void main(String[] args) {

        int[] arr1 = {3, 34, 4, 12, 5, 2};
        System.out.println(subsetSumDP(arr1, 9)); // true

        int[] arr2 = {1, 2, 3};
        System.out.println(subsetSumRecursive(arr2, 7, arr2.length - 1)); // false

    }
}
