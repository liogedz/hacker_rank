void main() {
    IO.println(Solution.isAnagram("a",
            "a"));
}

public static class Solution {
    public static int isAnagram(String s,
                                String t) {
        if (s.length() != t.length()) return 0;

        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c,
                    freq.getOrDefault(c,
                            0) + 1);
        }

        for (char c : t.toCharArray()) {
            int count = freq.getOrDefault(c,
                    0);
            if (count == 0) return 0;
            freq.put(c,
                    count - 1);
        }

        return 1;
    }
}