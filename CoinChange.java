import java.util.*;

public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        
        for (int a = 1; a <= amount; a++) {
            for (int c : coins) {
                if (a - c >= 0) {
                    dp[a] = Math.min(dp[a], 1 + dp[a - c]);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of coin types:");
        int n = sc.nextInt();
        int[] coins = new int[n];
        System.out.println("Enter coins:");
        for(int i=0; i<n; i++) coins[i] = sc.nextInt();
        System.out.println("Enter amount:");
        int amount = sc.nextInt();
        System.out.println("Min coins: " + coinChange(coins, amount));
    }
}