import java.util.*;

public class WordBreak {
    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && set.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String s = sc.next();
        System.out.println("Enter number of dictionary words:");
        int n = sc.nextInt();
        List<String> dict = new ArrayList<>();
        System.out.println("Enter words:");
        for(int i=0; i<n; i++) dict.add(sc.next());
        
        System.out.println("Can break: " + wordBreak(s, dict));
    }
}