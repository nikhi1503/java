package recurtion;
import java.util.*;
public class sumofNnumber {
    public static int sumofnumber(int n){
        if(n==1) return 1 ;
        int sum=sumofnumber(n-1);
        int finalsum =n+sum;
        
        return finalsum;
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        sumofnumber(n);
        System.out.println(sumofnumber(n));

    }
   


    
}
