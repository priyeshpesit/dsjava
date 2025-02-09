class Solution {
    public int coinChange(int[] denoms, int m) {
        
        var dp = new ArrayList<Integer>();
        dp.add(0);

        for(int i=1;i<=m;i++){
            dp.add(i,Integer.MAX_VALUE);
            
            for(var c : denoms){
                if(i-c>=0 && dp.get(i-c)!=Integer.MAX_VALUE){
                    dp.set(i, Math.min(dp.get(i), dp.get(i-c)+1));
                }
            }
        }
        return dp.get(m)==Integer.MAX_VALUE?-1:dp.get(m);
    }
}