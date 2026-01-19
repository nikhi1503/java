import java.util.*;

public class BF {
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) {
            this.val = val;
        }
    }

    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        
        List<Integer> leftList = new ArrayList<>();
        List<Integer> rightList = new ArrayList<>();
        
        inOrder(root.left, leftList);
        reverseInOrder(root.right, rightList);
        
        return leftList.equals(rightList);
    }

    private void inOrder(TreeNode node, List<Integer> list) {
        if (node == null) {
            list.add(null);
            return;
        }
        inOrder(node.left, list);
        list.add(node.val);
        inOrder(node.right, list);
    }

    private void reverseInOrder(TreeNode node, List<Integer> list) {
        if (node == null) {
            list.add(null);
            return;
        }
        reverseInOrder(node.right, list);
        list.add(node.val);
        reverseInOrder(node.left, list);
    }
}
