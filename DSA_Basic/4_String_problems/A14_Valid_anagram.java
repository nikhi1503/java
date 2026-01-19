public class A14_Valid_anagram{

    public static boolean isAnagram(String s, String t) {
        // Step 1: Length check
        if (s.length() != t.length()) return false;

        // Step 2: Frequency array for 26 lowercase letters
        int[] count = new int[26];

        // Step 3: Count characters from s and subtract for t
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;  // Increment for s
            count[t.charAt(i) - 'a']--;  // Decrement for t
        }

        // Step 4: Verify all counts are zero
        for (int c : count) {
            if (c != 0) return false;
        }

        return true;
    }

    // Main method to test
    public static void main(String[] args) {
        String s1 = "anagram", t1 = "nagaram";
        System.out.println("Example 1: " + isAnagram(s1, t1)); // true

        String s2 = "rat", t2 = "car";
        System.out.println("Example 2: " + isAnagram(s2, t2)); // false
    }
}
