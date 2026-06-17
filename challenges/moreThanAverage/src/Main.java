void main() {
    List<Integer> list = new ArrayList<>(Arrays.asList(100,
            200,
            150,
            300));
    int res = Solution.countResponseTimeRegressions(list);
    IO.println(res);

}
