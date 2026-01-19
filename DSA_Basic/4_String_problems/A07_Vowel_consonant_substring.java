import java.util.*;
public class A07_Vowel_consonant_substring {

    public static int countSubstrings(String word, int k) {
        Map<Character, Integer> vowelCount = new HashMap<>();
        vowelCount.put('a', 0);
        vowelCount.put('e', 0);
        vowelCount.put('i', 0);
        vowelCount.put('o', 0);
        vowelCount.put('u', 0);

        int n = word.length();
        int left = 0, validLeft = 0;
        int consonantCount = 0;
        int result = 0;

        for (int right = 0; right < n; right++) {
            char ch = word.charAt(right);
            
            // Update counts
            if (isVowel(ch)) {
                vowelCount.put(ch, vowelCount.get(ch) + 1);
            } else {
                consonantCount++;
            }

            // Shrink window if consonant count exceeds k
            while (consonantCount > k) {
                char leftChar = word.charAt(left);
                if (isVowel(leftChar)) {
                    vowelCount.put(leftChar, vowelCount.get(leftChar) - 1);
                } else {
                    consonantCount--;
                }
                left++;
            }

            // Adjust validLeft to minimum left such that all vowels present
            validLeft = left;
            while (validLeft <= right && allVowelsPresent(vowelCount)) {
                validLeft++;
            }
            validLeft--; // Step back to last valid position

            // If all vowels present and consonant count == k, add valid substrings count
            if (validLeft >= left && consonantCount == k) {
                result += (validLeft - left + 1);
            }
        }

        return result;
    }

    // Helper function to check if a character is a vowel
    private static boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    // Helper function to check if all vowels are present at least once
    private static boolean allVowelsPresent(Map<Character, Integer> vowelCount) {
        for (char vowel : "aeiou".toCharArray()) {
            if (vowelCount.get(vowel) == 0) return false;
        }
        return true;
    }

    // Driver code to test the function
    public static void main(String[] args) {
        String word = "aeioubcdf";
        int k = 2;
        System.out.println(countSubstrings(word, k));  // Output depends on valid substrings
    }
}