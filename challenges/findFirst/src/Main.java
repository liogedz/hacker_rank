void main() {
    List<Integer> list = new ArrayList<>(Arrays.asList(1,
            2,
            3,
            3,
            3,
            5,
            6,
            8,
            14));
    int res = Solution.findFirstOccurrence(list,
            3);
    IO.println(res);
}
