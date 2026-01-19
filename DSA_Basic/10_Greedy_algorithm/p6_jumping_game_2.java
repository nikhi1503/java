public class p6_jumping_game_2{
    public int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;
        
        // Loop until the second last index
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            
            // If we reach the end of the current jump range
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        p6_jumping_game_2 obj = new p6_jumping_game_2();
        int[] nums = {2, 3, 1, 1, 4};
        System.out.println("Minimum jumps: " + obj.jump(nums)); // Output: 2
    }
}
