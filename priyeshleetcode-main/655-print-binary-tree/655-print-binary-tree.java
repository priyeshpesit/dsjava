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
    int height = 0;
    List<List<String>> ans;
    public List<List<String>> printTree(TreeNode root) {
        ans = new ArrayList<>();
        calcHeight(root, 0);
        height++;
        int col = (int)(Math.pow(2, height)) - 1;
        for(int i=0; i<height; i++) {
            List<String> li = new ArrayList<>();
            for(int j=0; j<col; j++) {
                li.add("");
            }
            ans.add(li);
        }
        fillList(root, 0, col-1, 0);
        return ans;
    }
    public void fillList(TreeNode root, int low, int high, int row) {
        if(root == null)
            return;
        int col = (low+high)/2;
        ans.get(row).set(col, String.valueOf(root.val));
        fillList(root.left, low, col, row+1);
        fillList(root.right, col+1, high, row+1);
    }
    public void calcHeight(TreeNode root, int i) {
        if(root == null)
            return;
        calcHeight(root.left, i+1);
        if(i > height)
            height = i;
        calcHeight(root.right, i+1);
        if(i > height)
            height = i;
    }
}