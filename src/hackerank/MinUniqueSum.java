package hackerank;


import java.util.*;

public class MinUniqueSum {

	public static void main(String[] args) {
		
		int arr []= {3,3,7,8,9,9};
		
		Map<Integer , Integer> map = new HashMap<>();
		
		
		for (int k : arr) {

			if (map.get(k) != null) {

				int val = map.get(k);

				map.put(k, ++val);

			} else {

				map.put(k, 1);
			}

		}
		
		Set<Integer> set = new HashSet<>();
		
		for(int a : arr){
			
			set.add(a);
		}
		
	    for(int k : set){
	    	
	    	
	    	int freq = map.get(k);
	    	
	    	int j=1;
	    	 while(freq >1 && j<freq){
	    		 
	    		 int key = k;
	    		 while(map.containsKey(key)){
	    			 
	    			 key++;
	    		 }
	    		 
	    		 map.put(key, 1);
	    		 j++;
	    	 }
	    	
	    }
	    
	    
	    int sum =0;
	    
	    for(int i : map.keySet()){
	    	
	    	sum = sum +i;
	    }
	    
	    System.out.println(sum);
	}

}
