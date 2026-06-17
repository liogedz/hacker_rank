void main() throws IOException {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    int t = Integer.parseInt(br.readLine().trim());

    List<String> fiftyLiner = new ArrayList<>();
    while (t-- > 0) {
        fiftyLiner.add(br.readLine().trim());
    }
    Solution.findSum(fiftyLiner);

    br.close();
//    List<String> lines = new ArrayList<>();
//
//    try (BufferedReader br = new BufferedReader(new FileReader("src/lines.txt"))) {
//        String line;
//        while ((line = br.readLine()) != null) {
//            lines.add(line);
//        }
//    }
//    Solution.findSum(lines);
}

public static class Solution {
    public static void findSum(List<String> lines) {
        long sum = 0;
        for (String line : lines) {
            sum += Long.parseLong(line.substring(0,
                    11));
        }
        System.out.println(String.valueOf(sum).substring(0,
                10));
    }
}