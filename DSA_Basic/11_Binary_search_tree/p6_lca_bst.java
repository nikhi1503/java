class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class p6_lca_bst{

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // Make sure p's value is less than q's value for simplicity
        if (p.val > q.val) {
            TreeNode temp = p;
            p = q;
            q = temp;
        }

        while (root != null) {
            if (q.val < root.val) {
                // Both nodes are in the left subtree
                root = root.left;
            } else if (p.val > root.val) {
                // Both nodes are in the right subtree
                root = root.right;
            } else {
                // This node is the split point → LCA found
                return root;
            }
        }
        return null; // This line shouldn't be reached in a valid BST
    }

    // Sample test
    public static void main(String[] args) {
        /*
         * Example BST:
         *         6
         *        / \
         *       2   8
         *      / \ / \
         *     0  4 7  9
         *       / \
         *      3   5
         */
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        TreeNode p = root.left;           // Node 2
        TreeNode q = root.left.right;     // Node 4

        p6_lca_bst lcaFinder = new p6_lca_bst();
        TreeNode lca = lcaFinder.lowestCommonAncestor(root, p, q);

        System.out.println("Lowest Common Ancestor of " + p.val + " and " + q.val + " is: " + lca.val);
    }
}
