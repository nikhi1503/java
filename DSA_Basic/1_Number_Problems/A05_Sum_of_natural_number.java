

public class A05_Sum_of_natural_number {
    public static void main(String[] args) {
        sumOfNaturalNumber(3);
        
    }
    public static void sumOfNaturalNumber(int num) {
        int sum=0;
        for(int i=1;i<=num;i++){
            sum=sum+i;
        }
        System.out.println("Sum of natural number is = "+ sum);
        
    }
    
}
