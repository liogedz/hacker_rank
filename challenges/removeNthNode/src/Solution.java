

public class Solution {
    public static SinglyLinkedListNode removeKthNodeFromEnd(SinglyLinkedListNode head,
                                                            int k) {
        SinglyLinkedListNode fast = head;
        SinglyLinkedListNode slow = head;

        for (int i = 0; i < k + 1; i++) {
            if (fast == null) {
                return head; // k > length
            }
            fast = fast.next;
        }

        if (fast == null) {
            return head.next; // k == length
        }

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

// delete node
        slow.next = slow.next.next;

        return head;
    }

}
