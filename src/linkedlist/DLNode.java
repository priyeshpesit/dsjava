package linkedlist;

public class DLNode {
	
	protected int data;
	
	protected DLNode next;
	
	protected DLNode prev;

	public int getData() {
		return data;
	}

	public void setData(int data) {
		this.data = data;
	}

	public DLNode(int data) {
		super();
		this.data = data;
		this.next = null;
		this.prev = null;
	}

	public DLNode(int data, DLNode next, DLNode prev) {
		super();
		this.data = data;
		this.next = next;
		this.prev = prev;
	}

	public DLNode getNext() {
		return next;
	}

	public void setNext(DLNode next) {
		this.next = next;
	}

	public DLNode getPrev() {
		return prev;
	}

	public void setPrev(DLNode prev) {
		this.prev = prev;
	}

	
	
	
	}
