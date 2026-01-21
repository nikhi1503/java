package recurtion;

public class fibanacci {
    public static int  fib(int n){
         // base case 
    if(n==0||n==1){
        return n;
    }
    int fbc1=fib(n-1);
    int fbc2=fib(n-2);
    int fn =fbc1+fbc2;
    return fn;

    }
    public static void main(String args[]){
        int num=8;
        fib(num);
        System.out.println(fib(num));
    }
   
    
}
 