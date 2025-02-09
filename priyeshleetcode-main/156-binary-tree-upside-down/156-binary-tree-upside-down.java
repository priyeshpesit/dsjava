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
    public TreeNode upsideDownBinaryTree(TreeNode root) {
        if (root == null || root.left == null && root.right == null) {
            return root;
        }
		// 1) find new root
        TreeNode newRoot = root;
        while (newRoot != null && newRoot.left != null) {
            newRoot = newRoot.left;
        }
        
		// 2) upside-down all nodes from the top (root)
        upsideDown(root);
        
        return newRoot;
    }
    
    private TreeNode upsideDown(TreeNode node) {
        if (node == null || node.left == null && node.right == null) {
            return node;
        }
        TreeNode root = upsideDown(node.left);
        root.right = node;
        root.left = node.right;
        node.left = null;
        node.right = null;
        return node;
    }
}