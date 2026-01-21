package pratices; 
import java.util.*;
public class whiles {
    /**
     * @param args
     */
    public static void main(String args[]){
        // int counter=0;
        // while(counter <=100){
            
        //                 System.out.println("hello nikhil");
        //                 counter++;

        // int num=1;
        // while(num<=10){
        //     System.out.println(num);
        //     num++;

        
        // }
        Scanner sc =new Scanner(System.in);
        int n =sc.nextInt();
        int i=1;
        int sum=0;
        while(i<=n){
            
            sum=i+sum;
            i++;
            
        }
        System.out.println(sum);
        
    
    }
}
