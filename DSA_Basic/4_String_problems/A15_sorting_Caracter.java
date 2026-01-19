import java.util.*;

public class A15_sorting_Caracter {

    public static String frequencySort(String s) {
        // Step 1: Count the frequency of each character
        Map<Character, Integer> frequencyMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        // Step 2: Use a max-heap to sort characters by frequency
        PriorityQueue<Map.Entry<Character, Integer>> maxHeap = new PriorityQueue<>(
            (a, b) -> b.getValue() - a.getValue()  // Compare by frequency in descending order
        );

        // Add all the characters to the heap
        maxHeap.addAll(frequencyMap.entrySet());

        // Step 3: Build the result string by repeating characters according to their frequency
        StringBuilder result = new StringBuilder();
        while (!maxHeap.isEmpty()) {
            Map.Entry<Character, Integer> entry = maxHeap.poll();
            char c = entry.getKey();
            int count = entry.getValue();
            for (int i = 0; i < count; i++) {
                result.append(c);  // Append the character 'count' times
            }
        }

        return result.toString();
    }

    // Main method to test
    public static void main(String[] args) {
        System.out.println(frequencySort("tree"));    // Output: "eert" or "eetr"
        System.out.println(frequencySort("cccaaa"));  // Output: "aaaccc" or "cccaaa"
        System.out.println(frequencySort("Aabb"));    // Output: "bbAa" or "bbaA"
    }
}
