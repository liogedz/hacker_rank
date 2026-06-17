void main() {
    Solution.FiboEvenSum(1000000000);
}

public class Solution {
    public static void FiboEvenSum(long limit) {
        long even = 2;
        long prev = 8;
        long sum = 0;
        while (even <= limit) {
            sum += even;
            long next = 4 * prev + even;
            even = prev;
            prev = next;
        }
        System.out.println(sum);
    }
}