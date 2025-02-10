package priyeshleetcode;

import java.util.*;
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}


public class Ques23mergeKsortedList {
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists==null||lists.length==0)
            return null;
     
            PriorityQueue<ListNode> queue = new PriorityQueue<ListNode>(new Comparator<ListNode>(){
                public int compare(ListNode l1, ListNode l2){
                    return l1.val - l2.val;
                }
            });
     
        ListNode head = new ListNode(0);
        ListNode p = head;
     
        for(ListNode list: lists){
            if(list!=null)
                queue.offer(list);
        }    
     
        while(!queue.isEmpty()){
            ListNode n = queue.poll();
            p.next = n;
            p=p.next;
     
            if(n.next!=null)
                queue.offer(n.next);
        }    
     
        return head.next;
     
    }
    public static void main(String[] args) {
        ListNode []listNodes = new ListNode[3];

        ListNode node1 = new ListNode(1);
        node1.next = new ListNode(4);
        node1.next.next = new ListNode(5);

        ListNode node2 = new ListNode(1);
        node2.next = new ListNode(3);
        node2.next.next = new ListNode(4);

        ListNode node3 = new ListNode(2);
        node3.next = new ListNode(6);
        listNodes[0] = node1;
        listNodes[1] = node2;
        listNodes[2] = node3;

        Ques23mergeKsortedList ques23mergeKsortedList = new Ques23mergeKsortedList();
        ListNode head =ques23mergeKsortedList.mergeKLists(listNodes);
        while(head!=null){
            System.out.println(head.val);
            head=head.next;
        }
       
       

    }

}
