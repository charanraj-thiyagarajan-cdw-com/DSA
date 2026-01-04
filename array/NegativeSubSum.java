package array;

import java.util.HashMap;
import java.util.Map;

public class NegativeSubSum {
    public static void main(String[] args) {
        int[] arr = { 1, -1, 5, -2, 3 };
        int k = 3;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (sum == k)
                    count++;
            }
        }
        System.out.println("Number of subarrays with sum " + k + " is: " + count);
        Map<Integer, Integer> map = new HashMap<>();
        count = 0;
        map.put(0, 1);
        int sum = 0;
        for (int x : arr) {
            sum += x;
            count += map.getOrDefault(sum - k, 0);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        System.out.println("Number of subarrays with sum " + k + " is: " + count);
    }
}
