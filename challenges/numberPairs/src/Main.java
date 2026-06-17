void main() {
    List<Integer> prices = new ArrayList<>(Arrays.asList(1,
            2,
            3,
            4,
            5,
            6,
            7,
            8,
            9,
            10));
    IO.println(Solution.countAffordablePairs(prices,
            7));
}
