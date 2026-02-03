import java.util.*;

public class EncodeDecode {
    public static String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs) sb.append(s.length()).append("#").append(s);
        return sb.toString();
    }

    public static List<String> decode(String s) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while(i < s.length()){
            int j = i;
            while(s.charAt(j) != '#') j++;
            int len = Integer.parseInt(s.substring(i, j));
            res.add(s.substring(j+1, j+1+len));
            i = j + 1 + len;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of strings:");
        int n = sc.nextInt();
        List<String> list = new ArrayList<>();
        System.out.println("Enter strings:");
        for(int k=0; k<n; k++) list.add(sc.next());
        
        String encoded = encode(list);
        System.out.println("Encoded: " + encoded);
        System.out.println("Decoded: " + decode(encoded));
    }
}