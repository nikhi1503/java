

import java.util.Scanner;

public class BF {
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
        
        for(int i=0;i<n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(arr[j]==arr[i]){
                    count++;
                }

            }
            if(count==1){
                return arr[i];
            }

        }
        return -1;

    }
    
}
