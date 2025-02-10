/*
package stack;

import java.util.function.Supplier;

import linkedlist.Node;

public class LinkedStack {

	int length;
	Node top;

	public LinkedStack(int length, Node top) {
		super();
		this.length = length;
		this.top = top;
	}

	public LinkedStack() {
		length = 0;
		top = null;

	}

	public void push(int data) {

		Node temp = new Node(data);
		temp.setNext(top);
		top = temp;
		length++;
	}

	public int pop() throws Exception {

		if (isEmpty()) {

			throw new Exception("Stack Empty");
		}

		int result = top.getData();
		top = top.getNext();
		length--;

		return result;

	}

	@Override
	public String toString() {

		Supplier<StringBuilder> sb = StringBuilder::new;

		StringBuilder stb = sb.get();

		Node curr = top;

		while (curr != null) {

			stb.append(curr.getData() + " ,");
			curr = curr.getNext();

		}

		return stb.toString();
	}

	public boolean isEmpty() {

		return length == 0;

	}

	public int peek() throws Exception {

		if (isEmpty()) {

			throw new Exception("Stack Empty");
		}

		return top.getData();

	}

	public int size() {
		return length;
	}
}
*/
