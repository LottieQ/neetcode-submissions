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
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode tail = dummy;

        while(tail.next != null) {
            ListNode newHead = tail;
            ListNode oldHead = tail.next;
            for(int i = 0; i < k; i++) {
                newHead = newHead.next;
                if(newHead == null) {
                    return dummy.next;
                }
            }
            ListNode prev = tail;
            ListNode curr = tail.next;
            ListNode next = tail.next.next;

            while(curr != newHead) {
                curr.next = prev;
                prev = curr;
                curr = next;
                next = next.next;
            }

            newHead.next = prev;
            tail.next = newHead;
            oldHead.next = next;
            tail = oldHead;
            oldHead = next;
        }

        return dummy.next;

    }
}
