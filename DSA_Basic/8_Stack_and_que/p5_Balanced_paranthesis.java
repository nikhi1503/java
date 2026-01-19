import java.util.*;

class p5_Balanced_paranthesis {

    public static boolean isValid(String s) {
        Stack<Character> st = new Stack<Character>();

        for (char it : s.toCharArray()) {
            if (it == '(' || it == '[' || it == '{') {
                st.push(it);
            } else {
                if (st.isEmpty()) {
                    return false;
                } else {
                    char ch = st.pop();
                    if ((it == ')' && ch == '(') || (it == ']' && ch == '[') || (it == '}' && ch == '{')) {
                        continue;
                    } else {
                        return false;
                    }
                }
            }
        }

        return st.isEmpty();
    }

    public static void main(String[] args) {
        String s = "()[{}()]";
        if (isValid(s) == true) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }
}


//TC:o(n)



/*brute force
public class ValidParenthesesBruteForce {
    public static boolean isValid(String s) {
        while (s.contains("()") || s.contains("{}") || s.contains("[]")) {
            s = s.replace("()", "").replace("{}", "").replace("[]", "");
        }
        return s.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()"));       // Output: true
        System.out.println(isValid("()[]{}"));   // Output: true
        System.out.println(isValid("(]"));       // Output: false
        System.out.println(isValid("([)]"));     // Output: false
        System.out.println(isValid("{[]}"));     // Output: true
    }
}*/
