package arrays;

import java.util.*;

public class LongestConsSubseq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr [] = { 2,12,9,16,10,5,3,20,25,11,1,8,6};
		
		
		
		Arrays.sort(arr);
		
		int start,end; start=end=0;
		int subseqlen , longest; subseqlen=longest=1;
		
		List<Integer> list = new ArrayList<>();
		
		for(int i=0; i<arr.length-1 ; i++) {
			
			
			if(arr[i+1] == arr[i]+1) {
				
				subseqlen++;
				
				if(subseqlen >= longest) {
				
					
					longest = subseqlen;
					start = (i +2) -longest;
					end = i+2;
				
					
				}
				
			} else {
				
				subseqlen=1;
			}
			
			
			for(int k = start; k <=end; k++) {
				
				list.add(arr[k]);
			}
			
		}
		


	}

}
