import java.util.*;

public class GenerateParentheses {
    public static List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        backtrack(res, "", 0, 0, n);
        return res;
    }

    private static void backtrack(List<String> res, String current, int open, int close, int max) {
        // Base case: string is complete length (2 * n)
        if (current.length() == max * 2) {
            res.add(current);
            return;
        }

        // Decision 1: Add open bracket if we still have some left
        if (open < max) {
            backtrack(res, current + "(", open + 1, close, max);
        }

        // Decision 2: Add close bracket if it won't invalidate the string
        if (close < open) {
            backtrack(res, current + ")", open, close + 1, max);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n (pairs of parentheses):");
        int n = sc.nextInt();
        
        List<String> result = generateParenthesis(n);
        System.out.println("Combinations: " + result);
    }
}