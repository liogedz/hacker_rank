import java.util.List;

public class Solution {
    public static int countAffordablePairs(List<Integer> prices,
                                           int budget) {
        // Write your code here
        int left = 0;
        int right = prices.size() - 1;
        int count = 0;
        while (left < right) {
            if (prices.get(left) + prices.get(right) <= budget) {
                count += (right - left);
                left++;
            } else {
                right--;
            }
        }
        return count;

    }
}
