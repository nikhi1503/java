public class OSS {
    public static int minEnergy(int[] heights) {
        int n = heights.length;
        int prev1 = 0, prev2 = 0;

        for (int i = 1; i < n; i++) {
            int jumpOne = prev1 + Math.abs(heights[i] - heights[i - 1]);
            int jumpTwo;

            if (i > 1) {
                jumpTwo = prev2 + Math.abs(heights[i] - heights[i - 2]);
            } 
            else {
                 jumpTwo = Integer.MAX_VALUE;
            }

            int current = Math.min(jumpOne, jumpTwo);
            prev2 = prev1;
            prev1 = current;;
        }


        return prev1;
    }

    public static void main(String[] args) {
        int[] heights = {10, 30, 40, 20};
        System.out.println("Space Optimized DP Result: " + minEnergy(heights));
    }
}
