public class A21_phone_key_pad {
    // Mapping for A-Z
    static String[] keypad = {
        "2", "22", "222",       // A, B, C
        "3", "33", "333",       // D, E, F
        "4", "44", "444",       // G, H, I
        "5", "55", "555",       // J, K, L
        "6", "66", "666",       // M, N, O
        "7", "77", "777", "7777", // P, Q, R, S
        "8", "88", "888",       // T, U, V
        "9", "99", "999", "9999"  // W, X, Y, Z
    };

    public static String convertToKeypad(String s) {
        StringBuilder result = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (c == ' ') {
                result.append("0");  // space maps to 0
            } else {
                int index = c - 'A'; // find position in mapping
                result.append(keypad[index]);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(convertToKeypad("GEEKSFORGEEKS"));
        // Output: 4333355777733366677743333557777

        System.out.println(convertToKeypad("HELLO WORLD"));
        // Output: 4433555555666096667775
    }
}
