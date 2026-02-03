import java.util.*;

import java.util.Scanner;

public class TrappingRainWater {
    public static int trap(int[] height) {
        int n = height.length;
        if (n == 0) return 0;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        int water = 0;
        for (int i = 0; i < n; i++) {
            water += Math.min(leftMax[i], rightMax[i]) - height[i];
        }

        return water;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bars: ");
        int n = sc.nextInt();
        int[] height = new int[n];

        System.out.println("Enter heights:");
        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        int result = trap(height);
        System.out.println("Total trapped water: " + result);
    }
}


// public class TrappingRainWater {
//     public static int trap(int[] height) {
//         int l = 0, r = height.length - 1;
//         int maxL = 0, maxR = 0, res = 0;
//         while (l <= r) {
//             if (maxL <= maxR) {
//                 if (height[l] >= maxL) maxL = height[l];
//                 else res += maxL - height[l];
//                 l++;
//             } else {
//                 if (height[r] >= maxR) maxR = height[r];
//                 else res += maxR - height[r];
//                 r--;
//             }
//         }
//         return res;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter size:");
//         int n = sc.nextInt();
//         int[] nums = new int[n];
//         System.out.println("Enter heights:");
//         for(int i=0; i<n; i++) nums[i] = sc.nextInt();
//         System.out.println("Trapped Water: " + trap(nums));
//     }
// }