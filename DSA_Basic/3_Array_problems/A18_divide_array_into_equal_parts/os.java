import java.util.HashMap;

public class os {
    public static boolean canDivideIntoPairs(int[] nums) {
        HashMap<Integer, Integer> countMap = new HashMap<>();

        // Count occurrences of each number
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        // Check if all counts are even
        for (int count : countMap.values()) {
            if (count % 2 != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 2, 3, 2, 2, 2};
        System.out.println(canDivideIntoPairs(nums1)); // Output: true

        int[] nums2 = {1, 2, 3, 4};
        System.out.println(canDivideIntoPairs(nums2)); // Output: false
    }
}
