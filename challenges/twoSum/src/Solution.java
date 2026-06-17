import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
    public static List<Integer> findTaskPairForSlot(List<Integer> taskDurations,
                                                    int slotLength) {
        // Write your code here
        List<Integer> notFound = new ArrayList<>(List.of(-1,
                -1));
        if (taskDurations.isEmpty()) return notFound;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < taskDurations.size(); i++) {
            int current = taskDurations.get(i);
            int compliment = slotLength - current;
            if (map.containsKey(compliment)) {
                return new ArrayList<>(List.of(map.get(compliment),
                        i));
            }
            map.put(current,
                    i);
        }
        return notFound;
    }
}
