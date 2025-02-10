package binaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

  class TreeNode {
	     int val;
	     TreeNode left;
	     TreeNode right;
	     TreeNode() {}
	     TreeNode(int val) { this.val = val; }
	     TreeNode(int val, TreeNode left, TreeNode right) {
	         this.val = val;
	         this.left = left;
	         this.right = right;
	     }
	 }
	

/* ===================================================
 The Binary Search Tree for CS171
 =================================================== */
public class BST {
	public Node root; // References the root node of the BST

	public BST() {
		root = null;
	}

	/*
	 * ================================================================
	 * findNode(k): find node with key k
	 * 
	 * Return: reference to (k,v) IF k is in BST set myParent to parent node
	 * (used by put() and remove())
	 * ================================================================
	 */

	public Node myParent; // Used by findNode() to save parent node

	public Node findNode(double x) {
		Node curr_node; // Help variable
		Node prev_node; // Help variable

		/*
		 * -------------------------------------------- Find the node with
		 * search value == "x" in the BST
		 * --------------------------------------------
		 */
		curr_node = root; // Always start at the root node
		prev_node = root; // Remember the previous node for insertion

		while (curr_node != null) {
			if (x == curr_node.value) {
				// Found search value in BST
				myParent = prev_node; // Set myParent
				return curr_node;
			} else if (x < curr_node.value) {
				prev_node = curr_node; // Remember prev. node
				curr_node = curr_node.left; // Continue search in left subtree
			} else // This must be true: ( x > curr_node.value )
			{
				prev_node = curr_node; // Remember prev. node
				curr_node = curr_node.right; // Continue search in right subtree
			}
		}

		/*
		 * ====================================== When we reach here, x is NOT
		 * in BST ======================================
		 */
		myParent = prev_node; // Set myParent
		return null; // Return not found
	}

	/*
	 * ================================================================ put(x):
	 * store (x) into the BST
	 * 
	 * 1. if the search value "x" is found in the BST, don't insert 2. if the
	 * search value "x" is NOT found in the BST, we insert a new node containing
	 * (x) ================================================================
	 */
	public void put(int x) {
		Node p; // Help variable

		/*
		 * ---------------------------------------------------------- Just like
		 * linked list, insert in an EMPTY BST must be taken care off separately
		 * by an if-statement
		 * ----------------------------------------------------------
		 */
		if (root == null) { // Insert into an empty BST

			root = new Node(x);
			return;
		}

		/*
		 * ---------------------------------------------------- Find the node
		 * with search value == "x" in the BST
		 * ----------------------------------------------------
		 */
		p = findNode(x);

		if (p != null) {
			return; // x is already there.... don't insert again
		}

		/*
		 * -------------------------------------------- Insert a new node (x)
		 * under myParent !!! --------------------------------------------
		 */
		Node q = new Node(x);

		if (x < myParent.value)
			myParent.left = q; // Add q as left child
		else
			myParent.right = q; // Add q as right child
	}

	public Node getRoot() {
		return root;
	}

	public void setRoot(Node root) {
		this.root = root;
	}

	/*
	 * ======================================================= remove(x): delete
	 * node containg search value x
	 * =======================================================
	 */
	public void remove(double x) {
		Node p; // Help variable
		Node parent; // parent node
		Node succ; // successor node

		/*
		 * -------------------------------------------- Find the node with
		 * search value == "x" in the BST
		 * --------------------------------------------
		 */
		p = findNode(x);

		if (p == null)
			return; // Not found ==> nothing to delete....

		/*
		 * ======================================================== Hibbard's
		 * Algorithm ========================================================
		 */

		if (p.left == null && p.right == null) // Case 0: p has no children
		{
			if (p == root) {
				root = null;
				return;
			}

			parent = myParent; // myParent was set by findNode(x)....

			/*
			 * -------------------------------- Delete p from p's parent
			 * --------------------------------
			 */
			if (parent.left == p)
				parent.left = null;
			else
				parent.right = null;

			return;
		}

		if (p.left == null) // Case 1a: p has 1 (right) child
		{
			if (p == root) {
				root = root.right;
				return;
			}

			parent = myParent; // myParent was set by findNode(x)....

			/*
			 * ---------------------------------------------- Link p's right
			 * child as p's parent child
			 * ----------------------------------------------
			 */
			if (parent.left == p)
				parent.left = p.right;
			else
				parent.right = p.right;

			return;
		}

		if (p.right == null) // Case 1b: p has 1 (left) child
		{
			if (p == root) {
				root = root.left;
				return;
			}

			parent = myParent; // myParent was set by findNode(x)....

			/*
			 * ---------------------------------------------- Link p's left
			 * child as p's parent child
			 * ----------------------------------------------
			 */
			if (parent.left == p)
				parent.left = p.left;
			else
				parent.right = p.left;

			return;
		}

		/*
		 * ================================================================
		 * Tough case: node has 2 children - find successor of p
		 * 
		 * succ(p) is as as follows: 1 step right, all the way left
		 * 
		 * Note: succ(p) has NOT left child !
		 * ================================================================
		 */

		if (p.right.left == null) {
			/*
			 * ====================================================== Special
			 * case: the right node of p IS the successor ! Replace p with
			 * p.right ======================================================
			 */
			p.value = p.right.value; // Replace p value
			p.right = p.right.right; // Replace p right subtree

			return; // Done
		}

		succ = p.right; // p has 2 children....
		Node succParent = p; // Init. p as the parent of succ

		/*
		 * ---------------------------------- Find the successor node of p
		 * ---------------------------------
		 */
		while (succ.left != null) {
			succParent = succ; // Track succ's parent
			succ = succ.left;
		}

		p.value = succ.value; // Replace p with successor info.
		succParent.left = succ.right; // Link right tree to parent's left
	}

	/*
	 * ======================================================= Show what the BST
	 * look like.... =======================================================
	 */

	public void printnode(Node x, int h) {
		for (int i = 0; i < h; i++)
			System.out.print("        ");

		System.out.println("[" + x.value + "]");
	}

	public void printBST() {
		showR(root, 0);
		System.out.println("================================");
	}

	public void showR(Node t, int h) {
		if (t == null)
			return;

		showR(t.right, h + 1);
		printnode(t, h);
		showR(t.left, h + 1);
	}

	public void inorder() {

		Stack<Node> st = new Stack<Node>();

		boolean done = false;

		if (root == null)
			return;

		Node curr = root;

		while (!done) {

			if (curr != null) {
                        st.push(curr);
                        curr = curr.left;
           } else {
                   if (st.isEmpty())
					done = true; 
                   else {
                    curr = st.pop();
                    System.out.print(curr.value + " ");
                    curr = curr.right;
				}
            }
		}
		// TODO Auto-generated method stub
      }

	public void preOrder() {
		// TODO Auto-generated method stub
		
		Stack<Node> st = new Stack<>();
		Queue<Node> qu = new  LinkedList<>();
		Node curr;
		
		st.push(root);
		
		while(!st.isEmpty()){
			
			curr=st.pop();
			qu.add(curr);
			
			//st.pop();
			
			if(curr.right!=null)
			st.push(curr.right);
			if(curr.left!=null)
			st.push(curr.left);
			
			
		}
		
		while(qu.size()!=0){
			
			System.out.println(qu.remove().value);
		}
		

	}

	public void postOrder() {
		
		Stack<Node> st = new Stack<>();
		Stack<Node> out = new Stack<>();
		
		Node curr;
		st.push(root);
     
		while(!st.isEmpty()){
			
			 curr = st.peek();
			 out.push(curr);
			 st.pop();
			 
			 if(curr.left!=null)
				 st.push(curr.left);
			 if(curr.right!=null)
				 st.push(curr.right);
			 
		}
		
		
		while(!out.isEmpty()){
			
			System.out.println(out.pop().value);
		}
			
	}
	
	public void postOrderTraversal(){
		
		List<Integer> res = new LinkedList<Integer>();
		Stack<Node> st = new Stack<Node>();
		
		Node prev =null,ptr = root;
		
		st.push(root);
		
		while(true){
			
			
			while(ptr.left !=null){
				
				st.push(ptr);
				ptr = ptr.left;
			}
			
			while(ptr.right == null || ptr.right == prev){
				
				
				System.out.println(ptr.value + " , ");
				
				prev = ptr;
				
				if(st.isEmpty()){
					
					return;
					
				}
				
				ptr = st.pop();
			}
			
			st.push(ptr);
			ptr = ptr.right;
			
		}
	}
	
	public void postorderTraversalStack() {

		List<Integer> res = new LinkedList<Integer>();
		Stack<Node> st = new Stack<Node>();

		if (root != null) {
			st.push(root);
		}
		Node prev = null;

		while (!st.isEmpty()) {

			Node curr = st.peek();

			if (prev == null || prev.left == curr || prev.right == curr) {

				if (curr.left != null) {

					st.push(curr.left);
				} else if (curr.right != null) {

					st.push(curr.right);
				}

			} else if (curr.left == prev) {

				if (curr.right != null)

					st.push(curr.right);

			}

			else {

				res.add(curr.value);
				st.pop();

			}

			prev = curr;
		}

		System.out.println("Post Order traversal" + res);

	}
	
	public List<Integer> postorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();
		if(root == null) return list;
		Stack<TreeNode> stack = new Stack<>();
		stack.push(root);
		while(!stack.empty()){
			root = stack.pop();
			list.add(0, root.val);
			if(root.left != null) stack.push(root.left);
			if(root.right != null) stack.push(root.right);
		}
		return list;
	}
	//Preorder traversal : Binary Tree Preorder Traversal
	
	public List<Integer> preorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();
		if(root == null) return list;
		Stack<TreeNode> stack = new Stack<>();
		stack.push(root);
		while(!stack.empty()){
			root = stack.pop();
			list.add(root.val);
			if(root.right != null) stack.push(root.right);
			if(root.left != null) stack.push(root.left);
		}
		return list;
	}
	//Inorder traversal : Binary Tree Inorder Traversal
	
	public List<Integer> inorderTraversal(TreeNode root) {
		List<Integer> list = new ArrayList<>();
		if(root == null) return list;
		Stack<TreeNode> stack = new Stack<>();
		while(root != null || !stack.empty()){
			while(root != null){
				stack.push(root);
				root = root.left;
			}
			root = stack.pop();
			list.add(root.val);
			root = root.right;
		}
		return list;
	}
	public void postorderTraversal() {
        List<Integer> res = new ArrayList<>();
        if(root==null) {
            return ;
        }
        Stack<Node> stack = new Stack<Node>();
        stack.push(root);
        while(!stack.isEmpty()) {
            Node temp = stack.peek();
            if(temp.left==null && temp.right==null) {
                Node pop = stack.pop();
                res.add(pop.value);
            }
            else {
                if(temp.right!=null) {
                    stack.push(temp.right);
                    temp.right = null;
                }
                if(temp.left!=null) {
                    stack.push(temp.left);
                    temp.left = null;
                }
            }
        }
        
        
        for(int i=0;i<res.size()-1;i++){
        	
        	System.out.println(res.get(i));
        
        }
    }

	public void levelOrder() {
	
		Queue<Node> qu = new LinkedList<Node>();
		
		Node node = root;
		
		qu.add(node);
		
		   while(!qu.isEmpty()){
			   
			   Node temp = qu.poll();
			   System.out.println(temp.value);
			   if(temp.left!=null)
			   qu.add(temp.left);
			   
			   if(temp.right!=null)
			   qu.add(temp.right);
			   
			   
		   }
						
		
	}
	public double findmax(){
		
		return findmax(root);
	}
	

	public double findmax(Node root) {
	

		double maxvalue = Integer.MIN_VALUE;
		
		if(root!=null){
			
			double leftmax = findmax(root.left);
			double rightmax=findmax(root.right);
			
			if(leftmax>rightmax){
				
				maxvalue=leftmax;
			}
			else
	        maxvalue=rightmax;
			
		   maxvalue=Math.max(root.value, maxvalue);
		}
		
		return maxvalue;
		
		
	}

	public int getHeight(Node node) {
		
		   if(node==null)
			   return 0;
		   
		  int leftH = getHeight(node.left);
		  int rightH=getHeight(node.right);
		  
		  return (leftH>rightH ? 1+leftH:1+rightH);


		
	}

	int counter=0;
	public int getsize(Node node) {
	    counter++;
		System.out.println( " Counter " + counter  + "Node value " + node);
		  if(node==null)
		return 0;
		  
		  int lsize = getsize(node.left);
		  System.out.println("lsize " + lsize);
		  int rsize= getsize(node.right);
		  System.out.println("rsize " + rsize);
		  
		  int tot = 1+lsize+rsize;
		  System.out.println("Total = " + tot);
		  return tot;
	}

	public boolean hasPathSum(Node root, int i, List<Integer> result) {

		if (root == null)
			return false;

		if (root.left == null && root.right == null) {

			if (i == root.value) {
				result.add(root.value);
				return true;
			} else
				return false;
		}

		int subsum = i - root.value;

		if (root.left != null) {
			boolean hasPath = hasPathSum(root.left, subsum, result);

			if (hasPath) {
				result.add(root.value);
				return true;

			}
		}

		if (root.right != null) {
			boolean hasPath = hasPathSum(root.right, subsum, result);

			if (hasPath) {
				result.add(root.value);
				return true;

			}

		}

		return false;
	}

	public void printAllpath(Node root, List<Node> list) {
		
		if(root==null)
			return;
		list.add(root);
		printAllpath(root.left, list);
		printAllpath(root.right, list);
		
		if(root.left==null && root.right==null){
			System.out.println(list);
		}
		list.remove(root);
	
		
	}

	public boolean isBST(Node root) {
		
         return  isBST(root , Double.MIN_VALUE , Double.MAX_VALUE);
		
		
	}

	private boolean isBST(Node root, double minValue, double maxValue) {
		
		           if(root==null)
		        	   return true;
		           
		     if(root.value < minValue || root.value > maxValue)
		    	   return false;
		     
		      return isBST(root.left , minValue , root.value-1) && isBST(root.right , root.value+1 , maxValue);
		     
		
	}

	public boolean isBalanced(Node root) {
		
		if(checkHeight(root)==-1)
			return false;
		else
			return true;

	}
	
	
	public int checkHeight(Node root){
		
		

	    if(root==null)
	    	return 0;
	    
	    int leftHeight = checkHeight(root.left);
	    
	    if(leftHeight==-1){
	       
	    	  return -1;
	    }
	    
	    int rightHeight = checkHeight(root.right);
	    
	    if(rightHeight ==-1){
	    	 
	    	return -1;
	    }
	
	    if(Math.abs(leftHeight - rightHeight) >1){
	    	return -1;
	    }
	    else
	    	return Math.max(leftHeight, rightHeight) +1;
		
	}

	public void mirror() {
		// TODO Auto-generated method stub
		
		mirror(root);
		
	}

	private Node mirror(Node root) {
		
		if(root==null)
			return root;
		
		Node left = mirror(root.left);
		Node right = mirror(root.right);
		
	root.right=left;
	root.left=right;
	
	return root;
	
		
		
	
		
	}


}