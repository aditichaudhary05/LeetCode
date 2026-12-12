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
import java.util.HashMap;

class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        HashMap<Integer, Integer> map = new HashMap<>();

        ListNode temp = head;

        // Step 1: Count frequency of each value
        while (temp != null) {
            map.put(temp.val, map.getOrDefault(temp.val, 0) + 1);
            temp = temp.next;
        }

        // Step 2: Create the resulting linked list
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        temp = head;

        while (temp != null) {

            if (map.get(temp.val) == 1) {
                curr.next = temp;
                curr = curr.next;
            }

            temp = temp.next;
        }

        curr.next = null;

        return dummy.next;
    }
}