void main() {
    Solution.Found(100);
}

public class Solution {
    public static long sumDivisibleBy(long n,
                                      long k) {
        long p = (n - 1) / k;
        return k * p * (p + 1) / 2;
    }

    public static void Found(long limit) {
        long sum = sumDivisibleBy(limit,
                3) + sumDivisibleBy(limit,
                5) - sumDivisibleBy(limit,
                15);
        System.out.println(sum);
    }
}