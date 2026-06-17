void main() {
    Solution.pythaTriplet(12);
}

public static class Solution {
    public static void pythaTriplet(int n) {
        int max = -1;
        for (int a = 1; a <= n / 3; a++) {
            if (n * (n - 2 * a) % (2 * (n - a)) == 0) {
                int b = n * (n - 2 * a) / (2 * (n - a));
                int res = (n - a - b) * a * b;
                if (res > max) {
                    max = res;
                }
            }
        }
        System.out.println(max);
    }
}