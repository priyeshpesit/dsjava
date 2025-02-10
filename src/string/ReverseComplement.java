package string;

import java.util.HashMap;
import java.util.Map;

public class ReverseComplement {

	public static void main(String[] args) {
	
		
		String str = "GTCA";
		
		
		char ch [] = str.toCharArray();
		
		int end = ch.length-1;
		int start = 0;
		
		while(start < end){
			
			char temp = ch[start];
			
			ch[start] = ch[end];
			
			ch[end] = temp;
			
			start ++;
			end--;
			
		}
		
		
		Map<Character , Character> map = new HashMap<>();
		
		map.put('A', 'T');
		map.put('C', 'G');
		map.put('T', 'A');
		map.put('G', 'C');
		
		
		StringBuilder sb = new StringBuilder();
		
		for(char c : ch){
			
			sb.append(map.get(c));
			
			
			
		}
		
		
		System.out.println(sb.toString());
		
		

	}

}
