import java.util.Scanner;

public class palidrum {
    public static boolean   palidrumm(int n)
    {
        int nocopy=n;
        
        int rev=0;
        while(nocopy!=0){
            int rem =nocopy%10;
            
            rev=rev*10+rem;
            nocopy=nocopy/10;
            

        }
        if(n==rev){
        return true;
        }
        return false;


        
    
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter your number ; ");
        int a=sc.nextInt();
        if(palidrumm(a)){
            System.out.println("palidrum");
        }
        else{
            System.out.println("not palidrum");
        }
    }
}
