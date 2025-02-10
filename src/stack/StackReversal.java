package stack;

import java.util.Stack;

public class StackReversal {
	
	Stack<Integer> smin = new Stack<>();

	public static void main(String[] args) {
	
		StackReversal sr = new StackReversal();
		
		sr.push();
		sr.reversal();
		
	
		

	}




	private void reversal() {
		
		System.out.println(smin );
		
		System.out.println("Stack aftre reversal");
		
		reverse(smin);
		System.out.println(smin);
		
	}




	private void reverse(Stack<Integer> stack) {

	     if(stack.isEmpty()){
	    	 return;
	     }
	     int temp = stack.pop();
	     reverse(stack);
	     pushAtBottom(stack , temp);
	    				 
		
	}




	private void pushAtBottom(Stack<Integer> stack, int data) {
		
		System.out.println(" psh called fpr " + data);

           if(stack.isEmpty()){
        	   
        	   stack.push(data);
        	   return;
           }
           int temp = stack.pop();
           pushAtBottom(stack , data);
            stack.push(temp);
		
	}




	private void push() {
		
		smin.push(12); smin.push(22); smin.push(62); smin.push(21); smin.push(29); smin.push(77); smin.push(2); smin.push(102);
		
	}

}
