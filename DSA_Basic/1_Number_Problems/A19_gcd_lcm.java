import java.util.*;
public class A19_gcd_lcm{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1= sc.nextInt();
        int num2= sc.nextInt();
        int gcd = findGCD(num1, num2);
        int lcm=findlcm(num1,num2);
        System.out.println(gcd);
        System.out.println(lcm);

    }
    public static int findGCD(int num1,int num2) {
        int a=num1,b=num2;
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
        
    }
    public static int findlcm(int num1,int num2) {
        int lcm= (num1*num2)/findGCD(num1,num2);
        return lcm;

    }    
}