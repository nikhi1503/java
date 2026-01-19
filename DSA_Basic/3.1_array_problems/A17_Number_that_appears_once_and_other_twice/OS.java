import java.util.*;

public class OS {

    public static void main(String[] args) {
        System.out.println("Enter the array size");
        Scanner kcc=new Scanner(System.in);
        int n=kcc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the array elements");
         for (int i = 0; i < n; i++) {
              arr[i]=kcc.nextInt();
            }
         System.out.println("The number " + checking(arr, n) +  " occurs once"  );
         kcc.close();
        
    }
    public static int checking(int arr[],int n){
        int xor=0;
        for(int i=0;i<n;i++){
            xor=xor^arr[i];
        }
        return xor;
    }

    
}

//TC:O(N) SC:O(1)
