/*
package linkedlist;

public class LinkedStack {

	Node top;
	int length;

	public LinkedStack() {
		super();
		this.top = null;
		this.length = 0;
		;
	}

	public int peek() {

		return this.top.getData();

	}

	public int pop() throws Exception {

		if (length == 0)
			throw new Exception("Stack is Empty");
		int result = this.top.getData();
		this.top = this.top.getNext();
		length--;
		return result;
	}

	// Adds the specified data to the top of this stack.
	public void push(int data) throws Exception {

		Node node = new Node(data);
		node.setNext(this.top);
		this.top = node;
		length++;

	}
	
	@Override
	public String toString(){
		
		StringBuilder res= new StringBuilder();
		
		Node curr = this.top;
		
		while(curr!=null){
			
			res.append(curr + "\n");
			curr=curr.getNext();
		}
		
		return res.toString();
		
	}

}
*/
