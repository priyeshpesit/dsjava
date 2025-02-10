package geeks.stack;

import java.util.Stack;




/*Find if an expression has duplicate parenthesis or not

Given an balanced expression, find if it contains duplicate parenthesis or not. A set of parenthesis are duplicate if same subexpression is 
surrounded by multiple parenthesis.

Examples:

Below expressions have duplicate parenthesis - 
((a+b)+((c+d)))
The subexpression "c+d" is surrounded by two
pairs of brackets.

(((a+(b)))+(c+d))
The subexpression "a+(b)" is surrounded by two 
pairs of brackets.

(((a+(b))+c+d))
The whole expression is surrounded by two 
pairs of brackets.

Below expressions don't have any duplicate parenthesis -
((a+b)+(c+d)) 
No subsexpression is surrounded by duplicate
brackets.

((a+(b))+(c+d))
No subsexpression is surrounded by duplicate
brackets.

It may be assumed that the given expression is valid and there are not any white spaces present.

We strongly recommend you to minimize your browser and try this yourself first.

The idea is to use stack. We iterate through the given expression and for each character in the expression, if the character is a open 
parenthesis ‘(‘ or any of the operators or operands, we push it to the stack. If the character is close parenthesis ‘)’, then pop characters from the
 stack till matching open parenthesis ‘(‘ is found. However if the immediate pop hits is open parenthesis ‘(‘, then we have found a duplicate 
 parenthesis. For example, (((a+b))+c) has duplicate brackets around “a+b”. When we reach second “)” after a+b, we have “((” in the stack. 
 Since the top of stack is a opening bracket, we conclude that there are duplicate brackets..*/

public class FindDuplicateParantheses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 // input balanced expression
	    String str ="((a+b)+(c+d))";
	    				//"(((a+(b))+(c+d)))";
	 
	    if (findDuplicateparenthesis(str))
	        System.out.println("Duplicate Found ");
	    else
	        System.out.println("No Duplicates Found ");

	}

	private static boolean findDuplicateparenthesis(String str) {
		// TODO Auto-generated method stub
		
		Stack<Character> stack = new Stack<Character>();
		
		for(char ch : str.toCharArray()){
			
			if (ch == ')')
	        {
	            // pop character from the stack
	            char top = stack.peek();
	            stack.pop();
	 
	            // if immediate pop is a open parenthesis '(',
	            // we have found duplicate
	            if (top == '(')
	                return true;
	 
	            // else we continue popping characters from the
	            // stack till open parenthesis '(' is encountered
	            else
	            {
	                while (top != '(')
	                {
	                    top = stack.peek();
	                    stack.pop();
	                }
	            }
	        }
	 
	        // push open parenthesis '(', operators and
	        // operands to stack
	        else
	            stack.push(ch);
		}
		
		return false;
	}

}
