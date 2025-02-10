package binaryTree;

import java.util.ArrayList;
import java.util.List;

public class HasPathSum {

	public static void main(String[] args) {
		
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
	     // x.inorder();
	      
	      List<Integer> list = new ArrayList<>();
	      boolean hasPathSum = x.hasPathSum( x.root , 165 , list);
	      
	      System.out.println(hasPathSum  +  "Result  " + list);

	}

}
