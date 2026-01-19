public class A11_armstrong_number{
    public static void main(String[] args) {
        armstrong(153);
        
    }
    public static void armstrong(int num){
        int sum=0;
        int temp=num;
        while(num>0){
            int mod=num%10;
            sum = sum + (int)Math.pow(mod, 3);

            num=num/10;
        }
        if(temp==sum){
            System.out.println("It is a armstrong number");
        }
        else{
            System.out.println("Not");
        }
    }
}