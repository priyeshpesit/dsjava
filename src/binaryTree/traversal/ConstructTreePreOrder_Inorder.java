package binaryTree.traversal;

// Java program to construct a tree using inorder and preorder traversal
 
// A binary tree NodeP
class NodeP {
	 
    char data;
    NodeP left, right;
 
    NodeP(char item) {
        data = item;
        left = right = null;
    }
}
 
public class ConstructTreePreOrder_Inorder {
 
    static NodeP root;
    static int preIndex = 0;
 
    /* Recursive function to construct binary of size len from
     Inorder traversal in[] and Preorder traversal pre[].  Initial values
     of inStrt and inEnd should be 0 and len -1.  The function doesn't
     do any error checking for cases where inorder and preorder
     do not form a tree */
    NodeP buildTree(char in[], char pre[], int inStrt, int inEnd) {
 
        if (inStrt > inEnd) {
            return null;
        }
 
        /* Pick current NodeP from Preorder traversal using preIndex
         and increment preIndex */
        NodeP tNode = new NodeP(pre[preIndex++]);
 
        /* If this NodeP has no children then return */
        if (inStrt == inEnd) {
            return tNode;
        }
 
        /* Else find the index of this NodeP in Inorder traversal */
        int inIndex = search(in, inStrt, inEnd, tNode.data);
 
        /* Using index in Inorder traversal, construct left and
         right subtress */
        tNode.left = buildTree(in, pre, inStrt, inIndex - 1);
        tNode.right = buildTree(in, pre, inIndex + 1, inEnd);
 
        return tNode;
    }
 
    /* UTILITY FUNCTIONS */
    /* Function to find index of value in arr[start...end]
     The function assumes that value is present in in[] */
    int search(char arr[], int strt, int end, char value) {
        int i;
        for (i = strt; i <= end; i++) {
            if (arr[i] == value) {
                return i;
            }
 
        }
        return i;
    }
 
    /* This funtcion is here just to test buildTree() */
    void printInorder(NodeP NodeP) {
        if (NodeP == null) {
            return;
        }
 
        /* first recur on left child */
        printInorder(NodeP.left);
 
        /* then print the data of NodeP */
        System.out.print(NodeP.data + " ");
 
        /* now recur on right child */
        printInorder(NodeP.right);
    }
 
    // driver program to test above functions
    public static void main(String args[]) {
    	ConstructTreePreOrder_Inorder tree = new ConstructTreePreOrder_Inorder();
        char in[] = new char[]{'D', 'B', 'E', 'A', 'F', 'C'};
        char pre[] = new char[]{'A', 'B', 'D', 'E', 'C', 'F'};
        int len = in.length;
        NodeP mynode = tree.buildTree(in, pre, 0, len - 1);
 
        // building the tree by printing inorder traversal
        System.out.println("Inorder traversal of constructed tree is : ");
        tree.printInorder(mynode);
    }
}