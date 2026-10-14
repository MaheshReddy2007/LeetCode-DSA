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
        if(head == null || k == 1) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prevCluster = dummy;
        while(true)
        {
            ListNode kthNode = prevCluster;
            for(int i=1; i<=k && kthNode != null ;i++)
            {
                kthNode = kthNode.next;
            }
            if(kthNode == null) break;
            ListNode nextCluster = kthNode.next;
            ListNode groupStart = prevCluster.next;
            ListNode current = prevCluster.next;
            ListNode prev = nextCluster;
            while(current!=nextCluster)
            {
                ListNode next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }
            prevCluster.next = kthNode;
            prevCluster = groupStart;
        }
        return dummy.next;
    }
}