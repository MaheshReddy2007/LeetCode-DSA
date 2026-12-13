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
    boolean contains = false;
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(subRoot == null) return true;
        if(root == null) return contains;
        isSubtree(root.left,subRoot);
        isSubtree(root.right,subRoot);
        if(isContains(root,subRoot)) contains = true;
        return contains;
    }
    private boolean isContains(TreeNode root,TreeNode subRoot)
    {
        if(root==null && subRoot==null) return true;
        if(root==null || subRoot==null) return false;
        if(root.val != subRoot.val) return false;
        return isContains(root.left,subRoot.left) && isContains(root.right,subRoot.right);
    }
}