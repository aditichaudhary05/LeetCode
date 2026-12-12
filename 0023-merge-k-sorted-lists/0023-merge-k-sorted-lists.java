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

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode dummyNode = new ListNode(-1);
        ListNode res = dummyNode;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                res.next = list1;
                res = list1;
                list1 = list1.next;
            } 
            else {
                res.next = list2;
                res = list2;
                list2 = list2.next;
            }
        }

        if (list1 != null) {
            res.next = list1;
        } 
        else {
            res.next = list2;
        }

        return dummyNode.next;
    }

    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0) {
            return null;
        }

        return merge(lists, 0, lists.length - 1);
    }

    public ListNode merge(ListNode[] lists, int low, int high) {

        if (low == high) {
            return lists[low];
        }

        int mid = low + (high - low) / 2;

        ListNode left = merge(lists, low, mid);
        ListNode right = merge(lists, mid + 1, high);

        return mergeTwoLists(left, right);
    }
}