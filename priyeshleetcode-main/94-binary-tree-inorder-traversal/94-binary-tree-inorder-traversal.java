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
    public List<Integer> inorderTraversal(TreeNode root) {
        
             List<Integer> values = new ArrayList<>();
             Stack<TreeNode> stack = new Stack<>();
             TreeNode tempnode = root;
             while(true){
                 if(tempnode!=null){
                     stack.push(tempnode);
                     tempnode=tempnode.left;
                 }else{
                     if(stack.isEmpty())break;
                     tempnode = stack.pop();
                     values.add(tempnode.val);
                     tempnode=tempnode.right;
                     
                 }
                 
             }

             return values;
          
        
    }
}