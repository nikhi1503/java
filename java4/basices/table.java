import java.util.*;
public class table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
       /* for(int i=1;i<11;i++){
         System.out.println(n 1+ " * "+  i  +" = "+ n*i);
        
        }*/
       // for(; ;){
         //   System.out.println("nikhil");
        // Print all even numbers till n.

        // for(int i=2;i<=n;i=i+2)
       //  System.out.println(i);10
      for(int i=2;i<Math.sqrt(n);i++){
        if(n%i==0){
          System.out.println(" not prime");
        return;}
          else{
          System.out.println("prime");
          }
      }
        



            }
}
