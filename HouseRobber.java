import java.util.*;

public class HouseRobber {
    public static int rob(int[] nums) {
        if (nums.length == 0) return 0;
        int prev1 = 0, prev2 = 0;
        for (int num : nums) {
            int temp = prev1;
            prev1 = Math.max(prev2 + num, prev1);
            prev2 = temp;
        }
        return prev1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter money in each house:");
        for(int i=0; i<n; i++) nums[i] = sc.nextInt();
        System.out.println("Max robbery: " + rob(nums));
    }
}