import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class p8_two_sum_in_bst {

    // Main function to check if such a pair exists
    public boolean findTarget(TreeNode root, int k) {
        List<Integer> nums = new ArrayList<>();
        inOrder(root, nums);

        int left = 0, right = nums.size() - 1;

        while (left < right) {
            int sum = nums.get(left) + nums.get(right);

            if (sum == k) return true;
            else if (sum < k) left++;
            else right--;
        }

        return false;
    }

    // Helper function to perform in-order traversal
    private void inOrder(TreeNode node, List<Integer> nums) {
        if (node == null) return;
        inOrder(node.left, nums);
        nums.add(node.val);
        inOrder(node.right, nums);
    }

    // Test the code
    public static void main(String[] args) {
        /*
         *      5
         *     / \
         *    3   6
         *   / \   \
         *  2   4   7
         */

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(7);

        p8_two_sum_in_bst solution = new p8_two_sum_in_bst();
        int k = 9;

        boolean result = solution.findTarget(root, k);
        System.out.println("Does the BST have two elements that sum to " + k + "? " + result);
    }
}
