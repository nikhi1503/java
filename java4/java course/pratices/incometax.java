package pratices;
import java.util.*;

public class incometax {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int income=sc.nextInt();
        int txt;
        if(income<500000   ){
            txt = income*0;
            
        }
        else if(income >=500000 && income<=1000000){
            txt= (int)(income * 0.2);

        }
        else  {
           txt= (int)(income*.3);
        }
        System.out.println("tax is :  "  +  txt);



        

    }
}
