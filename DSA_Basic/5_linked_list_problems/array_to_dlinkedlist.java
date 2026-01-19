class Node{
    int data;
    Node next;
    Node back;

    Node(int data){
        this.data=data;
        this.next=null;
        this.back=null;

    }

}
public class array_to_dlinkedlist {
        static Node constructLL(int arr[]) {
        Node head = new Node(arr[0]);
        Node back = head;

        for (int i = 1; i < arr.length; i++){
            Node temp = new Node(arr[i]);
            back.next = temp;
            temp.back=back;
            back = temp;
        }
        return head;
    }

    static void printLinkedList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        Node head = constructLL(arr);
        printLinkedList(head);
    }
}

