class Solution {
    public int jump(int[] nums) {
        
        int left=0 , right=0 , jumps=0;
        
        while(right < nums.length-1){
            int farthest=0;
            for(int j=left;j<=right;j++) {
                farthest = Math.max(farthest , j+nums[j]);
                }
            
            left = right+1;
            right = farthest;
            jumps+=1;
            
        }
        
        
       return jumps;
        
        
        
        
    }
}