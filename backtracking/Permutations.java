package backtracking;

import java.util.*;

public class Permutations {

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3};
        permute(nums1, 0);

        System.out.println();

        int[] nums2 = {5};
        permute(nums2, 0);
    }

    static void permute(int[] nums, int index) {

        // Base case: permutation formed
        if (index == nums.length) {
            System.out.println(Arrays.toString(nums));
            return;
        }

        for (int i = index; i < nums.length; i++) {
            swap(nums, index, i);
            permute(nums, index + 1);
            swap(nums, index, i);
        }
    }

    static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
