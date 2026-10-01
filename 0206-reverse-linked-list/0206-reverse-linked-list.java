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
    static ListNode revHead;
    static void insertAtHead(int val)
    {
        ListNode newNode = new ListNode(val);
        if(revHead == null)
        {
            revHead = newNode;
            return;
        }
        newNode.next = revHead;
        revHead = newNode;
    }
    public ListNode reverseList(ListNode head) {
        if(head == null){
            return head;
        }
        revHead = null;
        while(head!=null)
        {
            insertAtHead(head.val);
            head = head.next;
        }
        return revHead;
    }
}