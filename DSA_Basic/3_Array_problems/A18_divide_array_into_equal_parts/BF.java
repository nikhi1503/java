import java.util.ArrayList;
import java.util.List;

public class BF {
    public static boolean canDivideIntoPairs(int[] nums) {
        List<Integer> list = new ArrayList<>();
        
        for (int num : nums) {
            if (list.contains(num)) {
                list.remove((Integer) num); // Remove first occurrence
            } else {
                list.add(num); // Add to list if not found
            }
        }
        
        return list.isEmpty(); // If all pairs are formed, return true
    }

    public static void main(String[] args) {
        int[] nums1 = {3, 2, 3, 2, 2, 2};
        System.out.println(canDivideIntoPairs(nums1)); // Output: true

        int[] nums2 = {1, 2, 3, 4};
        System.out.println(canDivideIntoPairs(nums2)); // Output: false
    }
}


//o(n^2) 
