public class Solution {
    public static boolean isNonTrivialRotation(String s1,
                                               String s2) {
        if (s1 == null || s2 == null) return false;
        if (s1.length() != s2.length()) return false;
        if (s1.equals(s2)) return false;
        StringBuilder sb = new StringBuilder(s1);

        for (int i = 0; i < s1.length() - 1; i++) {
            sb.append(sb.charAt(0));
            sb.deleteCharAt(0);
            if (sb.indexOf(s2) == 0) {
                return true;
            }
        }
        return false;
//        return (s1+s1).contains(s2);
    }
}
