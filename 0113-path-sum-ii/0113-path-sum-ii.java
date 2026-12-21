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
    List<Integer> list;
    Pair(TreeNode node,int sum,List<Integer> list)
    {
        this.node = node;
        this.sum = sum;
        this.list = list;
    }
 }
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> list = new ArrayList<>();
        if(root == null) return list;
        ArrayDeque<Pair> queue = new ArrayDeque<>();
        queue.offer(new Pair(root,targetSum,new ArrayList<>()));
        while(!queue.isEmpty())
        {
            Pair current = queue.poll();
            List<Integer> path = new ArrayList<>(current.list);
            path.add(current.node.val);
            if(current.node.left == null && current.node.right == null && current.node.val == current.sum) list.add(path);
            if(current.node.left!=null) queue.offer(new Pair(current.node.left,current.sum - current.node.val,path));
            if(current.node.right!=null) queue.offer(new Pair(current.node.right,current.sum - current.node.val,path));
        }
        return list;
    }
}