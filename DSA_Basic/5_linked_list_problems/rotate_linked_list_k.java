class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class rotate_linked_list_k {
    public static ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Step 1: Compute the length of the linked list
        ListNode temp = head;
        int length = 1;
        while (temp.next != null) {
            temp = temp.next;
            length++;
        }

        // Step 2: Compute the effective rotations needed
        k = k % length;
        if (k == 0) {
            return head; // No rotation needed
        }

        // Step 3: Find the new tail (length - k - 1) and new head
        temp.next = head; // Make it circular
        int newTailPos = length - k;
        ListNode newTail = head;
        for (int i = 1; i < newTailPos; i++) {
            newTail = newTail.next;
        }

        // Step 4: Break the circular link and update head
        head = newTail.next;
        newTail.next = null;

        return head;
    }

    // Helper method to print the linked list
    public static void printLinkedList(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Helper method to create a linked list from an array
    public static ListNode createLinkedList(int[] values) {
        if (values.length == 0) return null;
        ListNode head = new ListNode(values[0]);
        ListNode temp = head;
        for (int i = 1; i < values.length; i++) {
            temp.next = new ListNode(values[i]);
            temp = temp.next;
        }
        return head;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5}; // Example linked list
        int k = 2; // Number of rotations

        ListNode head = createLinkedList(values);

        System.out.print("Original Linked List: ");
        printLinkedList(head);

        head = rotateRight(head, k);

        System.out.print("Rotated Linked List: ");
        printLinkedList(head);
    }
}
