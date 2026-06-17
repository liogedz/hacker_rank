void main() {
    List<Integer> list = new ArrayList<>(Arrays.asList(1,
            2,
            3,
            5,
            8,
            10,
            12,
            16,
            24));
    System.out.println(Solution.binarySearch(list,
            12));
}
