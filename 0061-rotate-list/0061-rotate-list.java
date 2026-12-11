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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null) return head;
        if(k==0)return head;
        ListNode tail=head;
        int count=1;
        while(tail.next!=null){
            tail=tail.next;
            count++;
        }
        k=k%count;
        count=count-k;
        tail.next=head;
        ListNode temp=head;
        while(count>1){
            temp=temp.next;
            count--;
        }
        ListNode newHead=temp.next;
        temp.next=null;
        return newHead;
    }
}