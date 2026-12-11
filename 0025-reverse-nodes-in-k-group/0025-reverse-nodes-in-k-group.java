/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        if (head == null || k == 1) return head;

        ListNode head1 = null;
        ListNode temp = head;
        ListNode groupPrev = null;

        while (temp != null) {

            // Check whether k nodes are available
            ListNode curr = temp;
            int count = 0;

            while (curr != null && count < k) {
                curr = curr.next;
                count++;
            }

            // If fewer than k nodes remain, leave them unchanged
            if (count < k) break;

            // Store the next group's starting node
            ListNode next = curr;

            // Reverse current group
            ListNode prev = next;
            curr = temp;

            while (curr != next) {
                ListNode front = curr.next;
                curr.next = prev;
                prev = curr;
                curr = front;
            }

            // Connect previous group to current reversed group
            if (head1 == null) {
                head1 = prev;
            } else {
                groupPrev.next = prev;
            }

            // Original head becomes the tail after reversal
            groupPrev = temp;

            // Move to next group
            temp = next;
        }

        // Connect remaining unreversed nodes
        if (head1 == null) return head;

        groupPrev.next = temp;

        return head1;
    }
}