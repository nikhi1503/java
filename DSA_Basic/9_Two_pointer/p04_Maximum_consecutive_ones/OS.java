class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0, maxLen = 0, zeroCount = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeroCount++;
            }

            // Shrink the window if zeroCount exceeds k
            while (zeroCount > k) {
                if (nums[left] == 0) {
                    zeroCount--;
                }
                left++;  // Move left pointer forward
            }

            // Update the maximum length
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
s