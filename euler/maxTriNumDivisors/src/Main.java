void main() {
    Solution.findTriangleNum(1000);
}

public static class Solution {

    static int[] prefix;

    public static void findTriangleNum(int maxN) {
        prefix = new int[maxN + 1];

        int i = 1;
        int filled = 0;

        while (filled <= maxN) {
            int triNum = i * (i + 1) / 2;
            int divisors = triangleDivisors(i);

            for (int d = filled; d < divisors && d <= maxN; d++) {
                prefix[d] = triNum;
            }

            filled = Math.max(filled,
                    divisors);
            i++;
        }

        System.out.println(Arrays.toString(prefix));
    }

    static Map<Integer, Integer> cache = new HashMap<>();

    public static int countDivisors(int n) {
        if (cache.containsKey(n)) return cache.get(n);

        int original = n;
        int count = 1;

        for (int p = 2; p * p <= n; p++) {
            if (n % p == 0) {
                int exp = 0;
                while (n % p == 0) {
                    n /= p;
                    exp++;
                }
                count *= (exp + 1);
            }
        }

        if (n > 1) count *= 2;

        cache.put(original,
                count);
        return count;
    }

    public static int triangleDivisors(int n) {
        if (n % 2 == 0) {
            return countDivisors(n / 2) * countDivisors(n + 1);
        } else {
            return countDivisors(n) * countDivisors((n + 1) / 2);
        }
    }
}


