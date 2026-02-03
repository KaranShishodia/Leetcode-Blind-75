import java.util.*;

public class LetterCombinations {
    private static final String[] MAPPING = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public static List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.length() == 0) return res;
        backtrack(res, digits, 0, new StringBuilder());
        return res;
    }

    private static void backtrack(List<String> res, String digits, int idx, StringBuilder current) {
        if (idx == digits.length()) {
            res.add(current.toString());
            return;
        }
        String letters = MAPPING[digits.charAt(idx) - '0'];
        for (char c : letters.toCharArray()) {
            current.append(c);
            backtrack(res, digits, idx + 1, current);
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter digits (2-9):");
        String s = sc.next();
        System.out.println(letterCombinations(s));
    }
}