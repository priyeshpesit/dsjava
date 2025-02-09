class Solution {
    
    public void moveZeroes(int[] nums) {
        int snowBallSize = 0; 
        for (int i=0;i<nums.length;i++){
	        if (nums[i]==0){
                snowBallSize++; 
            }
            else if (snowBallSize > 0) {
	            int t = nums[i];
	            nums[i]=0;
	            nums[i-snowBallSize]=t;
            }
        }
    }
    
    
    
//     public void moveZeroes(int[] nums) {
        
//         int i=0;
        
//        for(int k=0;k<nums.length;k++){
//            if(nums[k]!=0){
//               swap(nums,i,k);
//                i++;
//            }
            
//         }
//     }
    
//     private void swap(int [] nums , int lastNonZeroFoundAt , int curr){
//         int temp= nums[lastNonZeroFoundAt];
//         nums[lastNonZeroFoundAt]=nums[curr];
//         nums[curr]=temp;
       
//     }
}