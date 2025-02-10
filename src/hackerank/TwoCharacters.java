package hackerank;

import java.util.*;

public class TwoCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "beabeefeab";
		
		char arr[] = str.toCharArray();
		
		Set<Character> set = new HashSet<Character>();
		
		for(char ch : str.toCharArray()){
			
			set.add(ch);
		}
		
		
		if(set.size() >2){
			
			
		}
		
		
		for(char ch : set){

			StringBuffer sb =  new StringBuffer();
		for (int i = 0 ; i< arr.length-1 ; i++ ){
			
			  if(!(arr[i] == ch)){
				  
				  sb.append(arr[i]);
			  }
		
		}
		
		System.out.println("After removing " + ch + " String result " + sb.toString());
		
		}
	}

}
