public class SB_Solution {
    public static boolean isAlphabeticPalindrome(String code) {
        StringBuilder sb = new StringBuilder();
        for (char c : code.toLowerCase().toCharArray()) {
            if (Character.isAlphabetic(c)) {
                sb.append(c);
            }
        }
        String clearString = sb.toString();
        sb.delete(0,
                sb.length());
        for (int i = clearString.length() - 1; i >= 0; i--) {
            sb.append(clearString.charAt(i));
        }
        return clearString.contentEquals(sb);
    }
}
