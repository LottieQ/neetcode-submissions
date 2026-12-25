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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );
        ListNode ans = new ListNode(-1);
        ListNode curr = ans;

        for(ListNode node : lists) {
            if(node != null) {
                pq.offer(node);   
            }
        }

        while(!pq.isEmpty()) {
            ListNode head = pq.poll();
            curr.next = head;
            curr = curr.next;
            if(head.next != null) {
                pq.offer(head.next);   
            }
        }

        return ans.next;
    }
}
