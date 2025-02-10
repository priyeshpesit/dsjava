package priyeshleetcode;

public  class Ques83RemoveDuplicateSortedList {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode list = head;
         
         while(list != null) {
        	 if (list.next == null) {
        		 break;
        	 }
        	 if (list.val == list.next.val) {
        		 list.next = list.next.next;
        	 } else {
        		 list = list.next;
        	 }
         }
         
         return head;
    }
    public static void main(String[] args) {
        
        ListNode listNode = new ListNode(1);
        listNode.next = new ListNode(1);
        listNode.next.next = new ListNode(1);
        listNode.next.next.next = new ListNode(1);
        listNode.next.next.next.next = new ListNode(1);

        Ques83RemoveDuplicateSortedList ques83RemoveDuplicateSortedList = new Ques83RemoveDuplicateSortedList();

        listNode=ques83RemoveDuplicateSortedList.deleteDuplicates(listNode);

        while(listNode!=null){
            System.out.println("Val : " + listNode.val );
            listNode=listNode.next;
        }




    }
}
