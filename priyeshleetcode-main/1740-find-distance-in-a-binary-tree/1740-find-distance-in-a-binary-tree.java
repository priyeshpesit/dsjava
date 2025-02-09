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
    public int findDistance(TreeNode root, int p, int q) {
        TreeNode lca = findLCA(root, p, q);
        int first = findDistanceFromRoot(lca, p);
        int second = findDistanceFromRoot(lca, q);
        return first + second;
    }
    private TreeNode findLCA(TreeNode root, int p, int q) {
        if (root == null) return null;
        if (root.val == p || root.val == q) return root;
        TreeNode left = findLCA(root.left, p, q);
        TreeNode right = findLCA(root.right, p, q);
        if (left != null && right != null) return root;
        return left == null ? right : left;
    }
    private int findDistanceFromRoot(TreeNode root, int p) {
        if (root == null || (root.left == null && root.right == null && root.val != p))                    return -1;
        if (root.val == p) return 0;
        int left = findDistanceFromRoot(root.left, p);
        int right = findDistanceFromRoot(root.right, p);
        if (left == -1 && right == -1) return -1;
        return left == -1 ? right + 1 : left + 1;
    }
}