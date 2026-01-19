import java.util.*;

public class p2_fractional_knapsack {

    static class Item {
        int value, weight;
        double ratio;

        Item(int value, int weight) {
            this.value = value;
            this.weight = weight;
            this.ratio = (double) value / weight;
        }
    }

    public static double getMaxValue(int[] val, int[] wt, int capacity) {
        int n = val.length;
        Item[] items = new Item[n];

        // Step 1: Create array of items
        for (int i = 0; i < n; i++) {
            items[i] = new Item(val[i], wt[i]);
        }

        // Step 2: Sort items by value-to-weight ratio in descending order
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double totalValue = 0.0;
        int remainingCapacity = capacity;

        // Step 3: Pick items greedily
        for (Item item : items) {
            if (remainingCapacity == 0)
                break;

            if (item.weight <= remainingCapacity) {
                totalValue += item.value;
                remainingCapacity -= item.weight;
            } else {
                // Take fractional part
                totalValue += item.ratio * remainingCapacity;
                remainingCapacity = 0;
            }
        }

        // Step 4: Round to 6 decimal places
        return Math.round(totalValue * 1e6) / 1e6;
    }

    public static void main(String[] args) {
        int[] val = {60, 100, 120};
        int[] wt = {10, 20, 30};
        int capacity = 50;

        double maxValue = getMaxValue(val, wt, capacity);
        System.out.printf("Maximum value we can obtain = %.6f\n", maxValue);
    }
}
