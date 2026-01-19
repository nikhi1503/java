public class BF {
    public int characterReplacement(String s, int k) {
        int left = 0, maxCount = 0, maxLength = 0;
        int[] freq = new int[26];  // To store character frequencies

        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;  
            maxCount = Math.max(maxCount, freq[s.charAt(right) - 'A']);  

            // If window size - maxCount > k, then shrink the window
            while ((right - left + 1) - maxCount > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        LongestRepeatingCharacterReplacement solver = new LongestRepeatingCharacterReplacement();
        System.out.println(solver.characterReplacement("ABAB", 2)); // Output: 4
        System.out.println(solver.characterReplacement("AABABBA", 1)); // Output: 4
    }
}
