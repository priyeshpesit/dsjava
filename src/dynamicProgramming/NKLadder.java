package dynamicProgramming;

public class NKLadder {

    public int getWaysMemo(int n , int k , int[]dp ){

        if(n==0) return 1;
        if(n<0) return 0;

        if(dp[n]!=0) return dp[n];

        int ans=0;
        for(int jump=1; jump<=k;jump++){
            ans += getWaysMemo(n-jump , k , dp);
        }
        return dp[n]=ans;

    }

    public int getWaysTopDown(int n , int k){
    
        int dp[] = new int[10];
        dp[0]=1;
        
        for(int i=1;i<=n;i++){
            for(int j=1 ; j<=k;j++){
               if(i-j >= 0){
                   dp[i]+=dp[i-j];
               }
            }
         
        }

        return dp[n];

    }


    public static void main(String[] args) {
        
        NKLadder nkLadder = new NKLadder();
       // int res=nkLadder.getWaysMemo(4, 3, new int[]{0,0,0,0,0,0,0});
        int res=nkLadder.getWaysTopDown(4, 3);
        System.out.println(res);

    }
    
}
