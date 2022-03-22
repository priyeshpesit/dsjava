package lrucache;

import java.util.HashMap;
import java.util.Map;

class LRUCache {

    class Node{
        int key;
        int value;
        Node prev;
        Node next;

        public Node(int key, int value){
            this.key=key;
            this.value=value;
        }
    }

    Node head;
    Node tail;
    Map<Integer, Node> map = null;
    int cap = 0;

    public LRUCache(int capacity) {
        this.cap = capacity;
        this.map = new HashMap<>();
    }

    public int get(int key) {
        if(map.get(key)==null){
            return -1;
        }

        //move to tail
        Node t = map.get(key);
        removeNode(t);
        offerNode(t);
        return t.value;
    }

    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node t = map.get(key);
            t.value = value;

            //move to tail
            removeNode(t);
            offerNode(t);
        }else{
            if(map.size()>=cap){
                //delete head
                map.remove(head.key);
                removeNode(head);
            }

            //add to tail
            Node node = new Node(key, value);
            offerNode(node);
            map.put(key, node);
        }
    }

    private void removeNode(Node node){
          Node next_node = node.next;
          Node prev_node = node.prev;
          prev_node.next = next_node.next;
          next_node.prev=prev_node;
    }

    private void offerNode(Node n){
        if(tail!=null){
            tail.next = n;
        }

        n.prev = tail;
        n.next = null;
        tail = n;

        if(head == null){
            head = tail;
        }
    }
}


public class LRUCacheMain {
    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(3);
        lruCache.put(1,10);
        lruCache.put(2,4);
        lruCache.put(3,9);
        lruCache.put(4,16);
        lruCache.put(5,25);
        lruCache.put(6,36);

        System.out.println(lruCache.get(5));


    }
}

