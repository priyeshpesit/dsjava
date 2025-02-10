package arrays;

import java.util.*;

public class DegreeOfAlt {
	
	
	 static int a[] = {1,2,3,1};

	public static void main(String[] args) {
		
      List<Integer> list = findDegree(a);
      int minLen= 0 ;
	     for(int ent : list){
	    	 
	    	 int firstIndex = findFirstIndex(ent);
	    	 
	    	 int lastIndex = findLastIndex(ent);
	    	 
	    	if(minLen == 0){
	    		minLen = lastIndex - firstIndex+1;
	    	}
	    	
	    		 
	    	minLen = Math.min(lastIndex - firstIndex+1, minLen);
	    	    
	    	
	    	 
	     }
	     
	     
	     System.out.println(minLen);
	     
	     
	     

	}
	
	
    private static int findLastIndex(Integer key) {
    	
        for (int i = a.length-1; i >0; i--)
	    	  if(a[i] == key)
	    		  return i;
	      
	      return -1;
	
	}


	private static int findFirstIndex(Integer key) {
		
	      for (int i = 0; i < a.length-1; i++)
	    	  if(a[i] == key)
	    		  return i;
	      
	      return -1;
            
	
	}


	public static List<Integer> findDegree (int lt[]){
    	
    	
    	
    	Map<Integer, Integer> mp = new HashMap<>();
        for(int i : lt){
           if(mp.containsKey(i)){
               int value = mp.get(i);
               value++;
               mp.put(i, value);
           }
           else{
               mp.put(i, 1);
           }
        }
        int max =0;
        for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
               if (entry.getValue() >=max){
            	   
            	   max = entry.getValue();
            	
                  
               }
           }

        
        List<Integer> list = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
            if(entry.getValue()==max){
                list.add(entry.getKey());
            }
        }
        
        return list;
    }

}
