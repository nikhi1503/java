package BST;

public class basic {
    static class Node {
        int data;
        Node right = null;
        Node left = null;

        Node(int data) {
            this.data = data;
        }

    }

    public static Node Insert(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }
        if (root.data > val) {
            root.left = Insert(root.left, val);
        } else {
            root.right = Insert(root.right, val);

        }

        return root;
    }

    public static void main(String[] args) {
        int val[] = { 5, 4, 1, 2, 34, 6 };
        Node root = null;
        for (int i = 0; i < val.length; i++) {
            root = Insert(root, val[i]);
        }

    }
}
