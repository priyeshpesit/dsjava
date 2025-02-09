class MRUQueue {
    int capacity = 0;
    HashMap<Integer, Node> map = new HashMap<>();
    Node dummyLeft = new Node(-1);
    Node dummyRight = new Node(-1);
    public MRUQueue(int n) {
        this.capacity = n;
        n = 1;
        while(n <= this.capacity){
            Node node = new Node(n);
            if(map.containsKey(n-1)){
                Node prev = map.get(n-1);
                prev.right = node;
                node.left = prev;
            }
            map.put(n, node);
            n++;
        }
        Node first = map.get(1);
        Node last = map.get(this.capacity);
        dummyLeft.right = first;
        first.left = dummyLeft;
        last.right = dummyRight;
        dummyRight.left = last;
    }
    
    public int fetch(int k) {
        Node res = getIndex(k, dummyLeft);
        
        //Node node = map.get(k);
        
        Node left = res.left;
        Node right = res.right;
        left.right = right;
        right.left = left;
        
        Node last = dummyRight.left;
        last.right = res;
        res.left = last;
        res.right = dummyRight;
        dummyRight.left = res;
        
        return res.value;
    }
    
    public Node getIndex(int k, Node dummyLeft){
        Node pointer = dummyLeft;
        while(k > 0 && pointer != null ){
            pointer = pointer.right;
            k--;
        }
        return pointer;
    }
    
}

class Node{
    Node left;
    Node right;
    int value;
    public Node(int value){
        this.value = value;
    }
}

/**
 * Your MRUQueue object will be instantiated and called as such:
 * MRUQueue obj = new MRUQueue(n);
 * int param_1 = obj.fetch(k);
 */