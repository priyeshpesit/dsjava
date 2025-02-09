class Solution {
    public int jump(int[] arr) {
        
       int []jump = new int[arr.length];
        jump[0] = 0;
        for(int i=1; i < arr.length ; i++){
            jump[i] = Integer.MAX_VALUE-1;
        }
        
        for(int i=1; i < arr.length; i++){
            for(int j=0; j < i; j++){
                if(arr[j] + j >= i){
                   jump[i] = Math.min(jump[i], jump[j]+1);
                }
            }
        }
        
        return jump[jump.length-1];
        
        }
}

//     public int jump(int[] nums) {
        
//         int left=0 , right=0 , jumps=0;
        
//         while(right < nums.length-1){
//             int farthest=0;
//             for(int j=left;j<=right;j++) {
//                 farthest = Math.max(farthest , j+nums[j]);
//                 }
            
//             left = right+1;
//             right = farthest;
//             jumps+=1;
            
//         }
        
        
//        return jumps;
        
//         }