import java.util.List;

public class Solution {
    public static int countResponseTimeRegressions(List<Integer> responseTimes) {
        if (responseTimes.isEmpty()) return 0;
        int count = 0;
        long sum = responseTimes.getFirst();
        for (int i = 1; i < responseTimes.size(); i++) {
            int current = responseTimes.get(i);
            if ((long) current * i > sum) {
                count++;
            }
            sum += current;
        }
        return count;
    }
}
