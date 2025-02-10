package amzn;

import java.util.Stack;

public class RedundantBraces {
	
		/*
		 * Stack<Character> stack = new Stack<Character>();
		 * 
		 * for(int i = 0; i < a.length(); i++) { if(a.charAt(i) == '(' || a.charAt(i) ==
		 * '+' || a.charAt(i) == '-' || a.charAt(i) == '*' || a.charAt(i) == '/') {
		 * stack.push(a.charAt(i)); } else if (a.charAt(i) == ')') { boolean
		 * didPopSymbol = false; while(stack.peek() != '(') { didPopSymbol = true;
		 * stack.pop(); } if(!didPopSymbol) return 1; stack.pop(); } } return 0;
		 */
	
	/*
	 * Input: ((a+b)) 
	 * (a+(b)/c) 
	 * (a+b*(c-d)) 
	 * Output: Yes Yes No
	 * 
	 * Explanation: 1. ((a+b)) can reduced to (a+b), this Redundant 
	 * 2. (a+(b)/c) can
	 * reduced to (a+b/c) because b is surrounded by () which is redundant. 
	 * 3.
	 * (a+b*(c-d)) doesn't have any redundant or multiple brackets.
	 */
		
		static boolean checkRedundancy(String s) { 
	        // create a stack of characters  
	        Stack<Character> st = new Stack<>(); 
	        char[] str = s.toCharArray(); 
	        // Iterate through the given expression  
	        for (char ch : str) { 
	  
	            // if current character is close parenthesis ')'  
	            if (ch == ')') { 
	                char top = st.peek(); 
	                st.pop(); 
	  
	                // If immediate pop have open parenthesis '('  
	                // duplicate brackets found  
	                boolean flag = true; 
	  
	                while (top != '(') { 
	  
	                    // Check for operators in expression  
	                    if (top == '+' || top == '-'
	                            || top == '*' || top == '/') { 
	                        flag = false; 
	                    } 
	  
	                    // Fetch top element of stack  
	                    top = st.peek(); 
	                    st.pop(); 
	                } 
	  
	                // If operators not found  
	                if (flag == true) { 
	                    return true; 
	                } 
	            } else { 
	                st.push(ch); // push open parenthesis '(',  
	            }                // operators and operands to stack  
	        } 
	        return false; 
	}
	
	public static void main(String args[]) {
		
		RedundantBraces br = new RedundantBraces();
	  System.out.println(checkRedundancy("((a+b)+c)"));
	}
}


