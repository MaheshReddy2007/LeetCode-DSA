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
        ArrayList<Integer> list = new ArrayList<>();
        ListNode temp = head;
        while(temp!=null)
        {
            list.add(temp.val);
            temp = temp.next;
        }
        int i=0;
        for(i = 0; i + k <= list.size(); i += k)
        {
            int left = i;
            int right = i+k-1;
            while(left<right)
            {
                int temp2 = list.get(left);
                list.set(left,list.get(right));
                list.set(right,temp2);
                left++;
                right--;
            }
        }
        temp = head;
        for(int j=0;j<list.size();j++)
        {
            temp.val = list.get(j);
            temp = temp.next;
        }
        return head;
    }
}