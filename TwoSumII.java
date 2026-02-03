import java.util.*;

public class TwoSumII {
    public static int[] twoSum(int[] numbers, int target) {
        int l = 0, r = numbers.length - 1;
        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if (sum == target) return new int[]{l + 1, r + 1};
            else if (sum < target) l++;
            else r--;
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size (Sorted Array):");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter elements:");
        for(int i=0; i<n; i++) nums[i] = sc.nextInt();
        System.out.println("Enter target:");
        int t = sc.nextInt();
        System.out.println(Arrays.toString(twoSum(nums, t)));
    }
}