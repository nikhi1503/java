import java.util.*;

public class OS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int result = sumSubarrayMins(arr);
        System.out.println("Sum of min values of all subarrays: " + result);
        scanner.close();
    }

    public static int sumSubarrayMins(int[] arr) {
        int mod = 1000000007;
        int n = arr.length;
        long sum = 0;

        Stack<Integer> stack = new Stack<>();
        int[] left = new int[n];  // Stores count of elements before where arr[i] is the min
        int[] right = new int[n]; // Stores count of elements after where arr[i] is the min

        // **Finding left contribution**
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                left[i] = i + 1;
            } else {
                left[i] = i - stack.peek();
            }

            stack.push(i);
        }

        // Clear stack for next use
        stack.clear();

        // **Finding right contribution**
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                right[i] = n - i;
            } else {
                right[i] = stack.peek() - i;
            }

            stack.push(i);
        }

        // **Calculate sum of min values of all subarrays**
        for (int i = 0; i < n; i++) {
            sum = (sum + (long) arr[i] * left[i] * right[i]) % mod;
        }

        return (int) sum;
    }
}
