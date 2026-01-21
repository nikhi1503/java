import java.util.*;
public class evenodd {
    public static void main(String[] args) 
    {
        Scanner num = new Scanner(System.in);
        int x =num.nextInt();
        if (x%2==0) {
            System.err.println("even");

        }else{
            System.out.println("odd");
        }
    }
}
