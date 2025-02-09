class Solution {
    public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
        Arrays.sort(baseCosts);
        Arrays.sort(toppingCosts);
        int ans = baseCosts[baseCosts.length - 1];
        boolean[] toppingsPossible = new boolean[2*target+1];
        boolean[] possible = new boolean[2*target+1];
        possible[0] = true;
        toppingsPossible[0] = true;
        for(int val : toppingCosts) {
            boolean[] previousToppingsPossible = toppingsPossible.clone();
            for(int i=val; i<toppingsPossible.length; i++) {
                toppingsPossible[i]|=previousToppingsPossible[i-val];
                if(i>=2*val) toppingsPossible[i]|=previousToppingsPossible[i-2*val];
            }
        }
        for(int val : baseCosts) {
            if(val <= target) possible[val] = true;
            if(Math.abs(val-target) < Math.abs(ans - target)) ans = val;
        }
        for(int i=1; i<toppingsPossible.length; i++) {
            for(int base : baseCosts) {
                int rem = i-base;
                if(rem < 0) continue;
                possible[i]|=toppingsPossible[rem];
            }
            if(possible[i]){
                if(Math.abs(i-target) < Math.abs(ans - target)) ans = i;
                else if(Math.abs(i-target) == Math.abs(ans - target)) ans = Math.min(ans, i);
            }
        }
        return ans;
    }
}