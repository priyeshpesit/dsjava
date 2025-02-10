package binaryTree;

public class Node {
	
	
	public Node(int x) {
		
		this.value=x;
		// TODO Auto-generated constructor stub
	}


	public Node parent;
	
	public Node left;
	
	public Node right;
	
	
	@Override
	public String toString() {
		return "value=" + value;
	}


	public int value;


	

}
