public class BF {
    public static int uniquePaths(int i, int j, int m, int n) {
        // Base case: Reached the bottom-right corner
        if (i == m - 1 && j == n - 1) {
            return 1;
        }
        // Out of bounds
        if (i >= m || j >= n) {
            return 0;
        }
        // Recursive calls: move down and right
        int down = uniquePaths(i + 1, j, m, n);
        int right = uniquePaths(i, j + 1, m, n);

        return down + right;
    }

    public static void main(String[] args) {
        int m = 3; // Rows
        int n = 3; // Columns

        // Start from the top-left corner (0, 0)
        int result = uniquePaths(0, 0, m, n);
        System.out.println("Number of unique paths: " + result);
    }
    

}
//O(2^(m+n)) O(m+n)
