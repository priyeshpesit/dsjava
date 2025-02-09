class OrderedStream {
    
    int seq = 0;
    PriorityQueue<Pair<Integer, String>> minHeap;
    public OrderedStream(int n) {
        minHeap = new PriorityQueue<>((a,b)->(a.getKey()- b.getKey()));
    }
    
    public List<String> insert(int idKey, String value) {
        
        //TC - O(log n) asymtotically
        //SC - O(max(bufferLen)) - worst case- O(N)
        minHeap.offer(new Pair<Integer, String>(idKey, value));
        List<String> chunks = new ArrayList<>();
        while(!minHeap.isEmpty() && minHeap.peek().getKey() == seq+1){
            chunks.add(minHeap.peek().getValue());
            seq++;
            minHeap.poll();
        }
        
        return chunks;
    }
}

/**
 * Your OrderedStream object will be instantiated and called as such:
 * OrderedStream obj = new OrderedStream(n);
 * List<String> param_1 = obj.insert(idKey,value);
 */