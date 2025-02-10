package priyeshleetcode;

class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

class Ques22SwapInPair {
    public ListNode swapPairs(ListNode head) {
        ListNode temp = new ListNode(0);
        temp.next = head;
        ListNode curr = temp;
        
        while(curr!=null &&curr.next!=null && curr.next.next!=null ){
            ListNode firstnode = curr.next;
            ListNode secondnode = curr.next.next;
            firstnode.next = secondnode.next;
            curr.next = secondnode;
            curr.next.next = firstnode;
            curr = curr.next.next;
            
            
        }
        return temp.next;
        
    }
    
    public static void main(String[] args) {
        ListNode listNode = new ListNode(1);
        listNode.next = new ListNode(2);
        listNode.next.next = new ListNode(3);
        listNode.next.next.next = new ListNode(4);

        Ques22SwapInPair ques22SwapInPair = new Ques22SwapInPair();
        ListNode head=ques22SwapInPair.swapPairs(listNode);

        while(head!=null){
            System.out.println(head.val);
            head = head.next;
        }



    }


}

