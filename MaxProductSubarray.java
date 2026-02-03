import java.util.*;

public class MaxProductSubarray {
    public static int maxProduct(int[] nums) {
        if(nums.length == 0) return 0;
        int max = nums[0], min = nums[0], res = nums[0];
        for(int i=1; i<nums.length; i++){
            int curr = nums[i];
            int tempMax = Math.max(curr, Math.max(max * curr, min * curr));
            min = Math.min(curr, Math.min(max * curr, min * curr));
            max = tempMax;
            res = Math.max(res, max);
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter elements:");
        for(int i=0; i<n; i++) nums[i] = sc.nextInt();
        System.out.println("Max Product: " + maxProduct(nums));
    }
}