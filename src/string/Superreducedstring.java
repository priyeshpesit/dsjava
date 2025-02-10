package string;

import java.util.*;

public class Superreducedstring {
	
	


    static String super_reduced_string(String s){
    	
    	
    	StringBuffer sb  = new StringBuffer(s);
    	
    	for(int i =1 ; i<sb.length() && sb.length()>0 ; i ++){
    		
    		
    		if(sb.charAt(i) == sb.charAt(i-1)){
    			
    			sb.delete(i-1, i+1);
    			
    			i=0;
    		}
    	}
        

    	if(sb.length() == 0) 
    		return "Empty String";
        else 
        	return sb.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.next();

        String result = super_reduced_string(s);
        System.out.println(result);
    }

}
