import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.regex.Pattern;

public class Solution {
    public static boolean areBracketsProperlyMatched(String code_snippet) {
        // Write your code here
        Map<Character, Character> PAIRS =
                Map.of('(',
                        ')',
                        '{',
                        '}',
                        '[',
                        ']');
        Pattern ASCII_PATTERN =
                Pattern.compile("[\\x20-\\x7E]*");
        if (!ASCII_PATTERN.matcher(code_snippet).matches()) {
            return false;
        }
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : code_snippet.toCharArray()) {
            if (PAIRS.containsKey(c)) {
                stack.push(PAIRS.get(c));
            } else if (PAIRS.containsValue(c)) {
                if (stack.isEmpty() || stack.pop() != c) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
