package priyeshleetcode;


 

public class Ques19RemoventhEnd {
    class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        
        ListNode slow = head;
         ListNode fast = head;
         int i =0;
   
         while(i<n){
             fast = fast.next;
             i++;
         }
         
         if(fast==null){
             head = head.next;
             return head;
         }
         
         while(fast.next!=null){
             slow = slow.next;
             fast = fast.next;
         }
         
         slow.next = slow.next.next;
 
         return head;
         
     }

    public void setupList(){
        ListNode listNode = new ListNode(1);
        listNode.next= new ListNode(2);
        listNode.next.next= new ListNode(3);
        listNode.next.next.next=new ListNode(4);
        listNode.next.next.next.next=new ListNode(5);
        ListNode head=removeNthFromEnd(listNode,1);
        ListNode itr = head;
        while(itr!)


    }
   
     public static void main(String[] args) {
        Ques19RemoventhEnd ques19RemoventhEnd = new Ques19RemoventhEnd();
        ques19RemoventhEnd.setupList();
     }
}
