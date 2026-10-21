public class Solution {
    public static SinglyLinkedListNode removeKthNodeFromEnd(SinglyLinkedListNode head,
                                                            int k) {
        SinglyLinkedListNode fast = head;
        SinglyLinkedListNode slow = head;

        for (int i = 0; i < k + 1; i++) {
            if (fast == null) {
                return head; // k > length
            }
            fast = fast.next; // "fast" will stop at left node k length from left,
            // so "slow" will stop k nodes before right end if loop them together
        }

        if (fast == null) {
            return head.next; // k == length, return list without original head
        }

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next; // delete node
        return head;
    }

}
