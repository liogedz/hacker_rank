void main() {
    Solution.precompute(5000000);
}

public static class Solution {
    static int[] cache;
    static int[] bestUpTo;

    public static void precompute(int n) {
        long starting = System.nanoTime();
        bestUpTo = new int[n + 1];
        cache = new int[n + 1];
        cache[1] = 1;
        bestUpTo[1] = 1;
        int max = 1;
        int start = 1;
        for (int i = 2; i <= n; i++) {
            long num = i;
            int count = 0;

            List<Long> path = new ArrayList<>();

            while (num != 1 && (num >= n || cache[(int) num] == 0)) {
                path.add(num);

                if ((num & 1) == 0) {
                    num /= 2;
                    count++;
                } else {
                    num = num * 3 + 1;
                    count++;
                }
            }
            if (num < n) {
                count += cache[(int) num];

            } else {
                count++;
            }
            for (int j = 0; j < path.size(); j++) {
                long val = path.get(j);
                if (val < n) {
                    cache[(int) val] = count - j;
                }
            }
            if (cache[i] >= max) {
                max = cache[i];
                start = i;
            }
            bestUpTo[i] = start;
        }
        long ending = System.nanoTime();
        System.out.println(ending - starting);
    }
}