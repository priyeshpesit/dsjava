package dynamicProgramming;

import java.util.ArrayList;

public class MinCoinChange {



    public static int minchange(int m , int []denoms){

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


    
    public static void main(String[] args) {
        
        int[] denoms = new int[]{1,5,7,10};
        System.out.println(minchange(14, denoms));


    }

}
