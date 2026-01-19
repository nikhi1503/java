import java.util.*;

public class A18_roman_to_integer{
    public static int romanToInt(String s) {
        Map<Character, Integer> roman = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
        );

        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int currentVal = roman.get(s.charAt(i));
            int nextVal = (i < s.length() - 1) ? roman.get(s.charAt(i + 1)) : 0;

            if (currentVal < nextVal) {
                total -= currentVal; // Subtract if smaller than the next
            } else {
                total += currentVal;
            }
        }

        return total;
    }

    public static void main(String[] args) {
        System.out.println(romanToInt("III"));      // 3
        System.out.println(romanToInt("LVIII"));    // 58
        System.out.println(romanToInt("MCMXCIV"));  // 1994
    }
}
