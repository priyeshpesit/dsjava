package stack;

import java.util.*;

import OwnImplementation.ArraiList;

public class SetOfStacks {
	
	int threshold;
	List<Stack> listOfStack = new ArrayList<Stack>();
	
	

	public SetOfStacks(int threshold) {
		super();
		this.threshold = threshold;
	}



	public static void main(String[] args) {
		
		SetOfStacks listStack = new SetOfStacks(3);
		
		listStack.push(4); listStack.push(5); listStack.push(14); listStack.push(3); listStack.push(2);
		listStack.push(47); listStack.push(40); listStack.push(41); listStack.push(18); listStack.push(9);
		listStack.push(42); listStack.push(21); listStack.push(56); listStack.push(49); listStack.push(50);
		
		
	}



	private void push(int i) {

		Stack stack = getlastStack();

		if (stack == null) {

			Stack<Integer> st = new Stack<Integer>();
			st.push(i);
			this.listOfStack.add(st);
		}

		else {

			if (stack.size() == this.threshold) {

				Stack<Integer> st = new Stack<Integer>();
				st.push(i);
				this.listOfStack.add(st);

			}

			else {

				stack.push(i);
			}

		}

	}


	private Stack getlastStack() {
		
		int size= this.listOfStack.size();
		
		if(size<=0){
			return null;
		}
		else
			return this.listOfStack.get(size-1);
		
	}

}
