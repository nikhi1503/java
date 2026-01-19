import java.util.*;

public class p1_Assign_cookies {

    public static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g); // Sort greed factors
        Arrays.sort(s); // Sort cookie sizes

        int i = 0, j = 0;
        while (i < g.length && j < s.length) {
            if (s[j] >= g[i]) {
                i++; // Cookie satisfies the child
            }
            j++; // Move to next cookie
        }
        return i;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input for children's greed factors
        System.out.print("Enter number of children: ");
        int n = scanner.nextInt();
        int[] g = new int[n];
        System.out.println("Enter greed factors of children:");
        for (int i = 0; i < n; i++) {
            g[i] = scanner.nextInt();
        }

        // Input for cookie sizes
        System.out.print("Enter number of cookies: ");
        int m = scanner.nextInt();
        int[] s = new int[m];
        System.out.println("Enter sizes of cookies:");
        for (int i = 0; i < m; i++) {
            s[i] = scanner.nextInt();
        }

        int result = findContentChildren(g, s);
        System.out.println("Maximum number of content children: " + result);
    }
}
