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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ArrayList<Integer> list = new ArrayList<>();
        ListNode temp = head;
        while(temp!=null)
        {
            list.add(temp.val);
            temp = temp.next;
        }
        while(left<right)
        {
            int temp2 = list.get(left-1);
            list.set(left-1,list.get(right-1));
            list.set(right-1,temp2);
            left++;
            right--;
        }
        temp = head;
        int i=0;
        while(temp!=null)
        {
            temp.val = list.get(i);
            temp = temp.next;
            i++;
        }
        return head;
    }
}