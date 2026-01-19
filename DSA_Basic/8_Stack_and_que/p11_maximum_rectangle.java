import java.util.Stack;

class p11_maximum_rectangle {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) return 0;

        int ans = 0;
        int[] arr = new int[matrix[0].length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == '0') {
                    arr[j] = 0;
                } else {
                    arr[j]++;
                }
            }
            ans = Math.max(ans, largestHistogram(arr));
        }
        return ans;
    }

    public static int largestHistogram(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int ans = 0;

        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[i] < arr[st.peek()]) {
                int h = arr[st.pop()];
                int r = i;
                if (st.isEmpty()) {
                    ans = Math.max(ans, h * r);
                } else {
                    int l = st.peek();
                    ans = Math.max(ans, h * (r - l - 1));
                }
            }
            st.push(i);
        }

        int r = arr.length;
        while (!st.isEmpty()) {
            int h = arr[st.pop()];
            if (st.isEmpty()) {
                ans = Math.max(ans, h * r);
            } else {
                int l = st.peek();
                ans = Math.max(ans, h * (r - l - 1));
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        char[][] matrix = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}
        };

        System.out.println("Maximum Rectangle Area: " + sol.maximalRectangle(matrix));
    }
}
