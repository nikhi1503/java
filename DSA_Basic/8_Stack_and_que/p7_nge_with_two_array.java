import java.util.*;

public class p7_nge_with_two_array {
    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> nextGreaterMap = new HashMap<>();
        Stack<Integer> stack = new Stack<>();

        // Step 1: Compute next greater elements for nums2
        for (int num : nums2) {
            while (!stack.isEmpty() && stack.peek() < num) {
                nextGreaterMap.put(stack.pop(), num);
            }
            stack.push(num);
        }

        // Step 2: Assign -1 for remaining elements in stack (no next greater element)
        while (!stack.isEmpty()) {
            nextGreaterMap.put(stack.pop(), -1);
        }

        // Step 3: Build result array for nums1 using the HashMap
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = nextGreaterMap.get(nums1[i]);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read nums1
        System.out.print("Enter size of nums1: ");
        int n = scanner.nextInt();
        int[] nums1 = new int[n];
        System.out.println("Enter elements of nums1:");
        for (int i = 0; i < n; i++) {
            nums1[i] = scanner.nextInt();
        }

        // Read nums2
        System.out.print("Enter size of nums2: ");
        int m = scanner.nextInt();
        int[] nums2 = new int[m];
        System.out.println("Enter elements of nums2:");
        for (int i = 0; i < m; i++) {
            nums2[i] = scanner.nextInt();
        }

        // Compute next greater elements
        int[] result = nextGreaterElement(nums1, nums2);

        // Print result
        System.out.println("Next Greater Elements: " + Arrays.toString(result));

        scanner.close();
    }
}
