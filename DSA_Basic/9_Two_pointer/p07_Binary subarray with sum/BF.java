public class BF {
    public static int numSubarraysWithSum(int[] nums, int goal) {
        int count = 0;
        int n = nums.length;
        
        // Iterate over all starting points
        for (int i = 0; i < n; i++) {
            int sum = 0;
            
            // Iterate over all ending points
            for (int j = i; j < n; j++) {
                sum += nums[j]; // Add current element
                
                if (sum == goal) { // Check if sum matches goal
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 0, 1, 0, 1};
        int goal = 2;
        System.out.println(numSubarraysWithSum(nums, goal)); // Output: 4
    }
}
