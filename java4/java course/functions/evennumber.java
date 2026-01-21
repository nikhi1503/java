import java.util.Scanner;

public class evennumber {
    
    public static boolean evennumber(int n){
        if(n%2==0){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number "+" ");
        int a=sc.nextInt();
        if(evennumber(a)){
            System.out.println(a+" is even number");
        }
        else{
            System.out.println(a+" is odd number");
        }
    }
    
}
