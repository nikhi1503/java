// Definition for a binary tree node.
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class p5_check_bst_bt {

    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isValidBST(TreeNode node, long min, long max) {
        if (node == null) return true;

        // The current node's value must be within the range
        if (node.val <= min || node.val >= max) return false;

        // Check recursively for left and right subtrees with updated ranges
        return isValidBST(node.left, min, node.val) &&
               isValidBST(node.right, node.val, max);
    }

    // Sample usage
    public static void main(String[] args) {
        /*
         * Example Tree:
         *      5
         *     / \
         *    3   7
         *   / \   \
         *  2   4   8
         */

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(8);

        p5_check_bst_bt validator = new p5_check_bst_bt();
        boolean result = validator.isValidBST(root);
        System.out.println("Is the tree a valid BST? " + result);
    }
}
