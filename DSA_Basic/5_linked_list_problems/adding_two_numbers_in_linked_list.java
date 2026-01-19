 class ListNode{
    int val;
    ListNode next;

    //Constructor to initialize a node with a value and next as null by default
    public ListNode(int val) {
        this.val=val;
    }
    
 }
 public class adding_two_numbers_in_linked_list{
    public ListNode addTwoNumbers(ListNode l1,ListNode l2){
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        int carry=0;
        while(l1!=null|| l2!=null||carry==1){
            int sum=0;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }
            sum += carry;
            carry = sum / 10;
            ListNode node = new ListNode(sum % 10);
            curr.next = node;
            curr = curr.next;
        }
        return dummy.next;  


    }
    public static ListNode createList(int[] nums) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int num : nums) {
            current.next = new ListNode(num);
            current = current.next;
        }
        return dummy.next;
    }

    // Helper method to print linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        adding_two_numbers_in_linked_list solution = new adding_two_numbers_in_linked_list();

        int[] num1 = {2, 4, 3}; // Represents 342
        int[] num2 = {5, 6, 4}; // Represents 465

        ListNode l1 = createList(num1);
        ListNode l2 = createList(num2);

        System.out.print("Input 1: ");
        printList(l1);
        System.out.print("Input 2: ");
        printList(l2);

        ListNode result = solution.addTwoNumbers(l1, l2);

        System.out.print("Output : ");
        printList(result); // Expected Output: 7 -> 0 -> 8
    }


 }