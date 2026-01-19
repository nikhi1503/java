public class A13_rotate_string {
    
    // Method to check if one string is a rotation of another
    public static boolean rotateString(String s, String goal) {
        // If lengths are different, can't be rotations
        if (s.length() != goal.length()) return false;

        // Concatenate s with itself and check if goal is a substring
        String doubleS = s + s;
        return doubleS.contains(goal);
    }

    // Main method to test the function
    public static void main(String[] args) {
        String s1 = "abcde";
        String goal1 = "cdeab";
        System.out.println("Example 1: " + rotateString(s1, goal1)); // true

        String s2 = "abcde";
        String goal2 = "abced";
        System.out.println("Example 2: " + rotateString(s2, goal2)); // false
    }
}
