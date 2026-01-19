import java.util.HashMap;
import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node random;

    Node(int x) {
        this.data = x;
        this.next = null;
        this.random = null;
    }
}

public class BF {
    public static Node cloneLL(Node head) {
        Node temp = head;
        HashMap<Node, Node> map = new HashMap<>();

        while (temp != null) {
            Node newNode = new Node(temp.data);
            map.put(temp, newNode);
            temp = temp.next;
        }

        temp = head;
        while (temp != null) {
            Node copyNode = map.get(temp);
            copyNode.next = map.get(temp.next);
            copyNode.random = map.get(temp.random);
            temp = temp.next;
        }

        return map.get(head);
    }

    public static void printClonedLinkedList(Node head) {
        while (head != null) {
            System.out.print("Data: " + head.data);
            if (head.random != null) {
                System.out.print(", Random: " + head.random.data);
            } else {
                System.out.print(", Random: nullptr");
            }
            System.out.println();
            head = head.next;
        }
    }

    public static Node createLinkedList(int n, Scanner scanner) {
        if (n <= 0) return null;

        System.out.print("Enter value for node 1: ");
        Node head = new Node(scanner.nextInt());
        Node temp = head;
        Node[] nodes = new Node[n];
        nodes[0] = head;

        for (int i = 1; i < n; i++) {
            System.out.print("Enter value for node " + (i + 1) + ": ");
            temp.next = new Node(scanner.nextInt());
            temp = temp.next;
            nodes[i] = temp;
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Enter random pointer index for node " + (i + 1) + " (-1 for null): ");
            int randIndex = scanner.nextInt();
            nodes[i].random = (randIndex == -1) ? null : nodes[randIndex];
        }
        
        return head;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of nodes: ");
        int n = scanner.nextInt();
        
        Node head = createLinkedList(n, scanner);
        
        System.out.println("Original Linked List with Random Pointers:");
        printClonedLinkedList(head);

        Node clonedList = cloneLL(head);

        System.out.println("\nCloned Linked List with Random Pointers:");
        printClonedLinkedList(clonedList);
        
        scanner.close();
    }
}


/*
TC:o(2n)
SC:O(n)+O(n)
*/