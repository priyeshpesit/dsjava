package numbers;

import java.awt.image.ConvolveOp;
import java.util.Stack;

public class AddTwoBinaryNumbers {
	
	
	public static void main(String[] args) {
		
		
		String s1 = convertoBinary(45);
		String s2 = convertoBinary(5);
		
		System.out.println(addBinary(s1, s2));
		
		
	}
	
	
	public static String convertoBinary(int num){
		
		 Stack<Integer> stack = new Stack<Integer>();
		 StringBuffer sb = new StringBuffer();
		 
		    // User input 
		    System.out.println("Enter decimal number: ");
		
		 
		    while (num != 0)
		    {
		      int d = num % 2;
		      stack.push(d);
		      num /= 2;
		    } 
		 
		    System.out.print("\nBinary representation is:");
		    while (!(stack.isEmpty() ))
		    {
		     
		    	sb.append(String.valueOf(stack.pop()));
		    }
		    return sb.toString();
		  }
		
		
	public static String addBinary(String a, String b) {
	    if(a==null || a.length()==0)
	        return b;
	    if(b==null || b.length()==0)
	        return a;
	 
	    int pa = a.length()-1;
	    int pb = b.length()-1;
	 
	    int flag = 0;
	    StringBuilder sb = new StringBuilder();
	    while(pa >= 0 || pb >=0){
	        int va = 0;
	        int vb = 0;
	 
	        if(pa >= 0){
	            va = a.charAt(pa)=='0'? 0 : 1;    
	            pa--;
	        }
	        if(pb >= 0){
	            vb = b.charAt(pb)=='0'? 0: 1;
	            pb--;
	        }
	 
	        int sum = va + vb + flag;
	        if(sum >= 2){
	            sb.append(String.valueOf(sum-2));
	            flag = 1;
	        }else{
	            flag = 0;
	            sb.append(String.valueOf(sum));
	        }
	    }
	 
	    if(flag == 1){
	        sb.append("1");
	    }
	 
	    String reversed = sb.reverse().toString();
	    return reversed;
	}
	

}
