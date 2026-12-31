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
        ListNode head = null;
        ListNode head1 = list1;
        ListNode head2 = list2;

        ListNode curr = head;
        while (head1 != null || head2 != null) {
            ListNode next;
            if (head1 == null) {
                next = head2;
                head2 = head2.next;
            } else if (head2 == null) {
                next = head1;
                head1 = head1.next;
            } else if (head1.val < head2.val) {
                next = head1;
                head1 = head1.next;
            } else {
                next = head2;
                head2 = head2.next;
            }

            if (head == null) {
                head = next;
            }
            if (curr != null) {
                curr.next = next;
            }
            curr = next;
        }

        return head;
    }
}