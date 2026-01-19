public class A15_n_odd_number{
    public static void odd(int n){
        for(int i=1;i<n*2;i=i+2){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args){
        odd(8);
    }
}