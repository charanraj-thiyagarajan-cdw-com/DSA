package array;

public class RangeQueries {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        int[][] queries = {
                { 0, 2 },
                { 1, 3 },
                { 2, 4 }
        };
        int[] prefix = new int[arr.length + 1];
        prefix[0] = 0;
        for (int i = 0; i < arr.length; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }
        for (int i = 0; i < queries.length; i++) {
            int L = queries[i][0];
            int R = queries[i][1];
            int ans = prefix[R + 1] - prefix[L];
            System.out.println("Sum(" + L + ", " + R + ") = " + ans);
        }
    }
}
