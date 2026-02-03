import java.util.*;

public class FirstLastPos {
    public static int[] searchRange(int[] nums, int target) {
        int[] res = {-1, -1};
        res[0] = find(nums, target, true);
        res[1] = find(nums, target, false);
        return res;
    }
    
    private static int find(int[] nums, int target, boolean findFirst){
        int idx = -1, l = 0, r = nums.length - 1;
        while(l <= r){
            int mid = l + (r - l)/2;
            if(nums[mid] < target) l = mid + 1;
            else if(nums[mid] > target) r = mid - 1;
            else {
                idx = mid;
                if(findFirst) r = mid - 1;
                else l = mid + 1;
            }
        }
        return idx;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter elements:");
        for(int i=0; i<n; i++) nums[i] = sc.nextInt();
        System.out.println("Enter target:");
        int t = sc.nextInt();
        System.out.println(Arrays.toString(searchRange(nums, t)));
    }
}