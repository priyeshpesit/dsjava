class Solution {
    public int maxArea(int[] height) {
        
        int p1=0 , p2=height.length-1;
        int maxarea=0;
        
        while(p1<p2){
            int length = Math.min(height[p1],height[p2]);
            int breadth=p2-p1;
            int currarea = length*breadth;
            maxarea = Math.max(currarea,maxarea);
            
            if(height[p1]<=height[p2]){
                p1++;
            }else{
                p2--;
            }
            
       
        }
        return   maxarea;
    }
}