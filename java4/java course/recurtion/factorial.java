package recurtion;

public class factorial {

    public static int  fact(int num){
        if(num==0) return 1;
        int fnm1=fact(num-1);
        int fn =num*fact(num-1);
        return fn;

    }

    public static void main(String args[]){
        int number =5;
        fact(number);
        System.out.println(fact(number));

        }
    
}
