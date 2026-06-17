import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


void main() throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int t = Integer.parseInt(br.readLine().trim());
    int[] queries = new int[t];
    int maxN = 0;
    for (int i = 0; i < t; i++) {
        queries[i] = Integer.parseInt(br.readLine().trim());
        if (queries[i] > maxN) maxN = queries[i];
    }

    Solution.findTriangleNum(maxN);

    StringBuilder sb = new StringBuilder();
    for (int q : queries) {
        sb.append(Solution.prefix[q]).append("\n");
    }
    System.out.print(sb);
    br.close();
}

public static class Solution {

    static int[] prefix;

    public static void findTriangleNum(int maxN) {
        prefix = new int[maxN + 2];

        int i = 2;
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
    }

    public static int countDivisors(int n) {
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