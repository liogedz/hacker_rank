void main() {
    List<Integer> list = new ArrayList<>(Arrays.asList(1,
            1,
            1,
            1,
            2,
            2,
            3,
            3));
    SinglyLinkedList singlyLinkedList = new SinglyLinkedList();

    for (int data : list) {
        singlyLinkedList.insertNode(data);
    }
    SinglyLinkedListPrintHelper.printList(Solution.deleteDuplicates(singlyLinkedList.head),
            " --> ");
}