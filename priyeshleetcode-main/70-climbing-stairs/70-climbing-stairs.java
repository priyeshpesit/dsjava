class Solution {
    
    
    
    public int climbStairsHelper(int n, int []dp){
        
        if(n==0 || n<0) return 0;
        if(n==1 || n==2) return n;
        
        if(dp[n]!=0){
            return dp[n];
        }
        
        int count = climbStairsHelper(n-1,dp) + climbStairsHelper(n-2,dp); 
        dp[n] = count;
        return count;
    
    }
    
    public int climbStairs(int n) {
        
       int [] dp = new int[n+1];
        dp[0] =0;
       return climbStairsHelper(n , dp);
        
    }
}