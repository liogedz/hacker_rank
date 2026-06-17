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
                    isNotPrime[j] = true;
                }
            }
        }
        prefix[i] = sum;
    }
}

void main() throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int t = Integer.parseInt(br.readLine().trim());
    int[] queries = new int[t];
    int maxN = 0;
    for (int i = 0; i < t; i++) {
        queries[i] = Integer.parseInt(br.readLine().trim());
        if (queries[i] > maxN) maxN = queries[i];
    }

    precompute(maxN);  // sieve once

    StringBuilder sb = new StringBuilder();
    for (int q : queries) {
        sb.append(prefix[q]).append('\n');
    }
    IO.print(sb);

    br.close();
}