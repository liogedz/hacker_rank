void main() {
    Solution.largestSixDigitPalindrome(800000);
}

public static class Solution {
    public static void largestSixDigitPalindrome(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 999; i > 100; i--) {
            for (int j = i; j > 100; j--) {
                int product = i * j;
                if (product < n && isPalindrome(product)) {
                    list.add(product);
                }
            }
        }
        if (list.isEmpty()) {
            System.out.println(0);
        } else {
            Collections.sort(list);
            System.out.println(list.get(list.size() - 1));
        }
    }

    public static boolean isPalindrome(int number) {
        String s = String.valueOf(number);
        return s.contentEquals(new StringBuilder(s).reverse());
    }

}