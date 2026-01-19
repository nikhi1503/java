public class OS{
    
    public static int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private static int atMost(int[] nums, int k) {
        int left = 0, count = 0;
        
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] % 2 != 0) {
                k--;
            }

            while (k < 0) {
                if (nums[left] % 2 != 0) {
                    k++;
                }
                left++;
            }

            count += (right - left + 1);  // All subarrays ending at `right` and starting from `left` to `right`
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
