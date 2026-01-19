
import java.util.*;

public class BF {
    public static void main(String[] args) {
        System.out.println("Enter the array size");
        try (Scanner kcc = new Scanner(System.in)) {
            int n=kcc.nextInt();
            int arr[]=new int[n];
            System.out.println("Enter the array elements");
            for (int i = 0; i < n-1; i++) {
                arr[i]=kcc.nextInt();
            }
            System.out.println("The missing number is : " + missing(arr, n));
        }
        
    }
    public static int missing(int arr[],int n){
        for(int i=1;i<=n;i++){
             int flag =0;
             for(int j=0;j<n;j++){
                if(arr[j]==i){
                    flag=1;
                    break;
                }
             }
            if(flag==0){
                        return i;
             }
       
        }
        return -1;
    }
    
}
