void main() {
    List<List<Integer>> list = new ArrayList<>(Arrays.asList(Arrays.asList(1,
                    5),
            Arrays.asList(0,
                    1),
            Arrays.asList(0,
                    2),
            Arrays.asList(2,
                    3),
            Arrays.asList(3,
                    5),
            Arrays.asList(4,
                    6)));
    int count = Solution.maximizeNonOverlappingMeetings(list);
    IO.println("The meetings count is " + count);
}
