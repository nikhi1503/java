public class p4_Valid_paranthesis_string{
    public boolean checkValidString(String s) {
        int low = 0;  // min number of open brackets
        int high = 0; // max number of open brackets

        for (char c : s.toCharArray()) {
            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low--;
                high--;
            } else { // c == '*'
                low--;   // assume * is ')'
                high++;  // assume * is '('
            }

            if (high < 0) {
                return false; // too many closing brackets
            }

            // We can't have negative open brackets
            if (low < 0) {
                low = 0;
            }
        }

        // If min open brackets is 0, it’s balanced
        return low == 0;
    }
     public static void main(String[] args) {
       p4_Valid_paranthesis_string checker = new p4_Valid_paranthesis_string();

        // Sample test cases
        String s1 = "(*))";
        String s2 = "(*()";
        String s3 = "((*)";
        String s4 = "(((*)";
        String s5 = "(*()())*";

        System.out.println("Test 1: " + checker.checkValidString(s1)); // true
        System.out.println("Test 2: " + checker.checkValidString(s2)); // true
        System.out.println("Test 3: " + checker.checkValidString(s3)); // true
        System.out.println("Test 4: " + checker.checkValidString(s4)); // false
        System.out.println("Test 5: " + checker.checkValidString(s5)); // true
    }
}
