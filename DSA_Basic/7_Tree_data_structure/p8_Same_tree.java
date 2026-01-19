// Definition for a binary tree node
class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
        this.left = this.right = null;
    }
}

public class p8_Same_tree{

    // Main function to compare two trees
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // Base cases
        if (p == null && q == null) return true;     // both empty
        if (p == null || q == null) return false;    // one is empty
        if (p.val != q.val) return false;            // values differ

        // Recursively check left and right subtrees
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    // --- Example Usage ---
    public static void main(String[] args) {
        // Tree 1
        TreeNode p = new TreeNode(1);
        p.left = new TreeNode(2);
        p.right = new TreeNode(3);

        // Tree 2
        TreeNode q = new TreeNode(1);
        q.left = new TreeNode(2);
        q.right = new TreeNode(3);

        p8_Same_tree checker = new p8_Same_tree();
        boolean result = checker.isSameTree(p, q);
        System.out.println("Are the trees the same? " + result); // Output: true
    }
}
