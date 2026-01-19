import java.util.Scanner;

public class A19_string_to_integer {
    public static int myAtoi(String s) {
        int i = 0, n = s.length();
        int sign = 1;
        long result = 0; // Use long to detect overflow early

        // Step 1: Skip leading whitespaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Step 2: Check for '+' or '-' sign
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        // Step 3: Read digits and build the number
        while (i < n && Character.isDigit(s.charAt(i))) {
            result = result * 10 + (s.charAt(i) - '0');

            // Step 4: Clamp to 32-bit signed integer range
            if (sign * result < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            } else if (sign * result > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            i++;
        }

        return (int)(sign * result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string to convert to integer: ");
        String input = sc.nextLine();
        int result = myAtoi(input);
        System.out.println("Converted integer: " + result);
    }
}
