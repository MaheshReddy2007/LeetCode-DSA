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
    public ListNode partition(ListNode head, int x) {
        if(head == null || head.next == null) return head;
        ListNode smallNodes = new ListNode(0);
        ListNode largeNodes = new ListNode(0);

        ListNode small = smallNodes;
        ListNode large = largeNodes;
        ListNode current = head;
        while(current!=null)
        {
            if(current.val<x)
            {
                small.next = current;
                small = small.next;
            }else{
                large.next = current;
                large = large.next;
            }
            current = current.next;
        }
        large.next = null;
        small.next = largeNodes.next;
        return smallNodes.next;
    }
}