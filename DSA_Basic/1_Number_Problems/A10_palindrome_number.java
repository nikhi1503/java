

public class A10_palindrome_number {
    public static void main(String[] args) {
        reverse(121);
    }
    public static void reverse(int num){
        int rev=0;
        int temp=num;
        while(num>0){
            int mod=num%10;
            rev=rev*10+mod;
            num=num/10;
        }
        if(rev==temp){
            System.out.println("It is palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
    
}
    
