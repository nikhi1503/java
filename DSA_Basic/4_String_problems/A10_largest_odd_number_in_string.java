import java.util.Scanner;

public class A10_largest_odd_number_in_string {
    public static String largestOddSubstring(String num) {
        for (int i = num.length() - 1; i >= 0; i--) {
            if ((num.charAt(i) - '0') % 2 == 1) { // Check if the digit is odd  
                return num.substring(0, i + 1);
            }
        }
        return ""; // No odd number found
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number string: ");
        String num = scanner.next();
        scanner.close();

        String result = largestOddSubstring(num);
        System.out.println("Largest odd integer substring: " + result);
    }
}


/*
'0' -> 48
'1' -> 49m
'2' -> 50
'3' -> 51
'4' -> 52
'5' -> 53
'6' -> 54
'7' -> 55
'8' -> 56
'9' -> 57
*/
