package linkedlist;

public class LinkedListLoop
	{
	    private static class node
	    {
	        int data;
	        node next;
	        
	        node(int data)
	        {
	            this.data = data;
	        }
	    }
	
	    node head;
	    node tail;
	
	    LinkedListLoop() 
	    {
	    }
	
	    LinkedListLoop(int data)
	    {
	        node n1 = new node(data);
	        this.head = n1;
	        this.tail = n1;
	    }
	
	
	     
	    public void introduceLoop(int length)
	    {
	        if (this.head == null)
	        {
	            System.out.println("Empty List. Loop can not be inserted" );
	            return;
	        }
	        
	        node p1 = this.head, p2 = this.head;
	        
	        int count = 0;
	        while (count < length)
        {
	            if (p2 == null) 
	            {
	            	System.out.println("Incorrect length of the loop given" );
               break;
	            }
	            p2 = p2.next;
	            count++;
	        }
	        
	        node prevP2 = null;
	        while (p2 != null)
	        {
	            prevP2 = p2;
	            p2 = p2.next;
	            p1 = p1.next;
	        }
	        
	        
	        prevP2.next = p1;
	        System.out.println("Loop of length "  + length + " added starting at node "  + p1.data);
	    }
	    
	     
   public node findLoopStart()
	    {
	        if (this.head == null)
	        {
	            System.out.println("Empty list" );
	            return null;
	        }
	        node p1 = this.head;
	        node p2 = p1;
	
	         
	        do
	        {
	            if (p1 == null || p2 == null || p2.next == null)
	            {
	                System.out.println("No loop found" );
	                return null;
	            }
	            p1 = p1.next;
	            p2 = p2.next.next;
	        } while (p1 != p2);
	
	         
	        p1 = this.head;
	        while (p1 != p2)
	        {
	            p1 = p1.next;
	            p2 = p2.next;	        }
	        
	        return p1;
	    }
	    
	
	    public void addNode_Tail(int data)
	    {
	         
	         
	        if (this.head == null)
	        {
	            LinkedListLoop l_temp = (new LinkedListLoop(data));
	            this.head = l_temp.head;
                   this.tail = l_temp.tail;
	            return;
	        }
	        	         
	        node n = new node(data);
	        
	        node current = this.head, prev = null;
	        
	        while (current != null)
	        {
	            prev = current;
	            current = current.next;
	        }	        
	        prev.next = n;
	        this.tail = n;  
	    }
	    
	    
	    public static void main(String[] args)
	    {
	        LinkedListLoop list = new LinkedListLoop();
	        
	         
	        list.addNode_Tail(9);
	        list.addNode_Tail(1);
	        list.addNode_Tail(2);
	        list.addNode_Tail(3);
	        list.addNode_Tail(4);
	
	         
	         
	        list.introduceLoop(3);	        
	         
	        int data = list.findLoopStart().data;
	        System.out.print("\nloop detected starting at node " +data);
	    }
	}