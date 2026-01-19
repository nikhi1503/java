

public class A12_Fibonocci_series {
    public static void main(String[] args) {
        fibonacci(5);
        
    }
    public static void fibonacci(int num) {
        int a=0,b=1,c;
        for(int i=0;i<num;i++){
            System.out.println(a +" ");
            c=a+b;
            a=b;
            b=c;
        }

        
    }
    
}
