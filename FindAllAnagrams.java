import java.util.*;

public class FindAllAnagrams {
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        // Fill frequency for p and the first window of s
        for (int i = 0; i < p.length(); i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }

        // Check first window
        if (Arrays.equals(pCount, sCount)) result.add(0);

        // Slide the window
        int l = 0;
        for (int r = p.length(); r < s.length(); r++) {
            // Add new character from the right
            sCount[s.charAt(r) - 'a']++;
            // Remove old character from the left
            sCount[s.charAt(l) - 'a']--;
            l++;

            // Compare
            if (Arrays.equals(pCount, sCount)) {
                result.add(l);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter main string (s):");
        String s = sc.next();
        System.out.println("Enter pattern string (p):");
        String p = sc.next();
        
        List<Integer> indices = findAnagrams(s, p);
        System.out.println("Start Indices of Anagrams: " + indices);
    }
}