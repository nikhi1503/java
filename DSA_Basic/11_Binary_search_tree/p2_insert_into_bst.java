class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
        left = null;
        right = null;
    }
}

class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        while (root != null && root.val != val) {
            root = val < root.val ? root.left : root.right;
        }
        return root;
    }

    public int findMin(TreeNode root) {
        if (root == null) throw new IllegalArgumentException("Tree is empty");
        while (root.left != null) {
            root = root.left;
        }
        return root.val;
    }

    public int findMax(TreeNode root) {
        if (root == null) throw new IllegalArgumentException("Tree is empty");
        while (root.right != null) {
            root = root.right;
        }
        return root.val;
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }

        if (val < root.val) {
            root.left = insertIntoBST(root.left, val);
        } else {
            root.right = insertIntoBST(root.right, val);
        }

        return root;
    }
}

public class p2_insert_into_bst {
    public static void printInOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        printInOrder(root.left);
        System.out.print(root.val + " ");
        printInOrder(root.right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(10);

        System.out.println("Original BST: ");
        printInOrder(root);
        System.out.println();

        Solution solution = new Solution();

        // Search for a value
        int target = 6;
        TreeNode result = solution.searchBST(root, target);
        if (result != null) {
            System.out.println("Value " + target + " found in the BST!");
        } else {
            System.out.println("Value " + target + " not found in the BST.");
        }

        // Insert a new value
        int newValue = 7;
        root = solution.insertIntoBST(root, newValue);
        System.out.println("BST after inserting " + newValue + ": ");
        printInOrder(root);
        System.out.println();

        // Min and Max
        int minVal = solution.findMin(root);
        int maxVal = solution.findMax(root);
        System.out.println("Minimum value in the BST: " + minVal);
        System.out.println("Maximum value in the BST: " + maxVal);
    }
}
