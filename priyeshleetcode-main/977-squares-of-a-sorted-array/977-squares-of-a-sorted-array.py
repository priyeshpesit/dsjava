class Solution:
    def sortedSquares(self, array: List[int]) -> List[int]:
        result = [0 for _ in array]
        left=0
        right=len(array)-1

        for idx in reversed(range(len(array))):
            leftval = array[left]
            rightval= array[right]

            if abs(leftval) > abs(rightval):
                result[idx] = leftval **2
                left+=1

            else:
                result[idx] = rightval **2
                right-=1

        return result
        