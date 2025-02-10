
package linkedlist;

import java.util.Optional;
import java.util.Stack;



public class MyLinkedlist {

	public Node head;
	private int counter;
	public Node Nth = null;

	public void add(Node node) {

		if (head == null) {
			head = node;
		} else {
			Node current = head;
			while (current.getNext() != null) {
				current = current.getNext();
			}
			current.setNext(node);
		}
	}

	public void reverse() {

		Node prev, ptr, next;

		prev = null;

		ptr = this.head;

		while (ptr != null) {

			next = ptr.getNext();

			ptr.setNext(prev);

			prev = ptr;

			ptr = next;
		}

		this.head = prev;

		

		  Node sec = this.head.getNext();
		  
		  Node third = sec.getNext();
		  
		  sec.setNext(this.head); this.head.setNext(null);
		  
		  Node curr = third; Node prec = sec;
		  
		  while(curr!=null){
		  
		  Node temp = curr.getNext();
		  
		  curr.setNext(prec);
		  
		  prec = curr;
		  
		  curr = temp; }
		  
		  this.head= prec;
		 


	}

	public void add(Node node, int index) {

		if (index == 0) {
			node.setNext(this.head);
			this.head = node;
		} else {
			Node curr = this.head;
			for (int i = 1; i < index; i++) {
				curr = curr.getNext();
			}
			node.setNext(curr.getNext());
			curr.setNext(node);
		}
	}

	public void remove(int index) {

		if (index == 0) {
			this.head = this.head.getNext();
		} else {
			Node curr = this.head;
			for (int i = 1; i < index; i++) {
				curr = curr.getNext();
			}
			curr.setNext(curr.getNext().getNext());
		}
	}

	public static void main(String args[]) {

		Node n1 = new Node(1);
		Node n2 = new Node(2);
		Node n3 = new Node(3);
		Node n4 = new Node(4);
		Node n5 = new Node(5);
		Node n6 = new Node(15);

		MyLinkedlist myL = new MyLinkedlist();

		myL.add(n1);
		myL.add(n2);
		myL.add(n3);
		myL.add(n4);
		myL.add(n5);
		myL.add(n6, 3);
		// myL.remove(0);
		System.out.println(myL);

		myL.reverse();

		System.out.println(" After reversal ");

		System.out.println(myL);
	}

	@Override
	public String toString() {
		String list = "";
		list += "[" + this.head.getData();

		Node curr = head.getNext();
		while (curr != null) {
			list += " ,  " + curr.getData();
			curr = curr.getNext();
		}
		list += "]";
		return list;
	}

	public Optional<Node> nthNodeFromEnd(int i) {
		// TODO Auto-generated method stub
		Node fast_ptr = head;
		Node slow_ptr = head;
		int count = 0;
		while (count < i) {
			if (fast_ptr == null) {
				System.out.println(" Number of nodes is less");
				return Optional.empty();
			}
			fast_ptr = fast_ptr.getNext();
			count++;
		}

		while (fast_ptr != null) {
			slow_ptr = slow_ptr.getNext();
			fast_ptr = fast_ptr.getNext();

		}

		return Optional.ofNullable(slow_ptr);
	}

	public Node nthNodeFromEndRec(Node ref, int i) {

		if (ref != null) {
			nthNodeFromEndRec(ref.getNext(), i);
			counter++;
			if (i == counter) {
				Nth = ref;
				return ref;
			}
		}
		return null;

	}

	public void deleteLinkedListGivenANode(int j) {

		// TODO Auto-generated method stub

		Node nd = get(j);

		deleteLinkedListGivenANode(nd);

	}

	private void deleteLinkedListGivenANode(Node nd) {

		Node next = nd.getNext();
		nd.data = next.data;
		nd.next = next.next;

	}

	private Node get(int i) {

		int count = 0;

		Node temp = head;

		while (count < i) {
			temp = temp.getNext();
			count++;

		}

		return temp;

	}

	public Node partitionAround(int i) {

		Node ref = head;

		Node befStart = null;
		Node befEnd = null;
		Node afterStart = null;
		Node afterEnd = null;

		while (ref != null) {
			Node next = ref.next;
			ref.next = null;

			if (ref.data < i) {

				if (befStart == null) {
					befStart = ref;
					befEnd = befStart;

				} else {
					befEnd.next = ref;
					befEnd = ref;

				}
			} else {

				if (afterStart == null) {
					afterStart = ref;
					afterEnd = afterStart;
				} else {
					afterEnd.next = ref;
					afterEnd = ref;
				}

			}

			ref = next;

		}
		
		if(befStart==null)
			return afterStart;
		
		
		befEnd.next=afterStart;
		return befStart;

	}

	public Node partitionAroundNotStable(int i) {
	
		Node node =head;
		Node newHead = head;
		Node newtail=head;
    
		while(node!=null){
			Node next = node.next;
			if(node.data<i){
				
				node.next=newHead;
				newHead=node;
			}
			else {
				newtail.next=node;
				newtail=node;
				
			}
			
			node=next;
		}
		
		newtail.next=null;
		

		return newHead;
		
	}

	public Node reverseRecursive() {
	
		reverseRecursive(head);
		
		return head;
		
	}

	private void reverseRecursive(Node p) {

		if (p.next == null) {

			head = p;
			return;
		}

		reverseRecursive(p.next);

		Node q = p.next;
		q.next = p;
		p.next = null;

	}

	public void reverseIterative() {
		// TODO Auto-generated method stub
		
		Node curr = head;
		Node prev = null;
		
		while(curr!=null){
			
			Node next=curr.next;
			 curr.next=prev;
			 prev=curr;
			 curr=next;
			
		}
		head=prev;
		
	}

	public static Node mergeSortedList(Node head1, Node head2) {
		
		Node head = new Node(0);
		Node curr=head;

		while(head1!=null && head2!=null){
			
			if(head1.data <= head2.data){
				
				curr.next=head1;
				head1=head1.next;
			} 
			else {
				
				curr.next=head2;
				head2=head2.next;
								
			}
			curr=curr.next;
		}
			if(head1!=null){
				curr.next=head1;
			}
			else if(head2!=null){
				curr.next=head2;
			}
			
			
		
		return head.next;
	}

	public boolean checkifListIspalinDrome() {
	
		Stack<Integer> stack = new Stack<>();
		
		Node fast_ptr=head;
		Node slow_ptr=head;
		
		while(fast_ptr.next!=null){
			fast_ptr=fast_ptr.next.next;
			stack.push(slow_ptr.data);
			slow_ptr=slow_ptr.next;
			
		}
		
		if(fast_ptr!=null){
			slow_ptr=slow_ptr.next;
		}
		
		while(slow_ptr!=null){
			
			  if(slow_ptr.data==stack.pop()){
				  slow_ptr=slow_ptr.next;
				  continue;
			  }
          else{
				  return false;
			
		}
		
	}
		
		return true;

	}

	public Node reverseRecursiveinK( Node head ,int k) {
	
		
		Node curr = head;
		Node prev = null;
		Node next=null;
		int i=0;
		while(curr!=null && i<k ){
			
			next = curr.next;
			curr.next=prev;
			prev=curr;
			curr=next;
			i++;
			
		}
		
		if(next!=null){
			Node temp = reverseRecursiveinK(next , k);
			System.out.println("returned" + temp);
			System.out.println(" head before " + head);
			head.next=temp;
			System.out.println(" head after " + head);
		}
		
		return prev;
		
		
		
	}

}

