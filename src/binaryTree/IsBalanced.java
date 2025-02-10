package binaryTree;

public class IsBalanced {

	public static void main(String[] args) {
	
		BST x  = new BST();
		
	     x.put( 50 );
	      x.put( 30 );
	      x.put(10);
	      x.put(5);
	      x.put(70);
	      x.put(60);
	      x.put(80);

	      
	      boolean isBalanced=x.isBalanced(x.root);
	      
	      System.out.println(isBalanced);

	}

}
