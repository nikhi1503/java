
import java.util.*;

public class OS {
    public static List<int[]> twoSum(int n, int[] arr, int target) {
        Arrays.sort(arr); // Sort the array
        int left = 0, right = n - 1;
        List<int[]> result = new ArrayList<>();

        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                result.add(new int[]{arr[left], arr[right]});
                left++; // Move left pointer
                right--; // Move right pointer to find other pairs
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 5;
        int[] arr = {2, 6, 5, 8, 11};
        int target = 14;
        
        List<int[]> pairs = twoSum(n, arr, target);
        
        if (pairs.isEmpty()) {
            System.out.println("No pairs found.");
        } else {
            System.out.println("Pairs that sum to " + target + ":");
            for (int[] pair : pairs) {
                System.out.println(Arrays.toString(pair));
            }
        }
    }
}

