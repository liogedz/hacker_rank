void main() {
    List<Integer> list = new ArrayList<>(Arrays.asList(5,
            6,
            7,
            8,
            9));
    SinglyLinkedList singlyLinkedList = new SinglyLinkedList();
    for (int data : list) {
        singlyLinkedList.insertNode(data);
    }
    SinglyLinkedListPrintHelper.printList(Solution.removeKthNodeFromEnd(singlyLinkedList.head,
                    4),
            " --> ");
}
