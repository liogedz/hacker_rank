void main() {
    List<Integer> list = new ArrayList<>(Arrays.asList(
            3,
            1,
            2));
    int res = Result.findSmallestMissingPositive(list);
    IO.println(res);
}
