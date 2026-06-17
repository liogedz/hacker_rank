import java.util.Comparator;
import java.util.List;

public class Solution {
    public static int maximizeNonOverlappingMeetings(List<List<Integer>> meetings) {
        // Write your code here

        meetings.sort(Comparator.comparing(a -> a.get(1)));
//        int count = 1;
//        int currentIdx = 0;
//        int nextIdx = 1;
//        while (nextIdx < meetings.size()) {
//            int nextStart = meetings.get(nextIdx).get(0);
//            int currEnd = meetings.get(currentIdx).get(1);
//            if (nextStart >= currEnd) {
//                currentIdx = nextIdx;
//                nextIdx++;
//                count++;
//            } else {
//                nextIdx++;
//            }
//        }
//        return count;
        int count = 1;
        int lastEnd = meetings.get(0).get(1);

        for (List<Integer> meeting : meetings) {
            int start = meeting.get(0);
            int end = meeting.get(1);
            if (start >= lastEnd) {
                lastEnd = end;
                count++;
            }
        }
        return count;
    }
}
