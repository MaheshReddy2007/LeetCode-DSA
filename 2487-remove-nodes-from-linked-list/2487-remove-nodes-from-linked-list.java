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
    public ListNode removeNodes(ListNode head) {
        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();
        ListNode current = head;
        while(current!=null)
        {
            stack1.push(current.val);
            current = current.next;
        }
        ListNode dummy = new ListNode(0);
        current = dummy;
        while(!stack1.isEmpty())
        {
            if(stack2.isEmpty() || stack1.peek()>=stack2.peek())
            {
                stack2.push(stack1.pop());
                current.next = new ListNode(stack2.peek());
                current = current.next;
            }else{
                stack1.pop();
            }
        }
        ListNode prev = null;
        current = dummy.next;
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