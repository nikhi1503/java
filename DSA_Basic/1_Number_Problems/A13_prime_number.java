

public class A13_prime_number {
    public static void main(String[] args) {
        prime(17);
        
    }
    public static void prime(int num) {
        int flag=0;
        for(int i=2;i<num;i++){
            if(num%i==0){
                flag=1;
                break;
            }
            
        } 
        if(flag==1){
            System.out.println("Not a prime number");

        }
        else{
            System.out.println("Prime number");
        } 

        
    }
    
}
