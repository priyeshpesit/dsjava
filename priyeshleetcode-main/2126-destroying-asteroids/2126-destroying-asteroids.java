class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids);
        long planet=mass;
        for(int val:asteroids){
            if(planet>=val){
                planet+=val;
            }else{
                return false;
            }
        }
        return true;
    }
}