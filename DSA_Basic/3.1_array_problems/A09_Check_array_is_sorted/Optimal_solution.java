package p3_Array_problems.A09_Check_array_is_sorted;

public class Optimal_solution {
    public boolean check(int[] nums) {
        int count = 0;
        int n = nums.length;
        
        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[i - 1]) {
                count++;
            }
        }
        
        
        if (nums[n - 1] > nums[0]) {
            count++;
        }
        
        
        return count <= 1;
    }
}



//tc:O(n)
//sc:O(1)