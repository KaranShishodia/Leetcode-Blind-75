import java.util.*;

public class TextJustification {
    public static List<String> fullJustify(String[] words, int maxWidth) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < words.length) {
            int lineLen = words[i].length();
            int j = i + 1;
            while (j < words.length && lineLen + words[j].length() + (j - i) <= maxWidth) {
                lineLen += words[j].length();
                j++;
            }
            
            StringBuilder sb = new StringBuilder();
            int numWords = j - i;
            int diff = maxWidth - lineLen; // Total spaces to distribute
            
            // If it's the last line or only one word, left justify
            if (j == words.length || numWords == 1) {
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) sb.append(" ");
                }
                while (sb.length() < maxWidth) sb.append(" ");
            } else {
                // Fully justify
                int spaces = diff / (numWords - 1);
                int extra = diff % (numWords - 1);
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        for (int s = 0; s < spaces; s++) sb.append(" ");
                        if (extra > 0) {
                            sb.append(" ");
                            extra--;
                        }
                    }
                }
            }
            res.add(sb.toString());
            i = j;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of words:");
        int n = sc.nextInt();
        String[] words = new String[n];
        System.out.println("Enter words:");
        for(int i=0; i<n; i++) words[i] = sc.next();
        System.out.println("Enter Max Width:");
        int width = sc.nextInt();
        
        List<String> result = fullJustify(words, width);
        for(String line : result) {
            System.out.println("\"" + line + "\"");
        }
    }
}