import java.util.*;

public class NumOfIslands {
    public static int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    dfs(grid, i, j);
                    count++;
                }
            }
        }
        return count;
    }
    
    private static void dfs(char[][] grid, int i, int j) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == '0') return;
        grid[i][j] = '0'; // Mark as visited
        dfs(grid, i + 1, j);
        dfs(grid, i - 1, j);
        dfs(grid, i, j + 1);
        dfs(grid, i, j - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and cols:");
        int r = sc.nextInt(); int c = sc.nextInt();
        char[][] grid = new char[r][c];
        System.out.println("Enter grid (1 for land, 0 for water):");
        for(int i=0; i<r; i++) {
            String row = sc.next();
            grid[i] = row.toCharArray();
        }
        System.out.println("Number of Islands: " + numIslands(grid));
    }
}