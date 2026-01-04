package array;

public class TwoPointer {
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
        int left =0;
        int right = n-1;
        while(left<right){
            int sum=nums[left]+nums[right];
            if(sum==target){
                System.out.println("Pair found ("+nums[left]+", "+nums[right]+")");
                return;
            }else if(sum<target){
                left++;
            }else{
                right--;
            }
        }
    }    
}
