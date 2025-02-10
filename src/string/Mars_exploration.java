package string;

import java.util.*;

public class Mars_exploration {

	public static void main(String[] args) {
	
		
		 Scanner in = new Scanner(System.in);
	        String S = in.next();
	        
	        char ch [] = S.toCharArray();
	        
	        int count =0;
	        
	        for(int i =0 , j=0 ; (i<ch.length/3 && j+2 <ch.length); i++ , j = j+3){
	            
	            String str = S.substring(j, j+3);
	            
	            if(!(str.equals("SOS"))){
	            	
	            	if(!(str.charAt(0) == 'S'))
	            		count ++;
	              	if(!(str.charAt(1) == 'O'))
	            		count ++;
	              	if(!(str.charAt(2) == 'S'))
	            		count ++;
	            	
	            }
	            	
	            
     }
	        
	        System.out.println(count);

	}

}
