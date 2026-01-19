class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


class length_of_linkedlist{
    static Node constructLL(int arr[]) {
        Node head = new Node(arr[0]);
        Node mover = head;

        for (int i = 1; i < arr.length; i++) {
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }

        return head;
    }
    

    static void LinkedListLength(Node head) {
        int cnt=0;
        Node current = head;
        while (current != null) {
            
            current = current.next;
            cnt++;
        }
        System.out.println(cnt);
    }
    static void searchll(Node head,int val) {
        Node current = head;
        while (current != null) {
            if(current.data==val){
                System.out.println("Element exist");
                break;
            }
            current = current.next;

        }
        
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        Node head = constructLL(arr);
        LinkedListLength(head);
        searchll(head,3);
    }
}




