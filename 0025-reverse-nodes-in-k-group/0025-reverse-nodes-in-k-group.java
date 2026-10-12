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
        if(head == null && k == 1) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode previousCluster = dummy;
        while(true)
        {
            ListNode kthNode = previousCluster;
            for(int i=0;i<k && kthNode!=null ;i++)
            {
                kthNode = kthNode.next;
            }
            if(kthNode == null) break;
            ListNode nextCluster = kthNode.next;
            ListNode prev = nextCluster;
            ListNode current = previousCluster.next;
            while(current!=nextCluster)
            {
                ListNode next = current.next;
                current.next = prev;
                prev = current;
                current = next;
            }
            ListNode next = previousCluster.next;
            previousCluster.next = kthNode;
            previousCluster = next;
        }
        return dummy.next;
    }
}