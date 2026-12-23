
public class Solution {

    public boolean hasCycle(ListNode head) {

        // Initialize slow and fast pointers
        ListNode slow = head;
        ListNode fast = head;

        // Move while fast can safely move two steps
        while (fast != null && fast.next != null) {

            // Slow moves one step
            slow = slow.next;

            // Fast moves two steps
            fast = fast.next.next;

            // Both pointers refer to the same node
            if (slow == fast) {
                return true;
            }
        }

        // No cycle found
        return false;
    }
}
