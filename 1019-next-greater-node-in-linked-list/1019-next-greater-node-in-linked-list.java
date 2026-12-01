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
    public int[] nextLargerNodes(ListNode head) {
        ArrayList<Integer> list = new ArrayList<>();
        ListNode current = head;
        while(current!=null)
        {
            ListNode j = current.next;
            int greatest = current.val;
            while(j!=null)
            {
                if(j.val>greatest)
                {
                    greatest = j.val;
                    break;
                }
                j = j.next;
            }
            if(greatest == current.val)
            {
                list.add(0);
            }else{
            list.add(greatest);
            }
            current = current.next;
            
        }
        int [] arr = new int[list.size()];
        for(int i=0;i<list.size();i++)
        {
            arr[i] = list.get(i);
        }
        return arr;
    } 
}