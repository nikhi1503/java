class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
    }
}

public class p4_maximum_depth  {
    // Function to calculate max depth
    public static int maxDepth(Node root) {
        if (root == null) return 0;

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static void main(String[] args) {
        // Build tree manually like you asked
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.right.left = new Node(4);
        root.right.right = new Node(5);

        int depth = maxDepth(root);
        System.out.println("Maximum Depth of the Tree: " + depth);
    }
}
