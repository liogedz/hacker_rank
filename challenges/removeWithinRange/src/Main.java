void main() {
    List<Integer> timestamps = new ArrayList<>(List.of(1,
            3,
            6,
            9,
            12));
    IO.println(Solution.debounceTimestamps(timestamps,
            2));

}

public static class Solution {
    public static int debounceTimestamps(List<Integer> timestamps,
                                         int K) {
        // Write your code here
        if (timestamps == null) return 0;
        int fixed = 0;
        int count = 1;
        for (int i = 1; i < timestamps.size(); i++) {
            System.out.println(timestamps.get(i) + "__" + timestamps.get(fixed));
            if ((timestamps.get(i) - timestamps.get(fixed)) < K) {
                continue;
            }
            fixed = i;
            count++;
        }
        return count;
    }
}