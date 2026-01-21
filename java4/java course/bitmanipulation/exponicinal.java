package bitmanipulation;

public class exponicinal {
   public static void main(String[] args) {
    
    int num=4;
    int power=3;
    int result=1;
    while(power!=0){
        if(power%2==1){
            result=result*num;
            }
            power=power/2;
            num=num*num;
            }
            System.out.println(result);
            }
            }
