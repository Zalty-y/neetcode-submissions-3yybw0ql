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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int len = 0;
        ListNode iter = head;
        while (iter != null) {
            len++;
            iter = iter.next;
        }

        int i = len - n;
        if (i == 0) {
            return head.next;
        }

        iter = head;
        ListNode prev = null;
        while (i > 0 && iter != null) {
            prev = iter;
            iter = iter.next;
            i--;
        }

        if (prev != null) {
            prev.next = iter == null ? null : iter.next;
        }

        return head;
    }
}
