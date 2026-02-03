import java.util.*;

public class MinRemoveValidParentheses {
    public static String minRemoveToMakeValid(String s) {
        StringBuilder sb = new StringBuilder(s);
        Stack<Integer> stack = new Stack<>();

        // Pass 1: Remove invalid closing ')' and track open '('
        for (int i = 0; i < sb.length(); i++) {
            char c = sb.charAt(i);
            if (c == '(') {
                stack.push(i);
            } else if (c == ')') {
                if (!stack.isEmpty()) {
                    stack.pop();
                } else {
                    sb.setCharAt(i, '*'); // Mark for deletion
                }
            }
        }

        // Pass 2: Mark remaining invalid open '('
        while (!stack.isEmpty()) {
            sb.setCharAt(stack.pop(), '*');
        }

        // Construct final string
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) != '*') {
                result.append(sb.charAt(i));
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string (e.g. 'a)b(c)d'):");
        String s = sc.next();
        
        System.out.println("Result: " + minRemoveToMakeValid(s));
    }
}