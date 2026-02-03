import java.util.*;

public class UniquePaths {
    public static int uniquePaths(int m, int n) {
        int[] row = new int[n];
        Arrays.fill(row, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                row[j] += row[j - 1];
            }
        }
        return row[n - 1];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows m and cols n:");
        int m = sc.nextInt();
        int n = sc.nextInt();
        System.out.println("Unique Paths: " + uniquePaths(m, n));
    }
}