/*
package linkedlist;



public class InterSectionLinkedList {

	public static void main(String[] args) {

		Node headA =null;
		Node headB = null;
		Node a1 = new Node(1 , null); 
		Node a2 = new Node(2 , a1);
		Node a3 = new Node(3 , a2);Node a4 = new Node(4, a3);Node a5 = new Node(5 , a4);Node a6 = new Node(6 , a5);
		
		headA= a6;
		
		Node b1 = new Node(20 , null);
		Node b2 = new Node(30 , a5);
		b1.next = b2;
		
		headB = b1;
		
		System.out.println(FindMergeNode(headA , headB));

	}



	*/
/*
	 * Find merge point of two linked lists head pointer input could be NULL as well
	 * for empty list Node is defined as class Node { int data; Node next; }
	 *//*

static int  FindMergeNode(Node headA, Node headB) {
  // Complete this function
  // Do not write the main method. 
  
  Node currA = headA;
  Node currB = headB;
  int lenA = 1;
  int lenB = 1;
  while(currA!=null){
      
      lenA++;
      currA = currA.next;
  }
  
   while(currB!=null){
      
      lenB++;
      currB = currB.next;
  }
  
    currA = headA;
    currB = headB;
  int diff =0;
  
  if(lenA > lenB){
     
     diff = lenA-lenB;
      
     while(diff >0){
         
         currA = currA.next;
         diff--;
     }
      
  } else {
      
      diff = lenB -lenA;
      
      while(diff >0){
          
          currB = currB.next;
          diff--;
      }
  }
  
  while(currA !=null && currB!=null){
      
      if(currA==currB){
           return currA.data;
      }
      
      currA = currA.next;
      currB = currB.next;
      
     
  }
  return 0;
}

}
*/
