void main() {
    Solution.precompute(100);
}

private static class Solution {
    static long[] prefix;

    private static void precompute(int maxN) {
        boolean[] isNotPrime = new boolean[maxN + 1];
        prefix = new long[maxN + 1];
        long sum = 0;

        for (int i = 2; i <= maxN; i++) {
            if (!isNotPrime[i]) {
                sum += i;

                if ((long) i * i <= maxN) {
                    for (int j = i * i; j <= maxN; j += i) {
                        System.out.println(j);
                        isNotPrime[j] = true;
                    }
                }
            }
            prefix[i] = sum;
        }
//        System.out.println(prefix[maxN]);
    }
}