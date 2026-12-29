class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {

            int data = curr.val;
            ListNode nextNode = curr;
            int count = 0;

            // Skip all occurrences of the current value
            while (nextNode != null && nextNode.val == data) {
                count++;
                nextNode = nextNode.next;
            }

            if (count == 1) {
                prev = curr;
            } else {
                prev.next = nextNode;
            }

            curr = nextNode;
        }

        return dummy.next;
    }
}