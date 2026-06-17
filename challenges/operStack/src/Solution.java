import java.util.*;

public class Solution {
    public static List<Integer> processCouponStackOperations(List<String> operations) {
        List<Integer> result = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        int min = 0;
        for (String operation : operations) {
            if (operation.startsWith("push")) {
                int x = Integer.parseInt(operation.split(" ")[1]);
                if (stack.isEmpty()) {
                    stack.push(x);
                    min = x;
                } else if (x < min) {
                    stack.push(x * 2 - min);// encode
                    min = x;
                } else {
                    stack.push(x);
                }
            } else if (operation.equals("pop")) {
                int removed = stack.pop();
                if (removed < min) {
                    min = 2 * min - removed; // update min, if encoded min removed
                }
            } else if (operation.equals("top")) {
                int top = stack.peek();
                result.add(Math.max(top,
                        min));// check if last is encoded (encoded always < min ) and return min

            } else if (operation.equals("getMin")) {
                result.add(min);
            }
        }
        return result;
    }
}
