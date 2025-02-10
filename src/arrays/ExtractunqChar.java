package arrays;

import java.util.*;

public class ExtractunqChar {

	public static void main(String[] args) {
	

		 String str ="aayccvbdeerrt";
		 
		 
		 StringBuilder sb = new StringBuilder();
		 Map<Character , Integer> map= new HashMap<>();
		 
		 for(char c : str.toCharArray()) {
			 
			 Integer val = map.get(c);
			 if(val!=null)
				 map.put(c, ++val);
			 else {
				 map.put(c, 1);
				 sb.append(c);
				 
			 }
			 
			 
		 }
		 
		 System.out.println(sb.toString());

	}

}
