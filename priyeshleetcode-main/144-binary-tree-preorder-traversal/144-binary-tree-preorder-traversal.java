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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> traversalval = new ArrayList<>();
        if(root==null)return traversalval;
        Stack<TreeNode> stacknodes = new Stack<>();
        stacknodes.push(root);
        while(!stacknodes.isEmpty()){
              TreeNode teeNode=   stacknodes.pop();
               traversalval.add(teeNode.val);
               if(teeNode.right!=null){
                   stacknodes.push(teeNode.right);
               }
            
               if(teeNode.left!=null){
                   stacknodes.push(teeNode.left);
               }
            
        }
        return traversalval;
        
    }
}