//First tthing we need to sort the array  in ascending order.So that we can get second largest 
package p3_Array_problems.A10_Find_second_largest_and_second_smallest;

import java.util.Arrays;

public class BF {
    {
 public static void getElements(int[] arr, int n){
	if (n == 0 || n==1)
	{
		System.out.print(-1);
		System.out.print(" ");
		System.out.print(-1);
		System.out.print("\n");
	}
	Arrays.sort(arr);
	int small = arr[1];
	int large = arr[n - 2];
	System.out.println("Second smallest is "+small);
	System.out.println("Second largest is "+large);
}
public static void main(String[] args)
{
	int[] arr = {1, 2, 4, 6, 7, 5};
	int n = arr.length;
	getElements(arr, n);
}
    
}
