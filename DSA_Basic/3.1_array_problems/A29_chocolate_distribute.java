import java.util.Arrays;

public class A29_chocolate_distribute {

    public static int findMinDiff(int[] arr, int m) {
        int n = arr.length;
        if (m == 0 || n == 0 || m > n) return 0;

        // Step 1: Sort the packets
        Arrays.sort(arr);

        int minDiff = Integer.MAX_VALUE;

        // Step 2: Find the min difference in all subarrays of size m
        for (int i = 0; i + m - 1 < n; i++) {
            int diff = arr[i + m - 1] - arr[i];
            minDiff = Math.min(minDiff, diff);
        }

        return minDiff;
    }

    public static void main(String[] args) {
        int[] arr1 = {7, 3, 2, 4, 9, 12, 56};
        int m1 = 3;
        System.out.println("Min difference: " + findMinDiff(arr1, m1));  // Output: 2

        int m2 = 5;
        System.out.println("Min difference: " + findMinDiff(arr1, m2));  // Output: 6
    }
}
