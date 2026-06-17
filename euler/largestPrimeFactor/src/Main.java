void main() {
    Solution.findLargestPrimeFactor(800000);
}

public static class Solution {
    public static void findLargestPrimeFactor(long n) {
        long factor = -1;
        while (n % 2 == 0) {
            factor = 2;
            n /= 2;
        }
        for (long i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                factor = i;
                n /= i;
            }
        }
        if (n > 2) {
            factor = n;
        }
        System.out.println(factor);
    }
}