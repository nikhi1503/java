/**
 * conditional
 */
import java.util.*;
public class conditional {

    public static void main(String[] args) {
        Scanner name =new Scanner(System.in);
        int age  = name.nextInt();

        
       if (age>18) {
        System.out.println("adult");
       }
       else 
       {
        System.out.println("not adult");
          }
}
}