import java.util.*;

public class TopKFrequent {
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n: nums) map.put(n, map.getOrDefault(n, 0) + 1);
        
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> map.get(a) - map.get(b));
        for(int n: map.keySet()){
            pq.add(n);
            if(pq.size() > k) pq.poll();
        }
        
        int[] res = new int[k];
        for(int i=0; i<k; i++) res[i] = pq.poll();
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter elements:");
        for(int i=0; i<n; i++) nums[i] = sc.nextInt();
        System.out.println("Enter k:");
        int k = sc.nextInt();
        System.out.println(Arrays.toString(topKFrequent(nums, k)));
    }
}