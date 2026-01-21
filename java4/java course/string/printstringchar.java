package string;
import java.util.*;

public class printstringchar {
    public static void prntletter(String str) {
        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }
        System.out.println();
        
        //length of string

        System.out.println(str.length());
    }
    
    public static void main(String[] args) {
        String name="nikhil";
        prntletter(name);
    
    }        
    
}
