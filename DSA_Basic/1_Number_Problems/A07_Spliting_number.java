

public class A07_Spliting_number {
    public static void main(String[] args) {
        splitting(145);
        
    }
    public static void splitting(int num) {
        int rev=0;
        while(num>0){
            int mod=num%10;
            rev=rev*10+mod;
            num=num/10;
        }
        while(rev>0){
           int mod= rev%10;
           System.out.print(mod+" ");
           rev=rev/10;
        }
        
        
    }
}
