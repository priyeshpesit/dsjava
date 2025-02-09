class Solution:
    def isMonotonic(self, array: List[int]) -> bool:
        if len(array) <=2:
            return True

        direction = array[1] - array[0]

        for i in range(2,len(array)):
            if direction ==0:
                direction = array[i] - array[i-1]
                continue
            if self.breaksDirection(direction , array[i-1] , array[i]):
                return False

        return True
	

    def breaksDirection(self,direction,prev,curr):
        difference = curr-prev
        if direction>0:
            return difference <0
        return difference >0    