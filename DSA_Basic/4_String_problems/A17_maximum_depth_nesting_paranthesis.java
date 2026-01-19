import java.util.*;
public class A17_maximum_depth_nesting_paranthesis{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the string");
        String s=scanner.nextLine();
        scanner.close();
        int result =maxNestedparanthesis(s);
        System.out.println("Answer"+result);


        
    }
    public static int maxNestedparanthesis(String s){
        int currentDepth=0,maxDepth=0;
        for (char c:s.toCharArray()){
            if(c=='('){
                currentDepth++;
                maxDepth=Math.max(currentDepth, maxDepth);
            }
            else if(c==')'){
                currentDepth--;

            }
        }
        return maxDepth;
    }

}