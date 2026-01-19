public class p12_lca_binary {

    // Definition for a binary tree node.
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Function to find the Lowest Common Ancestor
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }

        if (root == p || root == q) {
            return root;
        }

        TreeNode leftLCA = lowestCommonAncestor(root.left, p, q);
        TreeNode rightLCA = lowestCommonAncestor(root.right, p, q);

        if (leftLCA != null && rightLCA != null) {
            return root;
        }

        return (leftLCA != null) ? leftLCA : rightLCA;
    }

    // Helper to build and test the tree
    public static void main(String[] args) {
        p12_lca_binary tree = new p12_lca_binary();

        // Build the binary tree
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        // Set p = 5 and q = 1
        TreeNode p = root.left;        // Node with value 5
        TreeNode q = root.right;       // Node with value 1

        // Find LCA
        TreeNode lca = tree.lowestCommonAncestor(root, p, q);

        // Print the result
        System.out.println("Lowest Common Ancestor of " + p.val + " and " + q.val + " is: " + lca.val);
    }
}



/*Time and Space Complexity:
Time: O(N) → visit each node once.

Space: O(H) → H = height of the tree (recursion stack), worst case O(N) in skewed tree.*/
