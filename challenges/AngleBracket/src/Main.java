void main() {
    IO.println(Solution.generateAngleBracketSequences(10));
}

public static class Solution {
    public static List<String> generateAngleBracketSequences(int n) {
        // Write your code here
        List<String> result = new ArrayList<>();
        solve(result,
                new StringBuilder(),
                0,
                0,
                n);
        return result;
    }

    public static void solve(List<String> result,
                             StringBuilder current,
                             int starts,
                             int ends,
                             int n) {

        if (current.length() == 2 * n) {
            result.add(current.toString());
            return;
        }
        if (starts < n) {
            current.append('<');
            solve(result,
                    current,
                    starts + 1,
                    ends,
                    n);
            current.deleteCharAt(current.length() - 1);
        }
        if (ends < starts) {
            current.append('>');
            solve(result,
                    current,
                    starts,
                    ends + 1,
                    n);
            current.deleteCharAt(current.length() - 1);
        }
    }
}