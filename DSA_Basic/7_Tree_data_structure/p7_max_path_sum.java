class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}

public class p7_max_path_sum {
    private int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxGain(root);
        return maxSum;
    }

    private int maxGain(TreeNode node) {
        if (node == null) return 0;

        // Recursively get the max gain from left and right subtrees
        int leftGain = Math.max(maxGain(node.left), 0);  // ignore negative paths
        int rightGain = Math.max(maxGain(node.right), 0);

        // Path through the current node (could be a candidate for max path)
        int currentMaxPath = node.val + leftGain + rightGain;

        // Update the global max if this path is better
        maxSum = Math.max(maxSum, currentMaxPath);

        // For recursion: return max gain if continuing the path upward
        return node.val + Math.max(leftGain, rightGain);
    }
    public static void main(String[] args) {
        /*
             -10
             /  \
            9   20
               /  \
              15   7
        */

        TreeNode root = new TreeNode(-10);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

          p7_max_path_sum solution = new p7_max_path_sum();
        int result = solution.maxPathSum(root);
        System.out.println("Maximum Path Sum: " + result); // Output: 42
    }
}
