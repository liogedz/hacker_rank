void main() {
    List<Integer> list = new ArrayList<>(Arrays.asList(1,
            2, 3, 4, 5));
    SinglyLinkedList singlyLinkedList = new SinglyLinkedList();
    for (int data : list) {
        singlyLinkedList.insertNode(data);
    }
    SinglyLinkedListPrintHelper.printList(Solution.removeKthNodeFromEnd(singlyLinkedList.head,
                    3),
            " --> ");
}
