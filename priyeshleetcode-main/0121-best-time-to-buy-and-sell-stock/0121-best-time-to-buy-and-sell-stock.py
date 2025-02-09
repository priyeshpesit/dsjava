class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        l,r=0,1
        maxP=0
        
        while r < len(prices):
            if prices[l] < prices[r]:
                currproft = prices[r]-prices[l]
                maxP = max(currproft,maxP)
            else:
                l = r
            r+=1
        return maxP
            
        