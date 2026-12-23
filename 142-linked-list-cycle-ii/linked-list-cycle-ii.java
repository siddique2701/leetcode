
public class Solution {

    public ListNode detectCycle(ListNode head) {

        // Step 1: Initialize slow and fast pointers
        ListNode slow = head;
        ListNode fast = head;

        // Step 2: Find the meeting point
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                break;
            }
        }

        // Step 3: No cycle exists
        if (fast == null || fast.next == null) {
            return null;
        }

        // Step 4: Move slow pointer back to head
        slow = head;

        // Step 5: Move both pointers one step at a time
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        // Step 6: Return cycle entry node
        return slow;
    }
}
