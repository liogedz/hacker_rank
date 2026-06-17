public class SinglyLinkedListPrintHelper {
    public static void printList(SinglyLinkedListNode node,
                                 String sep) {
        while (node != null) {
            System.out.print(node.data);

            node = node.next;

            if (node != null) {
                System.out.print(sep);
            }
        }
    }
}
