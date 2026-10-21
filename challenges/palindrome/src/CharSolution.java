public class CharSolution {
    public static boolean isAlphabeticPalindrome(String code) {
        int left = 0;
        int right = code.length() - 1;
        code = code.toLowerCase();

        while (left < right) {
            char l = code.charAt(left);
            char r = code.charAt(right);

            if (notAlphaNumeric(l)) {
                left++;
                continue;
            }
            if (notAlphaNumeric(r)) {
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

    public static boolean notAlphaNumeric(char c) {
        return (c < 'a' || c > 'z') && (c < '0' || c > '9');
    }
}
