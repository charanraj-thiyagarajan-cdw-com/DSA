package collection;

import java.util.*;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4, 6 };
        int target = 6;
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    System.out.println("Pair found: (" + nums[i] + ", " + nums[j] + ")");
                }
            }
        }
        Set<Integer> numMap = new HashSet<>();
        for (int num : nums) {
            int rem = target - num;
            if (numMap.contains(rem)) {
                System.out.println("Pair found: (" + rem + ", " + num + ")");
            }
            numMap.add(num);
        }
    }
}