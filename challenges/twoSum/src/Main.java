void main() {
    List<Integer> taskDurations = new ArrayList<>(List.of(2,
            7,
            11,
            15));
    IO.println(Solution.findTaskPairForSlot(taskDurations,
            9));

}