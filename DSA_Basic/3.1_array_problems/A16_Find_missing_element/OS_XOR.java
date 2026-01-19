package p3_Array_problems.A16_Find_missing_element;
//XOR of two same numbers is always 0 i.e. a ^ a = 0. ←Property 1.
//XOR of a number with 0 will result in the number itself i.e. 0 ^ a = a.  ←Property 2
import java.util.*;

public class OS_XOR {
    public static void main(String[] args) {
        System.out.println("Enter the array size");
        Scanner kcc= new Scanner(System.in);
        int n=kcc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enetr the array elements");
        for (int i = 0; i < n-1; i++) {
            arr[i]=kcc.nextInt();
        }
        System.out.println("The missing number is : " + missing(arr, n));
         kcc.close();
    }
    public static int missing(int []a, int N) {

        int xor1 = 0, xor2 = 0;

        for (int i = 0; i < N - 1; i++) {
            xor2 = xor2 ^ a[i]; // XOR of array elements
            xor1 = xor1 ^ (i + 1); //XOR up to [1...N-1]
        }
        xor1 = xor1 ^ N; //XOR up to [1...N]

        return (xor1 ^ xor2); // the missing number
    }
    
}
