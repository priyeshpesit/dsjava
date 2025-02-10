package arrays;

import java.util.*;

public class GenerateBinaryNumber {

	public static void main(String[] args) {
	
		
		int n=10;
		
		Queue<String> qu = new LinkedList<String>();
		
		qu.add("1");
		
		while(n >0 ){
			
			
			String s1 = qu.poll();
			
			System.out.println(s1);
			
			String s2 = s1;
			
			s1 = s1+"0";
			
			qu.add(s1);
			
			qu.add(s2+"1");
			
			n--;
			
			
		}
		
		
		
		

	}

}
