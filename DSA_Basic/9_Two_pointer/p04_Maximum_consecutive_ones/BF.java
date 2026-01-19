public class BF{
    public static int longestOnes(int[] nums, int k) {
        int maxLength = 0;
        
        for (int i = 0; i < nums.length; i++) {
            int zeroCount = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] == 0) {
                    zeroCount++;
                }
                
                if (zeroCount > k) {
                    break;
                }
                
                maxLength = Math.max(maxLength, j - i + 1);
            }
        }
        
        return maxLength;
    }
    
    public static void main(String[] args) {
        int[] nums1 = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k1 = 2;
        System.out.println(longestOnes(nums1, k1)); // Output: 6

        int[] nums2 = {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        int k2 = 3;
        System.out.println(longestOnes(nums2, k2)); // Output: 10
    }
}
