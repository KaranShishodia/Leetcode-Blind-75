import java.util.*;

public class MedianTwoSorted {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length) return findMedianSortedArrays(nums2, nums1);
        int x = nums1.length, y = nums2.length;
        int low = 0, high = x;
        
        while(low <= high){
            int partX = (low + high)/2;
            int partY = (x + y + 1)/2 - partX;
            
            int maxLeftX = (partX == 0) ? Integer.MIN_VALUE : nums1[partX-1];
            int minRightX = (partX == x) ? Integer.MAX_VALUE : nums1[partX];
            int maxLeftY = (partY == 0) ? Integer.MIN_VALUE : nums2[partY-1];
            int minRightY = (partY == y) ? Integer.MAX_VALUE : nums2[partY];
            
            if(maxLeftX <= minRightY && maxLeftY <= minRightX){
                if((x + y) % 2 == 0) return (Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2.0;
                else return Math.max(maxLeftX, maxLeftY);
            } else if(maxLeftX > minRightY) high = partX - 1;
            else low = partX + 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Input logic for two arrays omitted for brevity, but follows standard pattern
        System.out.println("Enter size and elements for Array 1, then Array 2");
        int n1 = sc.nextInt(); int[] a1 = new int[n1]; for(int i=0; i<n1; i++) a1[i] = sc.nextInt();
        int n2 = sc.nextInt(); int[] a2 = new int[n2]; for(int i=0; i<n2; i++) a2[i] = sc.nextInt();
        System.out.println("Median: " + findMedianSortedArrays(a1, a2));
    }
}