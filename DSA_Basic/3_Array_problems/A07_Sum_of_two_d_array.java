package p3_Array_problems;

public class A07_Sum_of_two_d_array {

 
  // Function to calculate sum
  // of elements in 2d array
  static int sum(int arr[][])
  {
    int i, j;
    int sum = 0;
    int M=3;
    int N=3;
 
    // Finding the sum
    for (i = 0; i < M; ++i) {
      for (j = 0; j < N; ++j) {
        // Add the element
        sum = sum + arr[i][j];
      }
    }
    return sum;
  }
 
  public static void main (String[] args)
  {
    
    int arr[][]= {{2,3,4},
                   {3,4,5},
                    {6,7,8}

    };
 
   
 
    // Get sum
    System.out.println(sum(arr));
  }
}

