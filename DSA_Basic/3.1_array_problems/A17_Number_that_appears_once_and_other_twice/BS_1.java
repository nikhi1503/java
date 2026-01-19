import java.util.*;

public class BS_1 {
    public static void main(String[] args) {
        System.out.println("Enter the array size");
        Scanner kcc=new Scanner(System.in);
        int n=kcc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the array elements");
         for (int i = 0; i < n; i++) {
              arr[i]=kcc.nextInt();
            }
         System.out.println("The number " +checking(arr, n) +  " occurs once"  );
         kcc.close();
        
    }
    public static int checking(int arr[],int n){
     

        int maxi = arr[0];
        for (int i = 0; i < n; i++) {
            maxi = Math.max(maxi, arr[i]);
        }

        int[] hash = new int[maxi + 1];
        for (int i = 0; i < n; i++) {
            hash[arr[i]]++;
        }

        //Find the single element and return the answer:
        for (int i = 0; i < n; i++) {
            if (hash[arr[i]] == 1)
                return arr[i];
        }

   
        return -1;
    }
}

//Time Complexity: O(N)+O(N)+O(N), where N = size of the array
//Reason: One O(N) is for finding the maximum, the second one is to hash the elements and the third one is to search the single element in the array.

//Space Complexity: O(maxElement+1) where maxElement = the maximum element of the array.
