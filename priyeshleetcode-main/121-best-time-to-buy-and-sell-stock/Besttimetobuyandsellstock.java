public class Besttimetobuyandsellstock {
    public int maxProfit(int[] prices) {

        var left =0;
        var right =1;
        var profit=0;

        while(right < prices.length){
            if(prices[left] < prices[right]){
                profit = Math.max(profit,prices[right]-prices[left]);
            }else{
                left=right;
            }
            right++;

                
         
        }
        return profit;
                
    }

    public static void main(String[] args) {
        var s = new Besttimetobuyandsellstock();
        System.out.println(s.maxProfit(new int[]{7,1,5,3,6,4}));
    }
}