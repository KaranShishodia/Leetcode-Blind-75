import java.util.*;

public class MergeSortedArray {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1, p2 = n - 1, idx = m + n - 1;
        while(p2 >= 0){
            if(p1 >= 0 && nums1[p1] > nums2[p2]) nums1[idx--] = nums1[p1--];
            else nums1[idx--] = nums2[p2--];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter m (valid elements in A) and n (elements in B):");
        int m = sc.nextInt(), n = sc.nextInt();
        int[] nums1 = new int[m + n]; // Capacity m+n
        int[] nums2 = new int[n];
        System.out.println("Enter " + m + " elements for A:");
        for(int i=0; i<m; i++) nums1[i] = sc.nextInt();
        System.out.println("Enter " + n + " elements for B:");
        for(int i=0; i<n; i++) nums2[i] = sc.nextInt();
        
        merge(nums1, m, nums2, n);
        System.out.println("Merged: " + Arrays.toString(nums1));
    }
}