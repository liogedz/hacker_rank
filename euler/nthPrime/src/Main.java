void main() {
    Solution.findNthPrime(100);
}

private static class Solution {
    private static void findNthPrime(int n) {
        int found;
        int count = 0;
        for (int i = 1; true; i++) {
            if (isPrime(i)) {
                count++;
                found = i;
                if (n == count) break;
            }
        }
        System.out.println(found);
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        if (n < 9) return true;
        if (n % 3 == 0) return false;

        // check 6k ± 1 candidates only
        for (int i = 5; (long) i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }
}
