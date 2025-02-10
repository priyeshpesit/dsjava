package stack;

import java.util.Arrays;
import java.util.Stack;

public class ComputeSpan {
	
	static Stack<Integer> stack = new Stack<Integer>();

	public static void main(String[] args) { 
		// TODO Auto-generated method stub
		
		int [] arr = { 1 , 1 , 1 , 1 };
		
		int [] span = new int[arr.length];
		
		compute(arr , span);
		
		System.out.println(Arrays.toString(span));

	}

	private static void compute(int[] arr, int[] span) {
       
		int h= -1;
		
		
		Stack<Integer> stack = new Stack<Integer>();
		for (int i = 0; i < arr.length; i++) {
			
			while(!(stack.isEmpty()) &&  arr[i] > arr[stack.peek()]){
				
				stack.pop();
			}
			
			if(stack.isEmpty())
				h=-1;
			else 
				h = stack.peek();
			
			span[i] = i-h;
			stack.push(i);
			
		}
		
		// TODO Auto-generated method stub
		
	}

}
