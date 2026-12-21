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
 class Pair
 {
    TreeNode node;
    int sum;
    Pair(TreeNode node,int sum)
    {
        this.node = node;
        this.sum = sum;
    }
 }
class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;
        ArrayDeque<Pair> queue = new ArrayDeque<>();
        queue.offer(new Pair(root,targetSum));
        while(!queue.isEmpty())
        {
            Pair current = queue.poll();
            if(current.node.left == null && current.node.right == null && current.node.val == current.sum) return true;
            if(current.node.left!=null) queue.offer(new Pair(current.node.left,current.sum - current.node.val));
            if(current.node.right!=null) queue.offer(new Pair(current.node.right,current.sum - current.node.val));
        }
        return false;
    }
}