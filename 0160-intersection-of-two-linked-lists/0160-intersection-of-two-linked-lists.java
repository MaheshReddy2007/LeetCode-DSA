/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA == null || headB == null) return null;
        int aSize =0, bSize =0;
        ListNode a = headA;
        ListNode b = headB;
        while(a!=null)
        {
            aSize++;
            a = a.next;
        }
        while(b!=null)
        {
            bSize++;
            b = b.next;
        }
        a = headA;
        b = headB;
        while(aSize>bSize){
            a = a.next;
            aSize--;
        }
        while(bSize>aSize){
            b = b.next;
            bSize--;
        }
        while(a!=b){
            a = a.next;
            b = b.next;
        }
        return a;
    }
}