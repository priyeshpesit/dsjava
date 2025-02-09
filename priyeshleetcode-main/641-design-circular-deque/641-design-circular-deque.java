class Node {
    Node pre;
    Node next;
    int val;
    public Node(int val) {
        this.val = val;
    }
}

class MyCircularDeque {
    Node head;
    Node tail;
    int size;
    int count;

    public MyCircularDeque(int k) {
        head = new Node(-1);
        tail = new Node(-1);
        head.next = tail;
        tail.pre = head;
        
        size = k;
        count = 0;
    }
    
    public boolean insertFront(int value) {
        if (count >= size) return false;
        
        Node cur = new Node(value);
        Node temp = head.next;
        
        head.next = cur;
        cur.pre = head;
        
        cur.next = temp;
        temp.pre = cur;
        
        count++;
        return true;
    }
    
    public boolean insertLast(int value) {
        if (count >= size) return false;
        
        Node cur = new Node(value);
        Node temp = tail.pre;
        
        cur.next = tail;
        tail.pre = cur;
        
        temp.next = cur;
        cur.pre = temp;
        
        count++;
        return true;
    }
    
    public boolean deleteFront() {
        if (count <= 0) return false;
        
        Node temp = head.next.next;
        head.next = temp;
        temp.pre = head;
        
        count--;
        return true;
    }
    
    public boolean deleteLast() {
        if (count <= 0) return false;
        
        Node temp = tail.pre.pre;
        temp.next = tail;
        tail.pre = temp;
        
        count--;
        return true;
    }
    
    public int getFront() {
        return head.next.val;
    }
    
    public int getRear() {
        return tail.pre.val;
    }
    
    public boolean isEmpty() {
        return count == 0;
    }
    
    public boolean isFull() {
        return count == size;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */