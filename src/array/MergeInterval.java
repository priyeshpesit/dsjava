package array;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class MergeInterval {

    public int[][] merge(int[][] intervals) {

       if(intervals.length<=1)return intervals;

        Arrays.sort(intervals , (arr1,arr2) -> Integer.compare(arr1[0],arr2[0]));
        List<int[]> output = new ArrayList<>();

        int [] curr_interval = intervals[0];
        output.add(curr_interval);

        for(var interval : intervals){
          
            int curr_interval_end = curr_interval[1];
            int next_interval_start = interval[0];
            int next_interval_end = interval[1];

            if(curr_interval_end >= next_interval_start){
                curr_interval[1] = Math.max(curr_interval_end, next_interval_end);
            } else {
                curr_interval = interval;
                output.add(curr_interval);
            }
        }
        return output.toArray(new int[output.size()][]);




        
    }
    
}
