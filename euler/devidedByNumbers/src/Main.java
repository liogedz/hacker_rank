void main() {
    Solution.lcmUpToN(10);
}

public static class Solution {
    public static void lcmUpToN(int n) {
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result = lcm(result,
                    i);
        }
        System.out.println(result);
    }

    public static long lcm(long a,
                           long b) {
        return a * (b / gcd(a,
                b));
    }

    public static long gcd(long a,
                           long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}