import java.util.Scanner;

public class BF_and_OS {
    public static String reverseWordsBruteForce(String s) {
        String[] words = s.trim().split("\\s+");
        String result = "";
        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i] + (i > 0 ? " " : "");
        }
        return result;
    }

    public static String reverseWordsOptimal(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) result.append(" ");
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        scanner.close();
        
        System.out.println("Brute Force Output: " + reverseWordsBruteForce(input));
        System.out.println("Optimal Output: " + reverseWordsOptimal(input));
    }
}
