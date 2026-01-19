public class BF {
    public static int numberOfSubarrays(int[] nums, int k) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int oddCount = 0;

            for (int j = i; j < nums.length; j++) {
                if (nums[j] % 2 != 0) {
                    oddCount++;
                }

                if (oddCount == k) {
                    count++;
                } else if (oddCount > k) {
                    break; // Stop checking this subarray if too many odds
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 1, 2, 1, 1};
        int k1 = 3;
        System.out.println(numberOfSubarrays(nums1, k1)); // Output: 2

        int[] nums2 = {2, 4, 6};
        int k2 = 1;
        System.out.println(numberOfSubarrays(nums2, k2)); // Output: 0

        int[] nums3 = {2, 2, 2, 1, 2, 2, 1, 2, 2, 2};
        int k3 = 2;
        System.out.println(numberOfSubarrays(nums3, k3)); // Output: 16
    }
}
