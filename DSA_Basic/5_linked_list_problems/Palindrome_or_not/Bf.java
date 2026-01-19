import java.util.Stack;

// Node class represents a node in a linked list
class Node {
    int data;      // Data stored in the node
    Node next;     // Pointer to the next node in the list

    // Constructor with only data, sets next to null
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Bf {
    // Function to check if the linked list is a palindrome
    public static boolean isPalindrome(Node head) {
        // Create an empty stack to store values
        Stack<Integer> st = new Stack<>();
    
        // Pointer to traverse the linked list
        Node temp = head;
    
        // Traverse and push all elements to stack
        while (temp != null) {
            st.push(temp.data);
            temp = temp.next;
        }
    
        // Reset temp to head for comparison
        temp = head;
    
        // Compare elements while popping from stack
        while (temp != null) {
            if (temp.data != st.pop()) {
                return false; // Not a palindrome
            }
            temp = temp.next;
        }
    
        return true; // Is a palindrome
    }

    // Function to print the linked list
    public static void printLinkedList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Main method to run the program
    public static void main(String[] args) {
        // Create a linked list: 1 -> 5 -> 2 -> 5 -> 1
        Node head = new Node(1);
        head.next = new Node(5);
        head.next.next = new Node(2);
        head.next.next.next = new Node(5);
        head.next.next.next.next = new Node(1);

        // Print the original linked list
        System.out.print("Original Linked List: ");
        printLinkedList(head);

        // Check if palindrome
        if (isPalindrome(head)) {
            System.out.println("The linked list is a palindrome.");
        } else {
            System.out.println("The linked list is not a palindrome.");
        }
    }
}
