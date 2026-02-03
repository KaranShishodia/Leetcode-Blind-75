import java.util.*;

public class RemoveDuplicates {
    public static int removeDuplicates(int[] nums) {
        if(nums.length == 0) return 0;
        int i = 0;
        for(int j=1; j<nums.length; j++){
            if(nums[j] != nums[i]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter elements:");
        for(int i=0; i<n; i++) nums[i] = sc.nextInt();
        int k = removeDuplicates(nums);
        System.out.println("Count: " + k + ", Array prefix: " + Arrays.toString(Arrays.copyOf(nums, k)));
    }
}