import java.util.*;

public class OS {
    static int largestRectangleArea(int histo[]) {
        Stack<Integer> st = new Stack<>();
        int maxA = 0;
        int n = histo.length;
        for (int i = 0; i <= n; i++) {
            while (!st.empty() && (i == n || histo[st.peek()] >= histo[i])) {
                int height = histo[st.peek()];
                st.pop();
                int width;
                if (st.empty())
                    width = i;
                else
                    width = i - st.peek() - 1;
                maxA = Math.max(maxA, width * height);
            }
            st.push(i);
        }
        return maxA;
    }

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        
        // Taking input for array size
        System.out.print("Enter the number of histogram bars: ");
        int n = scanner.nextInt();
        
        int histo[] = new int[n];
        
        // Taking input for histogram heights
        System.out.println("Enter the heights of the histogram bars: ");
        for (int i = 0; i < n; i++) {
            histo[i] = scanner.nextInt();
        }
        
        scanner.close();
        
        // Finding and printing the largest area
        System.out.println("The largest area in the histogram is " + largestRectangleArea(histo));
    }
}
