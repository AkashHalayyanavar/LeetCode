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
    public ListNode reverseList(ListNode head) {
        ListNode p, q, r;

        if (head == null)
            return head;

        p = head.next;
        q = head;
        r = null;

        while (q != null) {
            q.next = r;
            r = q;
            q = p;
            if (p != null)
                p = p.next;
        }

        head = r;
        return head;
    }
}