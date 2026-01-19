

public class A08_Sum_of_digit {
    public static void main(String[] args) {
        sumofdigit(156);
        
    }
    public static void sumofdigit(int num) {
        int sum=0;
        while(num>0){
           int mod= num%10;
            sum=sum+mod;
           num=num/10;
        }
        System.out.println(sum);
        
    }
    
}
