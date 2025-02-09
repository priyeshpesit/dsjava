# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def maxPathSumHelper(self,root ,maxvaluelist) -> int:
        if root == None:
            return 0

        leftsum = max(0,self.maxPathSumHelper(root.left,maxvaluelist))
        rightsum = max(0,self.maxPathSumHelper(root.right,maxvaluelist))
        maxvaluelist[0] = max(maxvaluelist[0] , root.val + leftsum + rightsum)
        return root.val + max(leftsum , rightsum)

    def maxPathSum(self, root: Optional[TreeNode]) -> int:
        maxvaluelist = [float('-inf')]
        self.maxPathSumHelper(root ,maxvaluelist)
        return maxvaluelist[0]
    
    

        
        
        