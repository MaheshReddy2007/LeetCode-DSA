/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    boolean balanceCheck(int summation)
    {
        if(summation<=1 && summation>=-1) return true;
        return false;
    }
    boolean balance = true;
    public boolean isBalanced(TreeNode root) {
        height(root);
        return balance;
    }
    private int height(TreeNode root)
    {
        if(root == null) return 0;
        int left = height(root.left);
        int right = height(root.right);
        if(!balanceCheck(left-right)) balance = false;
        return Math.max(left,right)+1;
    }
}