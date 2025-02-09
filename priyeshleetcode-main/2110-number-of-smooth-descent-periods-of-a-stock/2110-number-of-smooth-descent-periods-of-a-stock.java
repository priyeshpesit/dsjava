class Solution {
    public long getDescentPeriods(int[] prices) {
        long res = 0;
        long pre =1;
        for(int i =0;i<prices.length;i++){
            long cur = 1;
            if(i!=0&&prices[i]==prices[i-1]-1) cur+=pre;
            res+=cur;
            pre=cur;
        }
        return res;
    }
}