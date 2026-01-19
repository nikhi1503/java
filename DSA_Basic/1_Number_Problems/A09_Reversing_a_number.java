

public class A09_Reversing_a_number {
    public static void main(String[] args) {
        reverse(143);
    }
    public static void reverse(int num){
        int rev=0;
        while(num>0){
            int mod=num%10;
            rev=rev*10+mod;
            num=num/10;
        }
        System.out.println(rev);
    }
    
}
