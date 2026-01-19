public class A16_sum_of {
    public static void odd(int n){
        double sum=0.0;
        for(int i=1;i<n;i++){
            sum=sum+1.0/i;
            }
        System.out.println(sum);
    }
    public static void main(String[] args){
        odd(5);
        
    }
}
    

