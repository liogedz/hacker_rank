import java.util.List;

public class Solution {
    public static int findFirstOccurrence(List<Integer> nums,
                                          int target) {
        // Write your code here
        int left = 0;
        int right = nums.size() - 1;
        int res = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midVal = nums.get(mid);

            if (midVal == target) {
                res = mid;
                right = mid - 1;
            } else if (midVal < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return res;
    }
}
