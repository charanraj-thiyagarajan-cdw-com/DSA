package dp;

public class lcs {

    static int lcsRecursive(String s1, String s2, int i, int j) {

        if (i == 0 || j == 0) {
            return 0;
        }

        if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
            return 1 + lcsRecursive(s1, s2, i - 1, j - 1);
        } else {
            return Math.max(
                    lcsRecursive(s1, s2, i - 1, j),
                    lcsRecursive(s1, s2, i, j - 1)
            );
        }
    }

    static int lcsDP(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(
                            dp[i - 1][j],
                            dp[i][j - 1]
                    );
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {

        String s1 = "abcde";
        String s2 = "ace";

        System.out.println("LCS Recursive: " +
                lcsRecursive(s1, s2, s1.length(), s2.length())); // 3

        System.out.println("LCS DP: " +
                lcsDP(s1, s2)); // 3
    }
}

