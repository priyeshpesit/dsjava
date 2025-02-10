package stack;

import java.util.Stack;

public class StackgetMin {
	
	Stack<Integer> stack = new Stack<>();
	Stack<Integer> stackmin = new Stack<>();


	public static void main(String[] args) {
		
     
		StackgetMin smin = new StackgetMin();
		smin.push(12); smin.push(22); smin.push(62); smin.push(21); smin.push(29); smin.push(77); smin.push(2); smin.push(102);
		
		System.out.println(smin.getMin());

		
		smin.pop();
		smin.pop();
		smin.pop();
		smin.pop();
	
		
		System.out.println(smin.getMin());
		
	

	}

	
	public void push(int data){
		
		stack.push(data);
		
		if(stackmin.isEmpty() || stackmin.peek() >=data){
			
			stackmin.push(data);
		}
		
	}
	
	
	public int pop (){
		
		int result = stack.pop();
	   
		
		if(stackmin.peek()==result){
			stackmin.pop();
		}
		
		return result;
	}
	
	public int getMin(){
		
		return stackmin.peek();
	}
}
