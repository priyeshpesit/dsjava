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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        
        List<List<Integer>> result = new ArrayList<>();
        if(root == null) return result;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        boolean leftRight = false;
        
        while(!queue.isEmpty()){
            
            List<Integer> currlevel = new ArrayList<>();
            int size = queue.size();
            
             for(int i=0;i<size;i++){
                 TreeNode temp = queue.poll();
                 if(leftRight){
                     currlevel.add(temp.val);
                 } else {
                     currlevel.add(0,temp.val);
                 }
                 
                if(temp.right!=null){
                    queue.add(temp.right);
                }

                if(temp.left!=null){
                    queue.add(temp.left);
                }
                 
             }
            
            result.add(currlevel);
            leftRight = !leftRight;
        }
       
        return result;
        
    }
}