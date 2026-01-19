class Solution {
    public ListNode deleteMiddle(ListNode head) {
        // Edge case: If there is only one node, return null
        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null; // To track node before slow

        // Find the middle node
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            prev = slow; // track previous
            slow = slow.next;
        }

        // Delete middle node
        prev.next = slow.next;

        return head;
    }
}


//o(n)  and o(1)