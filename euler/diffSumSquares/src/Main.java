void main() {
    Solution.difference(10000);
}

public static class Solution {
    public static void difference(int n) {
        long startTime = System.nanoTime();
        long sum = 0;
        long sumSquares = 0;
        for (long i = 1; i <= n; i++) {
            sum += i;
            sumSquares += i * i;
        }
        System.out.println(sum * sum - sumSquares);
        long endTimeLoop = System.nanoTime();
        long totalTime = endTimeLoop - startTime;

        long startFormula = System.nanoTime();

        long sum1 = (long) n * (n + 1) / 2;
        long sumSquares1 = (long) n * (n + 1) * (2L * n + 1) / 6;
        System.out.println(sum1 * sum1 - sumSquares1);
        long endTimeFormula = System.nanoTime();
        long totalTimeFormula = endTimeFormula - startFormula;

        System.out.println("Loop: " + totalTime);
        System.out.println("Formula: " + totalTimeFormula);
    }
}