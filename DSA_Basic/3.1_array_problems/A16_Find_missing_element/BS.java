

import java.util.*;

public class BS {
    public static void main(String[] args) {
        System.out.println("Enter the array size");
        Scanner kcc= new Scanner(System.in);
        int n=kcc.nextInt();
        int arr[]= new int[n];
        System.out.println("Enetr the array elements");
        for (int i = 0; i < n; i++) {
            arr[i]=kcc.nextInt();
        }
        System.out.println("The missing number is : " + missing(arr, n));
         kcc.close();
        
    }
    public static int missing(int arr[],int n){
        int hash[]=new int[n+1];
        for(int i=0;i<n-1;i++){
            hash[arr[i]]++;
        }
        for(int i=1;i<=n;i++){
            if(hash[i]==0){
                return i;
            }
        }
     return -1;   
    }
    

    
}

//TC:O(2*n)
//SC:O(N)