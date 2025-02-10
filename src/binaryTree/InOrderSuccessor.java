package binaryTree;

public class InOrderSuccessor {
	
	static BST x   = new BST();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	
		
	     x.put( 50 );
	      x.put( 30 );
	      x.put( 70 );
	      x.put( 10 );
	      x.put( 5 );
	      x.put( 7 );
	      x.put( 40 );
	      x.put( 39 );
	      x.put( 38 );
	     // x.put( 45 );
	      x.put( 80 );
	      x.put( 90 );
	      x.put( 75 );
	      
	      Node  inOrderSucc = getInOrderSuccessor(x.root , 40.0);
	      
	      System.out.println(inOrderSucc.value);

	}

	private static Node getInOrderSuccessor(Node root, double i) {
		
		Node node =  x.findNode(i);
		
		if(node == null)
			return null;
		
		//Case 1 Node has right subtree
		
		if(node.right !=null) {
			
			Node tem = node.right;
			
			while(tem.left!=null) {
				 
				tem = tem.left;
			}
			
			return tem;
		}  else {
			
			   Node successor = null;
			   
			   Node ancestor =  root;
			   
			   while(ancestor!=node) {
				   
				     if(node.value < ancestor.value) {
				    	 
				    	   successor = ancestor;
				    	   ancestor = ancestor.left;
				     } else {
				    	 
				    	    ancestor = ancestor.right;
				     }
			   }
			
			      return successor;
		}
		
		
		
	}

}
