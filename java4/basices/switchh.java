import java.util.*;
public class switchh {
    public static void main(String[] args) {   
       
        
       /* switch(variable){

            case 1:
            System.out.println("The variable is 1");
            break;
            case 2: 
            System.out.println("The variable is 2");   
            break;
            default:
            System.out.println("The variable is not 1 or 2");


        }*/
        Scanner but=new Scanner(System.in);
        int button=but.nextInt( );
        
        switch(button){
            case 1:
            System.out.println("hello");
            break;
            case 2:
            System.out.println("namaskara");
            break;
            case 3:
            System.out.println("namaste");
            break;
            default:
            System.err.println("unknow number");
        }
    }
}
