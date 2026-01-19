import java.util.Stack;

public class BF {
    public String removeKdigits(String num, int k) {
        if (num.length() == k) return "0"; // Edge case: remove all digits
        
        Stack<Character> stack = new Stack<>();
        
        for (char digit : num.toCharArray()) {
            while (!stack.isEmpty() && k > 0 && stack.peek() > digit) {
                stack.pop(); // Remove the larger digit to get a smaller number
                k--;
            }
            stack.push(digit);
        }
        
        // Remove remaining k digits if necessary (e.g., if digits are in increasing order)
        while (k > 0 && !stack.isEmpty()) {
            stack.pop();
            k--;
        }
        
        // Build the result string
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        
        result.reverse(); // Stack outputs in reverse order
        
        // Remove leading zeros
        while (result.length() > 1 && result.charAt(0) == '0') {
            result.deleteCharAt(0);
        }
        
        return result.length() == 0 ? "0" : result.toString();
    }

    public static void main(String[] args) {
        BF sol = new BF();
        System.out.println(sol.removeKdigits("1432219", 3)); // Output: "1219"
        System.out.println(sol.removeKdigits("10200", 1));   // Output: "200"
        System.out.println(sol.removeKdigits("10", 2));      // Output: "0"
    }
}
