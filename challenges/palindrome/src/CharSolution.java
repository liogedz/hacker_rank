public class CharSolution {
    public static boolean isAlphabeticPalindrome(String code) {
        int left = 0;
        int right = code.length() - 1;
        while (left < right) {
            char l = Character.toLowerCase(code.charAt(left));
            char r = Character.toLowerCase(code.charAt(right));

            if (!Character.isAlphabetic(l)) {
                left++;
                continue;
            }
            if (!Character.isAlphabetic(r)) {
                right--;
                continue;
            }
            if (l != r) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
