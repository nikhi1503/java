import java.util.*;

public class basics{
    public static int hello() {
        System.out.println("Hello, World!");
        System.out.println("hello");
        return 9;    
    }
public static int calculatesum(int num1,int num2){
    int sum = num1 + num2;
    
        
    return sum;

}
public static int multiply(int a ,int b){
    int product =a*b;
    return product;
}
public static int factorial(int n){
    
    int fact =1;
    for(int i=1;i<=n;i++){
        fact=fact*i;
        
    }
    return fact;
}
public static int binco(int n ,int r){
    int nfact=factorial(n);
    int rfact=factorial(r);
    int nrfact=factorial(n-r);
    int binco = nfact/(rfact*nrfact);
    return binco;
}
    public static void main(String[] args) {
        
        System.out.println(binco(5,2));

        
    }
}