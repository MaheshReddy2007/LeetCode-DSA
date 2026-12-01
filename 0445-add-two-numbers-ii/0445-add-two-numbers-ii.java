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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode current = l1;
        ListNode prev = null;
        while(current!=null)
        {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        l1 = prev;
        current = l2;
        prev = null;
        while(current!=null)
        {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        l2 = prev;
        ListNode dummy = new ListNode(0);
        current = dummy;
        int carry = 0;
        while(l1!=null || l2!=null || carry!=0)
        {
            int sum = carry;
            if(l1!=null)
            {
                sum+=l1.val;
                l1 = l1.next;
            }
            if(l2!=null)
            {
                sum+=l2.val;
                l2 = l2.next;
            }
            carry = sum/10;
            current.next = new ListNode(sum%10);
            current = current.next;
        }
        current = dummy.next;
        prev = null;
        while(current!=null)
        {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
}