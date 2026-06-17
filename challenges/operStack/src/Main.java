void main() {
    List<String> operations = new ArrayList<>(List.of("push 2",
            "push 0",
            "push 3",
            "push 0",
            "getMin",
            "pop",
            "getMin",
            "pop",
            "top",
            "getMin"));
    System.out.println(Solution.processCouponStackOperations(operations));
}
