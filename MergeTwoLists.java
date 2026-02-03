
class ListNode {
    int val;
    ListNode next;
    ListNode(int x) { val = x; }
}

public class MergeTwoLists {
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        
        while(list1 != null && list2 != null) {
            if(list1.val < list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }
        if(list1 != null) tail.next = list1;
        if(list2 != null) tail.next = list2;
        
        return dummy.next;
    }

    // Reuse ListNode and printList from previous example for main method logic
    public static void main(String[] args) {
        // Input logic same as above, create two lists and call mergeTwoLists
        System.out.println("Note: Requires ListNode class defined above.");
    }
}