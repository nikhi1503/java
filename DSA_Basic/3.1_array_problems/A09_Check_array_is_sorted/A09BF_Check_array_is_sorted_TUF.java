package p3_Array_problems.A09_Check_array_is_sorted;

public class A09BF_Check_array_is_sorted_TUF {
    static boolean isSorted(int arr[], int n) {
        for (int i = 0; i < n; i++) {
          for (int j = i + 1; j < n; j++) {
            if (arr[j] < arr[i])
              return false;
          }
        }
    
        return true;
      }
    
      public static void main(String args[]) {
         int arr[] = {1, 2, 3, 4, 5}, n = 5;
    
         System.out.println(isSorted(arr, n));
        } 
}
    
//TC:o(n^2) SC:(1)


