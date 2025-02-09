
class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
 
public class AddTwonumbers {
 public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

    var dummyHead = new ListNode(0);
    var p = l1;
    var q = l2;
    var curr = dummyHead;
    var carry = 0;

    while(p!= null || q!=null ) {
        var x = (p!=null)?p.val : 0;
        var y = (q!=null)?q.val : 0;
        var sum = carry+x +y;
        carry = sum/10;
        curr.next = new ListNode(sum);
        curr = curr.next;
        if(p!=null) p = p.next;
        if(q!=null) q = q.next;


    }

    return dummyHead.next;





    // ListNode dummyHead = new ListNode(0);
    // ListNode p = l1, q = l2, curr = dummyHead;
    // int carry = 0;
    // while (p != null || q != null) {
    //     int x = (p != null) ? p.val : 0;
    //     int y = (q != null) ? q.val : 0;
    //     int sum = carry + x + y;
    //     carry = sum / 10;
    //     curr.next = new ListNode(sum % 10);
    //     curr = curr.next;
    //     if (p != null) p = p.next;
    //     if (q != null) q = q.next;
    // }
    // if (carry > 0) {
    //     curr.next = new ListNode(carry);
    // }
    // return dummyHead.next;
}
public static void main(String[] args) {
    AddTwonumbers s = new AddTwonumbers();
    ListNode l1 = new ListNode(2);
    l1.next = new ListNode(4);
    l1.next.next = new ListNode(3);
    ListNode l2 = new ListNode(5);
    l2.next = new ListNode(6);
    l2.next.next = new ListNode(4);
    ListNode res = s.addTwoNumbers(l1, l2);
    while(res!=null){
        System.out.print(res.val+" ");
        res = res.next;
    }
}
}