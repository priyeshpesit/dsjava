package binaryTree;


import java.util.Scanner;

public class TestProg
{
   public static void main(String[] args)
   {
      Scanner in = new Scanner(System.in);

      BST x = new BST();  
                  // Key = String, Value = String

      x.put( 50 );
      x.put( 40 );
      x.put( 60 );
      x.put( 30 );
      x.put( 70 );
      x.put( 25 );
      x.put( 35 );
      x.put( 65 );
      x.put( 80 );
      x.put( 20 );
      x.put( 33 );
      x.put( 36 );
 
      //x.inorder();
      
    x.postOrderTraversal();
      
      //x.postOrder();
      
      

/*      System.out.println("Remove *************************");
      System.out.println("*** remove 7 ***");
      x.remove( 7 );
      x.printBST();

      System.out.println("*** remove 10 ***");
      x.remove( 10 );
      x.printBST();

      System.out.println("*** remove 70 ***");
      x.remove( 70 );
      x.printBST();

      System.out.println("*** remove 30 ***");
      x.remove( 30 );
      x.printBST();

      System.out.println("*** remove 38 ***");
      x.remove( 38 );
      x.printBST();

      System.out.println("*** remove 50 ***");
      x.remove( 50 );
      x.printBST();

      System.out.println("*** remove 75 ***");
      x.remove( 75 );
      x.printBST();

      System.out.println("*** remove 80 ***");
      x.remove( 80 );
      x.printBST();

      System.out.println("*** remove 90 ***");
      x.remove( 90 );
      x.printBST();

      System.out.println("*** remove 5 ***");
      x.remove( 5 );
      x.printBST();

      System.out.println("*** remove 39 ***");
      x.remove( 39 );
      x.printBST();

      System.out.println("*** remove 45 ***");
      x.remove( 45 );
      x.printBST();

      System.out.println("*** remove 40 ***");
      x.remove( 40 );
      x.printBST();*/

   }
}
