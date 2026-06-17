public class Solution {
    public static SinglyLinkedListNode deleteDuplicates(SinglyLinkedListNode head) {
        // Write your code here
        SinglyLinkedListNode current = head;
        SinglyLinkedListNode slow = head;
        if (head == null || head.next == null) return head;

        while (current.next != null) {
            SinglyLinkedListPrintHelper.printList(current,
                    "___");
            System.out.println("\n");
            SinglyLinkedListPrintHelper.printList(current.next,
                    "___");
            System.out.println("\n");
            if (current.next.data == current.data) {
                current.next = current.next.next;
                System.out.println("Deleted");
                continue;
            }
            current = current.next;
        }
        return head;
    }
}
