import java.util.*;

class Result {

    public static int findSmallestMissingPositive(List<Integer> orderNumbers) {

        int n = orderNumbers.size();

        for (int i = 0; i < n; i++) {

            while (orderNumbers.get(i) > 0 &&
                    orderNumbers.get(i) <= n &&
                    !orderNumbers.get(orderNumbers.get(i) - 1).equals(orderNumbers.get(i))) {

                int correctIndex = orderNumbers.get(i) - 1;
                System.out.println("Works " + i);
//                int temp = orderNumbers.get(i);
//                orderNumbers.set(i, orderNumbers.get(correctIndex));
//                orderNumbers.set(correctIndex, temp);
                Collections.swap(orderNumbers,
                        i,
                        correctIndex);
            }
        }

        for (int i = 0; i < n; i++) {
            if (orderNumbers.get(i) != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }
}