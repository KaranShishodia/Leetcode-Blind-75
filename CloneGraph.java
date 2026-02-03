import java.util.*;

class Node {
    public int val;
    public List<Node> neighbors;
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
}

public class CloneGraph {
    private static Map<Node, Node> map = new HashMap<>();

    public static Node cloneGraph(Node node) {
        if (node == null) return null;
        if (map.containsKey(node)) return map.get(node);
        
        Node clone = new Node(node.val);
        map.put(node, clone);
        
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(cloneGraph(neighbor));
        }
        return clone;
    }
    
    public static void main(String[] args) {
        Node n1 = new Node(1); Node n2 = new Node(2);
        n1.neighbors.add(n2); n2.neighbors.add(n1); // Simple 1-2 connection
        Node cloned = cloneGraph(n1);
        System.out.println("Cloned Node Val: " + cloned.val);
        System.out.println("Neighbor Val: " + cloned.neighbors.get(0).val);
    }
}