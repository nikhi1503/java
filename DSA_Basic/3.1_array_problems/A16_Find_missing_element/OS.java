

import java.util.*;

public class OS {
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
    public static int missing(int arr[],int n) {
       int sum1=(n*(n+1))/2;
       int sum2=0;
       for(int i=0;i<n;i++){
        sum2=sum2+arr[i];
       }
       int miss=sum1-sum2;
       return miss;
        
    }
    
}


//Time Complexity: O(N), where N = size of array+1.
//Reason: Here, we need only 1 loop to get the sum of the array elements. The loop runs for approx. N times. So, the time complexity is O(N).
//Space Complexity: O(1) as we are not using any extra space.