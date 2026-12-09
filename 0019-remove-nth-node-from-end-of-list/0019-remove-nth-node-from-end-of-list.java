class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        if (head == null) return null;

        ListNode temp = head;
        int count = 0;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        if (count == n) {
            return head.next;
        }

        int count1 = count - n;
        count = 0;
        temp = head;

        while (temp.next != null) {
            count++;

            if (count == count1) {
                temp.next = temp.next.next;
                break;
            }

            temp = temp.next;
        }

        return head;
    }
}