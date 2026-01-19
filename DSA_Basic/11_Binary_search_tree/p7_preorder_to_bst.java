class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class p7_preorder_to_bst{

    private int index = 0;

    public TreeNode bstFromPreorder(int[] preorder) {
        return buildTree(preorder, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private TreeNode buildTree(int[] preorder, int min, int max) {
        if (index >= preorder.length) return null;

        int val = preorder[index];

        // Check if the value fits the BST constraints
        if (val < min || val > max) return null;

        // Create the current node and move to the next index
        TreeNode root = new TreeNode(val);
        index++;

        // Recursively build the left and right subtrees
        root.left = buildTree(preorder, min, val - 1);
        root.right = buildTree(preorder, val + 1, max);

        return root;
    }

    // Utility method to print inorder traversal (for testing)
    public void printInorder(TreeNode root) {
        if (root == null) return;
        printInorder(root.left);
        System.out.print(root.val + " ");
        printInorder(root.right);
    }

    // Main method for testing
    public static void main(String[] args) {
        p7_preorder_to_bst builder = new p7_preorder_to_bst();

        int[] preorder = {8, 5, 1, 7, 10, 12};
        TreeNode root = builder.bstFromPreorder(preorder);

        System.out.print("Inorder traversal of constructed BST: ");
        builder.printInorder(root);  // Expected output: 1 5 7 8 10 12
    }
}
