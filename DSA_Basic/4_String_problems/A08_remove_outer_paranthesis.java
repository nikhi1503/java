import java.util.Scanner;

public class A08_remove_outer_paranthesis {
    public static String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int openCount = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' && openCount++ > 0) {
                result.append(c);
            } else if (c == ')' && --openCount > 0) {
                result.append(c);
            }
        }
        
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a valid parentheses string: ");
        String input = scanner.nextLine();
        scanner.close();
        
        System.out.println("Output after removing outermost parentheses: " + removeOuterParentheses(input));
    }
}
