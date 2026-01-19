import java.util.*;

public class OS {
    public static int[] maxSlidingWindowOptimal(int[] nums, int k) {
        if (nums == null || nums.length == 0) return new int[0];

        List<Integer> res = new ArrayList<>();
        Deque<Integer> deque = new LinkedList<>();

        for (int i = 0; i < nums.length; i++) {
            // Remove elements out of the current window
            if (!deque.isEmpty() && deque.getFirst() == i - k) {
                deque.pollFirst();
            }

            // Remove elements smaller than the current from the back
            while (!deque.isEmpty() && nums[deque.getLast()] < nums[i]) {
                deque.pollLast();
            }

            // Add current index
            deque.addLast(i);

            // Add max to result when window is of size k
            if (i >= k - 1) {
                res.add(nums[deque.getFirst()]);
            }
        }

        return res.stream().mapToInt(n -> n).toArray();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        int[] nums = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = scanner.nextInt();
        }

        System.out.print("Enter the sliding window size (k): ");
        int k = scanner.nextInt();

        int[] result = maxSlidingWindowOptimal(nums, k);
        System.out.println("Optimal Output: " + Arrays.toString(result));

        scanner.close();
    }
}
