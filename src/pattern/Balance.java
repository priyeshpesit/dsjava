package pattern;

import java.util.Scanner;
import java.util.Stack;

public class Balance {
	
	static Stack<Character> stack = new Stack<Character>();

	public static void main(String[] args) {
		
		Scanner scr = new Scanner(System.in);
		
		while(scr.hasNext()){
			
			String input = scr.nextLine();
			
			System.out.println(balance(input));
		}
		// TODO Auto-generated method stub

	}

	private static boolean balance(String input) {
		
		char ch [] = input.toCharArray();
		
		 for(char fg : ch){
			 
			 if(fg == '{' || fg == '[' || fg == '('){
				 stack.push(fg);
				 }
			 
			if(fg == '}'){
			   if(stack.size()==0 || stack.pop()!='{')
				   return false;
				}
			if(fg == ']'){
				   if(stack.size()==0 || stack.pop()!='[')
					   return false;
					}
			if(fg == ')'){
				   if(stack.size()==0 || stack.pop()!='(')
					   return false;
					}
		 }
		// TODO Auto-generated method stub
		return stack.size()==0;
	}

}
