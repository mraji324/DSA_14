import java.util.HashMap;

public class Knapsack1_14 {
    public static void main(String[] args) {
        int[] weight = {10, 20, 30};
        int[] profit = {60, 100, 120};
        int capacity = 50;

        int n = weight.length;

        HashMap<Integer, Integer> dp = new HashMap<>();
        dp.put(0, 0); // base case: 0 capacity → 0 profit

        // Fill map for capacities 1 to 50
        for (int i = 1; i <= capacity; i++) {
            int maxProfit = 0;
            for (int j = 0; j < n; j++) {
                if (weight[j] <= i) {
                    int currentProfit = dp.get(i - weight[j]) + profit[j];
                    if (currentProfit > maxProfit) {
                        maxProfit = currentProfit;
                    }
                }
            }
            dp.put(i, maxProfit);
        }

        System.out.println("Maximum profit = " + dp.get(capacity));
    }
}
