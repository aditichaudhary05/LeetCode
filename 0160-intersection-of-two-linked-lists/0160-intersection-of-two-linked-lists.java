/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        HashMap<ListNode, Integer> map = new HashMap<>();
        int index=0;
        ListNode temp=headA;
        while(temp!=null){
            map.put(temp, index);
            index++;
            temp = temp.next;
        }
        temp=headB;
        while(temp!=null){
            if(map.containsKey(temp)) {
                return temp;
            }
            temp=temp.next;
            
        }return null;
    }
}