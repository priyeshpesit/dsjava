package maxsumsubaaray;

public class MaxSumsubarray {

    public static void main(String[] args) {
        int nums[] = new int[]{-2,-1};
        int maxsum=Integer.MIN_VALUE;
        int currsum=Integer.MIN_VALUE;
        for(int i =0;i < nums.length;i++){
            if(currsum<0)
                currsum=nums[i];
            else
                currsum += nums[i];

            maxsum=Math.max(currsum,maxsum);
        }

        System.out.println(maxsum);
    }
}
