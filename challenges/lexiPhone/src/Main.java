void main() {
    IO.println(Solution.minTasksToCancelForNoConflict("203"));
}

public static class Solution {
    static String[] lexArray = {"0", "1", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public static List<String> minTasksToCancelForNoConflict(String digits) {

        List<String> result = new ArrayList<>();

        build(result,
                new StringBuilder(),
                0,
                digits);
        return result;
    }

    public static void build(List<String> result,
                             StringBuilder current,
                             int digitIndex,
                             String digits) {
        if (digitIndex == digits.length()) {
            result.add(current.toString());
            return;
        }
        int currentIndex = digits.charAt(digitIndex) - '0';
        for (int i = 0; i < lexArray[currentIndex].length(); i++) {
            current.append(lexArray[currentIndex].charAt(i));
            build(result,
                    current,
                    digitIndex + 1,
                    digits);
            current.deleteCharAt(current.length() - 1);
        }
    }
}