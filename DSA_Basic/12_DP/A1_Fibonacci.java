public class A1_Fibonacci{

    static int[] dp = new int[100]; // Adjust size if needed

    // Recursive function with memoization
    static int fibonacci(int n) {
        if (n <= 1)
            return n;

        // If already computed, return stored result
        if (dp[n] != 0)
            return dp[n];

        // Otherwise, compute and store it
        dp[n] = fibonacci(n - 1) + fibonacci(n - 2);
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 8;

        int result = fibonacci(n);
        System.out.println("Fibonacci number at position " + n + " is: " + result);
    }
}
