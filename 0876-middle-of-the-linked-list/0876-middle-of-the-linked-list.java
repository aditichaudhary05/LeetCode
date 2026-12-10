class Solution {
    public ListNode middleNode(ListNode head) {

        int count = 0;
        ListNode temp = head;

        while(temp != null) {
            count++;
            temp = temp.next;
        }

        int mid = (count / 2) + 1;

        int newCount = 1;
        temp = head;

        while(newCount < mid) {
            temp = temp.next;
            newCount++;
        }

        return temp;
    }
}