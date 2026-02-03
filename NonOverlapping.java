import java.util.*;

public class NonOverlapping {
    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        
        int end = intervals[0][1];
        int count = 1; // Count non-overlapping
        
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= end) {
                end = intervals[i][1];
                count++;
            }
        }
        return intervals.length - count; // Total - kept = removed
    }

    public static void main(String[] args) {
        int[][] data = {{1,2},{2,3},{3,4},{1,3}};
        System.out.println("Min removals: " + eraseOverlapIntervals(data));
    }
}