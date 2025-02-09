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
    int count = 0;
    public int equalToDescendants(TreeNode root) {
        this.dfs(root);
        return count;
    }
    
    private int dfs(TreeNode root) {
        if(root == null) {
            return 0;
        }
        int L = dfs(root.left);
        int R = dfs(root.right);
        if(L+R == root.val) {
            count++;
        }
        return L + R + root.val;
    }
}