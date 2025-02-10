package binaryTree.traversal;

import binaryTree.BST;

public class Mirror {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		BST x  = new BST();
		
	     x.put( 50 );
	      x.put( 30 );
	      x.put( 70 );
	      x.put( 10 );
	      x.put( 5 );
	      x.put( 7 );
	      x.put( 40 );
	      x.put( 39 );
	      x.put( 38 );
	      x.put( 45 );
	      x.put( 80 );
	      x.put( 90 );
	      x.put( 75 );
	      
	      x.inorder();
	      
	      x.mirror();
	      
	      System.out.println();
	      x.inorder();

	}

}
