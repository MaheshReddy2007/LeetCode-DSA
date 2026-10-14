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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null) return head;
        ListNode temp = head;
        int size = 0;
        ListNode prev = null;
        while(temp!=null)
        {
            size++;
            prev = temp;
            temp = temp.next;
        }
        k %= size;
        if(k == 0) return head;
        prev.next = head;
        temp = head;
        for(int i=0;i<size-k-1;i++)
        {
            temp = temp.next;
        }
        head = temp.next;
        temp.next = null;
        return head;
    }
}