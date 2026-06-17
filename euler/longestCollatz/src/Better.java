void main() {
    Solution.longestChain(10);
}

public static class Solution {
    static int[] cache;
    static int[] bestUpTo;

    public static void longestChain(long n) {
        long starting = System.nanoTime();
        cache = new int[(int) n + 1];
        bestUpTo = new int[(int) n + 1];
        cache[1] = 1;
        bestUpTo[1] = 1;
        int max = 1;
        long start = 1;
        for (long i = 2; i <= n; i++) {
            long num = i;
            int count = 0;
            while (true) {
                if (num <= n && cache[(int) num] != 0) {
                    count = count + cache[(int) num];
                    break;
                }
                if ((num & 1) != 0) {
                    num = num * 3 + 1;
                    num = num / 2;
                    count += 2;
                } else {
                    num = num / 2;
                    count++;
                }
                if (num == 1) {
                    count++;
                    break;
                }
            }
            if (count >= max) {
                max = count;
                start = i;
            }
            bestUpTo[(int) i] = (int) start;
            cache[(int) i] = count;
        }
        long ending = System.nanoTime();
        System.out.println(ending - starting);
        System.out.println(Arrays.toString(cache));
    }
}
