import java.util.HashSet;
import java.util.Scanner;

public class BF {
    public static int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        int n = s.length();
        
        for (int i = 0; i < n; i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = i; j < n; j++) {
                if (set.contains(s.charAt(j))) {
                    break;
                }
                set.add(s.charAt(j));
                maxLength = Math.max(maxLength, j - i + 1);
            }
        }
        
        return maxLength;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = scanner.nextLine();
        System.out.println("Length of longest substring without repeating characters: " + lengthOfLongestSubstring(s));
        scanner.close();
    }
}
