package array;

public class SubarraySum {
    public static void main(String[] args) {
        int[] nums = { 2, 1, 5, 1, 3, 2 };
        int w = 3;
        int target = 9;
        int n=nums.length;
        for(int i=0;i<=n-w;i++){
            int sum=0;
            for(int j=i;j<i+w;j++){
                sum+=nums[j];
                if(sum==target){
                    System.out.print("Subarray found: [");
                    for(int k=i;k<=j;k++){
                        System.out.print(nums[k]);
                    }
                    System.out.println("]");
                }
            }
        }
        int sum=0;
        for(int i=0;i<w;i++){
            sum+=nums[i];
        }
        for(int i=w;i<n;i++){
            if(sum==target){
                System.out.print("Subarray found: [");
                for(int k=i-w;k<i;k++){
                    System.out.print(nums[k]);
                }
                System.out.println("]");
            }
            sum+=nums[i]-nums[i-w];
        }
    }
}
